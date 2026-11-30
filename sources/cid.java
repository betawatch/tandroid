// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cid extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp2 b;

    public /* synthetic */ cid(vp2 vp2Var, byte b) {
        this.a = b;
        this.b = vp2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                vp2Var.clear();
                break;
            default:
                vp2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map n = vp2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = vp2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = vp2Var.e;
                        objArr.getClass();
                        if (kdf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return vp2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map n = vp2Var.n();
                return n != null ? n.entrySet().iterator() : new rhd(vp2Var, (byte) 1);
            default:
                Map n2 = vp2Var.n();
                return n2 != null ? n2.keySet().iterator() : new rhd(vp2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map n = vp2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!vp2Var.t()) {
                            int w = vp2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = vp2Var.b;
                            obj2.getClass();
                            int[] iArr = vp2Var.c;
                            iArr.getClass();
                            Object[] objArr = vp2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = vp2Var.e;
                            objArr2.getClass();
                            int a = x8f.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                vp2Var.r(a, w);
                                vp2Var.h--;
                                vp2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = vp2Var.n();
                if (n2 == null) {
                    if (vp2Var.z(obj) == vp2.y) {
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
        vp2 vp2Var = this.b;
        switch (b) {
        }
        return vp2Var.size();
    }
}
