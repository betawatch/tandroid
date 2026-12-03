// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ekd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br2 b;

    public /* synthetic */ ekd(br2 br2Var, byte b) {
        this.a = b;
        this.b = br2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                br2Var.clear();
                break;
            default:
                br2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map n = br2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = br2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = br2Var.e;
                        objArr.getClass();
                        if (off.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return br2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map n = br2Var.n();
                return n != null ? n.entrySet().iterator() : new tjd(br2Var, (byte) 1);
            default:
                Map n2 = br2Var.n();
                return n2 != null ? n2.keySet().iterator() : new tjd(br2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map n = br2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!br2Var.t()) {
                            int w = br2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = br2Var.b;
                            obj2.getClass();
                            int[] iArr = br2Var.c;
                            iArr.getClass();
                            Object[] objArr = br2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = br2Var.e;
                            objArr2.getClass();
                            int a = abf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                br2Var.r(a, w);
                                br2Var.h--;
                                br2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = br2Var.n();
                if (n2 == null) {
                    if (br2Var.z(obj) == br2.y) {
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
        br2 br2Var = this.b;
        switch (b) {
        }
        return br2Var.size();
    }
}
