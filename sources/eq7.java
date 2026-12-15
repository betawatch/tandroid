// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eq7 {
    public final LinkedHashMap a;
    public final yi9 b;

    public eq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        yi9 yi9Var = new yi9();
        yi9Var.a = new AtomicBoolean(z);
        this.b = yi9Var;
    }

    public final Map a() {
        g68 g68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = or6.b(go2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                g68Var = new g68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                g68Var = new g68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(g68Var.a, g68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            trb.b("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(us8 us8Var, Object obj) {
        us8Var.getClass();
        d(us8Var, obj);
    }

    public final void d(us8 us8Var, Object obj) {
        us8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(us8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(eo2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(us8Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(us8Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(us8Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof eq7) {
            LinkedHashMap linkedHashMap = ((eq7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = ey5.a(value, obj2);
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
        return eo2.f(this.a.entrySet(), ",\n", "{\n", "\n}", ah4.d, 24);
    }

    public /* synthetic */ eq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
