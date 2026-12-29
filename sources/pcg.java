// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pcg extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir2 b;

    public /* synthetic */ pcg(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                ir2Var.clear();
                break;
            default:
                ir2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map m = ir2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = ir2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = ir2Var.e;
                        objArr.getClass();
                        if (x8i.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ir2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map m = ir2Var.m();
                return m != null ? m.entrySet().iterator() : new zbg(ir2Var, (byte) 1);
            default:
                Map m2 = ir2Var.m();
                return m2 != null ? m2.keySet().iterator() : new zbg(ir2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map m = ir2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!ir2Var.p()) {
                            int q = ir2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = ir2Var.b;
                            obj2.getClass();
                            int[] iArr = ir2Var.c;
                            iArr.getClass();
                            Object[] objArr = ir2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = ir2Var.e;
                            objArr2.getClass();
                            int a = e7i.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                ir2Var.o(a, q);
                                ir2Var.h--;
                                ir2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = ir2Var.m();
                if (m2 == null) {
                    if (ir2Var.v(obj) == ir2.x) {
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
        ir2 ir2Var = this.b;
        switch (b) {
        }
        return ir2Var.size();
    }
}
