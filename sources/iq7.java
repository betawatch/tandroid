// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iq7 {
    public final LinkedHashMap a;
    public final u6g b;

    public iq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new u6g(z);
    }

    public final Map a() {
        m68 m68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = pr6.b(on2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                m68Var = new m68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                m68Var = new m68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(m68Var.a, m68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            vce.b("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(ms8 ms8Var, Object obj) {
        ms8Var.getClass();
        d(ms8Var, obj);
    }

    public final void d(ms8 ms8Var, Object obj) {
        ms8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(ms8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(mn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(ms8Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(ms8Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(ms8Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof iq7) {
            LinkedHashMap linkedHashMap = ((iq7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = uy5.a(value, obj2);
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
        return mn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", th4.d, 24);
    }

    public /* synthetic */ iq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
