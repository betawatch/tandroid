// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o1e extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu2 b;

    public /* synthetic */ o1e(eu2 eu2Var, byte b) {
        this.a = b;
        this.b = eu2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                eu2Var.clear();
                break;
            default:
                eu2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map n = eu2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = eu2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = eu2Var.e;
                        objArr.getClass();
                        if (tyf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return eu2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map n = eu2Var.n();
                return n != null ? n.entrySet().iterator() : new e1e(eu2Var, (byte) 1);
            default:
                Map n2 = eu2Var.n();
                return n2 != null ? n2.keySet().iterator() : new e1e(eu2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map n = eu2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!eu2Var.t()) {
                            int w = eu2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = eu2Var.b;
                            obj2.getClass();
                            int[] iArr = eu2Var.c;
                            iArr.getClass();
                            Object[] objArr = eu2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = eu2Var.e;
                            objArr2.getClass();
                            int a = itf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                eu2Var.r(a, w);
                                eu2Var.h--;
                                eu2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = eu2Var.n();
                if (n2 == null) {
                    if (eu2Var.z(obj) == eu2.y) {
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
        eu2 eu2Var = this.b;
        switch (b) {
        }
        return eu2Var.size();
    }
}
