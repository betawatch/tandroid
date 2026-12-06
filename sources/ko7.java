// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ko7 {
    public final LinkedHashMap a;
    public final in6 b;

    public ko7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        in6 in6Var = new in6();
        in6Var.a = new AtomicBoolean(z);
        this.b = in6Var;
    }

    public final Map a() {
        e48 e48Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = lp6.b(pn2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                e48Var = new e48(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                e48Var = new e48(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(e48Var.a, e48Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            fpb.c("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(vq8 vq8Var, Object obj) {
        vq8Var.getClass();
        d(vq8Var, obj);
    }

    public final void d(vq8 vq8Var, Object obj) {
        vq8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(vq8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(nn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(vq8Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(vq8Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(vq8Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof ko7) {
            LinkedHashMap linkedHashMap = ((ko7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = dw5.a(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    z = true;
                                }
                                if (z) {
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return nn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", gg4.d, 24);
    }

    public /* synthetic */ ko7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
