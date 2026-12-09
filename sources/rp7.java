// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rp7 {
    public final LinkedHashMap a;
    public final oo6 b;

    public rp7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        oo6 oo6Var = new oo6();
        oo6Var.a = new AtomicBoolean(z);
        this.b = oo6Var;
    }

    public final Map a() {
        m58 m58Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = sq6.b(un2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                m58Var = new m58(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                m58Var = new m58(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(m58Var.a, m58Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            bqb.d("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(as8 as8Var, Object obj) {
        as8Var.getClass();
        d(as8Var, obj);
    }

    public final void d(as8 as8Var, Object obj) {
        as8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(as8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(sn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(as8Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(as8Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(as8Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof rp7) {
            LinkedHashMap linkedHashMap = ((rp7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = hx5.a(value, obj2);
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
        return sn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", kg4.d, 24);
    }

    public /* synthetic */ rp7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
