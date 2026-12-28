// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cbg extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hr2 b;

    public /* synthetic */ cbg(hr2 hr2Var, byte b) {
        this.a = b;
        this.b = hr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                hr2Var.clear();
                break;
            default:
                hr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map n = hr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = hr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = hr2Var.e;
                        objArr.getClass();
                        if (b9i.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return hr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map n = hr2Var.n();
                return n != null ? n.entrySet().iterator() : new sag(hr2Var, (byte) 1);
            default:
                Map n2 = hr2Var.n();
                return n2 != null ? n2.keySet().iterator() : new sag(hr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map n = hr2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!hr2Var.t()) {
                            int w = hr2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = hr2Var.b;
                            obj2.getClass();
                            int[] iArr = hr2Var.c;
                            iArr.getClass();
                            Object[] objArr = hr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = hr2Var.e;
                            objArr2.getClass();
                            int a = p3i.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                hr2Var.r(a, w);
                                hr2Var.h--;
                                hr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = hr2Var.n();
                if (n2 == null) {
                    if (hr2Var.z(obj) == hr2.y) {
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
        hr2 hr2Var = this.b;
        switch (b) {
        }
        return hr2Var.size();
    }
}
