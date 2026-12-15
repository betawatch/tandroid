// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hmd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr2 b;

    public /* synthetic */ hmd(wr2 wr2Var, byte b) {
        this.a = b;
        this.b = wr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                wr2Var.clear();
                break;
            default:
                wr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map m = wr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = wr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = wr2Var.e;
                        objArr.getClass();
                        if (nhf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map m = wr2Var.m();
                return m != null ? m.entrySet().iterator() : new old(wr2Var, (byte) 1);
            default:
                Map m2 = wr2Var.m();
                return m2 != null ? m2.keySet().iterator() : new old(wr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map m = wr2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wr2Var.p()) {
                            int q = wr2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wr2Var.b;
                            obj2.getClass();
                            int[] iArr = wr2Var.c;
                            iArr.getClass();
                            Object[] objArr = wr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = wr2Var.e;
                            objArr2.getClass();
                            int a = nff.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                wr2Var.o(a, q);
                                wr2Var.h--;
                                wr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = wr2Var.m();
                if (m2 == null) {
                    if (wr2Var.v(obj) == wr2.x) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
        }
        return wr2Var.size();
    }
}
