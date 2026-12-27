// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mx7 {
    public final LinkedHashMap a;
    public final xv6 b;

    public mx7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        xv6 xv6Var = new xv6();
        xv6Var.a = new AtomicBoolean(z);
        this.b = xv6Var;
    }

    public final Map a() {
        ge8 ge8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = ny6.b(dq2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                ge8Var = new ge8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                ge8Var = new ge8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(ge8Var.a, ge8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            dld.b("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(x09 x09Var, Object obj) {
        x09Var.getClass();
        d(x09Var, obj);
    }

    public final void d(x09 x09Var, Object obj) {
        x09Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(x09Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(bq2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(x09Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(x09Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(x09Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof mx7) {
            LinkedHashMap linkedHashMap = ((mx7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = i46.a(value, obj2);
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
        return bq2.f(this.a.entrySet(), ",\n", "{\n", "\n}", ml4.d, 24);
    }

    public /* synthetic */ mx7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
