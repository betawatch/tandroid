// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oed extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq2 b;

    public /* synthetic */ oed(rq2 rq2Var, byte b) {
        this.a = b;
        this.b = rq2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                rq2Var.clear();
                break;
            default:
                rq2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map m = rq2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = rq2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = rq2Var.e;
                        objArr.getClass();
                        if (o9f.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return rq2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map m = rq2Var.m();
                return m != null ? m.entrySet().iterator() : new vdd(rq2Var, (byte) 1);
            default:
                Map m2 = rq2Var.m();
                return m2 != null ? m2.keySet().iterator() : new vdd(rq2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map m = rq2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!rq2Var.p()) {
                            int q = rq2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = rq2Var.b;
                            obj2.getClass();
                            int[] iArr = rq2Var.c;
                            iArr.getClass();
                            Object[] objArr = rq2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = rq2Var.e;
                            objArr2.getClass();
                            int a = n7f.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                rq2Var.o(a, q);
                                rq2Var.h--;
                                rq2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = rq2Var.m();
                if (m2 == null) {
                    if (rq2Var.v(obj) == rq2.x) {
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
        rq2 rq2Var = this.b;
        switch (b) {
        }
        return rq2Var.size();
    }
}
