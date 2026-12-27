// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gjf extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt2 b;

    public /* synthetic */ gjf(vt2 vt2Var, byte b) {
        this.a = b;
        this.b = vt2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                vt2Var.clear();
                break;
            default:
                vt2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map n = vt2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = vt2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = vt2Var.e;
                        objArr.getClass();
                        if (tgh.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return vt2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map n = vt2Var.n();
                return n != null ? n.entrySet().iterator() : new wif(vt2Var, (byte) 1);
            default:
                Map n2 = vt2Var.n();
                return n2 != null ? n2.keySet().iterator() : new wif(vt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map n = vt2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!vt2Var.t()) {
                            int w = vt2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = vt2Var.b;
                            obj2.getClass();
                            int[] iArr = vt2Var.c;
                            iArr.getClass();
                            Object[] objArr = vt2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = vt2Var.e;
                            objArr2.getClass();
                            int a = hbh.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                vt2Var.r(a, w);
                                vt2Var.h--;
                                vt2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = vt2Var.n();
                if (n2 == null) {
                    if (vt2Var.z(obj) == vt2.y) {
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
        vt2 vt2Var = this.b;
        switch (b) {
        }
        return vt2Var.size();
    }
}
