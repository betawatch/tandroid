// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ced extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up2 b;

    public /* synthetic */ ced(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.clear();
                break;
            default:
                up2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map m = up2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = up2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = up2Var.e;
                        objArr.getClass();
                        if (c9f.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return up2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map m = up2Var.m();
                return m != null ? m.entrySet().iterator() : new jdd(up2Var, (byte) 1);
            default:
                Map m2 = up2Var.m();
                return m2 != null ? m2.keySet().iterator() : new jdd(up2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map m = up2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!up2Var.p()) {
                            int q = up2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = up2Var.b;
                            obj2.getClass();
                            int[] iArr = up2Var.c;
                            iArr.getClass();
                            Object[] objArr = up2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = up2Var.e;
                            objArr2.getClass();
                            int a = b7f.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                up2Var.o(a, q);
                                up2Var.h--;
                                up2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = up2Var.m();
                if (m2 == null) {
                    if (up2Var.v(obj) == up2.x) {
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
        up2 up2Var = this.b;
        switch (b) {
        }
        return up2Var.size();
    }
}
