// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ckd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr2 b;

    public /* synthetic */ ckd(kr2 kr2Var, byte b) {
        this.a = b;
        this.b = kr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                kr2Var.clear();
                break;
            default:
                kr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map m = kr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = kr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = kr2Var.e;
                        objArr.getClass();
                        if (iff.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return kr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map m = kr2Var.m();
                return m != null ? m.entrySet().iterator() : new jjd(kr2Var, (byte) 1);
            default:
                Map m2 = kr2Var.m();
                return m2 != null ? m2.keySet().iterator() : new jjd(kr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map m = kr2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!kr2Var.p()) {
                            int q = kr2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = kr2Var.b;
                            obj2.getClass();
                            int[] iArr = kr2Var.c;
                            iArr.getClass();
                            Object[] objArr = kr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = kr2Var.e;
                            objArr2.getClass();
                            int a = hdf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                kr2Var.o(a, q);
                                kr2Var.h--;
                                kr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = kr2Var.m();
                if (m2 == null) {
                    if (kr2Var.v(obj) == kr2.x) {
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
        kr2 kr2Var = this.b;
        switch (b) {
        }
        return kr2Var.size();
    }
}
