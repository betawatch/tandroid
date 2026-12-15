// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aq7 {
    public final LinkedHashMap a;
    public final ui9 b;

    public aq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ui9 ui9Var = new ui9();
        ui9Var.a = new AtomicBoolean(z);
        this.b = ui9Var;
    }

    public final Map a() {
        c68 c68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = lr6.b(go2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                c68Var = new c68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                c68Var = new c68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c68Var.a, c68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            irb.b("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(qs8 qs8Var, Object obj) {
        qs8Var.getClass();
        d(qs8Var, obj);
    }

    public final void d(qs8 qs8Var, Object obj) {
        qs8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(qs8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(eo2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(qs8Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(qs8Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(qs8Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof aq7) {
            LinkedHashMap linkedHashMap = ((aq7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = by5.a(value, obj2);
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
        return eo2.f(this.a.entrySet(), ",\n", "{\n", "\n}", xg4.d, 24);
    }

    public /* synthetic */ aq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
