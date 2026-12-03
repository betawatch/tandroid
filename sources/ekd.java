// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ekd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr2 b;

    public /* synthetic */ ekd(cr2 cr2Var, byte b) {
        this.a = b;
        this.b = cr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                cr2Var.clear();
                break;
            default:
                cr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map n = cr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = cr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = cr2Var.e;
                        objArr.getClass();
                        if (off.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return cr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map n = cr2Var.n();
                return n != null ? n.entrySet().iterator() : new tjd(cr2Var, (byte) 1);
            default:
                Map n2 = cr2Var.n();
                return n2 != null ? n2.keySet().iterator() : new tjd(cr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map n = cr2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!cr2Var.t()) {
                            int w = cr2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = cr2Var.b;
                            obj2.getClass();
                            int[] iArr = cr2Var.c;
                            iArr.getClass();
                            Object[] objArr = cr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = cr2Var.e;
                            objArr2.getClass();
                            int a = abf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                cr2Var.r(a, w);
                                cr2Var.h--;
                                cr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = cr2Var.n();
                if (n2 == null) {
                    if (cr2Var.z(obj) == cr2.y) {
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
        cr2 cr2Var = this.b;
        switch (b) {
        }
        return cr2Var.size();
    }
}
