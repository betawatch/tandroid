// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kgd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up2 b;

    public /* synthetic */ kgd(up2 up2Var, byte b) {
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
                Map n = up2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = up2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = up2Var.e;
                        objArr.getClass();
                        if (qbf.a(objArr[x], entry.getValue())) {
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
                Map n = up2Var.n();
                return n != null ? n.entrySet().iterator() : new zfd(up2Var, (byte) 1);
            default:
                Map n2 = up2Var.n();
                return n2 != null ? n2.keySet().iterator() : new zfd(up2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map n = up2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!up2Var.t()) {
                            int w = up2Var.w();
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
                            int a = d7f.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                up2Var.r(a, w);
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
                Map n2 = up2Var.n();
                if (n2 == null) {
                    if (up2Var.z(obj) == up2.y) {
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
