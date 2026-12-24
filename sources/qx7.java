// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qx7 {
    public final LinkedHashMap a;
    public final ew6 b;

    public qx7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new ew6(z);
    }

    public final Map a() {
        le8 le8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = uy6.b(lq2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                le8Var = new le8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                le8Var = new le8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(le8Var.a, le8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            w5c.h("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(a19 a19Var, Object obj) {
        a19Var.getClass();
        d(a19Var, obj);
    }

    public final void d(a19 a19Var, Object obj) {
        a19Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(a19Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(jq2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(a19Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(a19Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(a19Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof qx7) {
            LinkedHashMap linkedHashMap = ((qx7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = q46.a(value, obj2);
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
        return jq2.f(this.a.entrySet(), ",\n", "{\n", "\n}", tl4.d, 24);
    }

    public /* synthetic */ qx7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
