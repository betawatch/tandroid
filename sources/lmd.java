// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lmd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr2 b;

    public /* synthetic */ lmd(kr2 kr2Var, byte b) {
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
                Map n = kr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = kr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = kr2Var.e;
                        objArr.getClass();
                        if (aif.a(objArr[x], entry.getValue())) {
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
                Map n = kr2Var.n();
                return n != null ? n.entrySet().iterator() : new amd(kr2Var, (byte) 1);
            default:
                Map n2 = kr2Var.n();
                return n2 != null ? n2.keySet().iterator() : new amd(kr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map n = kr2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!kr2Var.t()) {
                            int w = kr2Var.w();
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
                            int a = vdf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                kr2Var.r(a, w);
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
                Map n2 = kr2Var.n();
                if (n2 == null) {
                    if (kr2Var.z(obj) == kr2.y) {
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
