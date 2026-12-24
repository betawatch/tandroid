// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hzd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu2 b;

    public /* synthetic */ hzd(eu2 eu2Var, byte b) {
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
                Map m = eu2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = eu2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = eu2Var.e;
                        objArr.getClass();
                        if (ruf.a(objArr[s], entry.getValue())) {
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
                Map m = eu2Var.m();
                return m != null ? m.entrySet().iterator() : new ryd(eu2Var, (byte) 1);
            default:
                Map m2 = eu2Var.m();
                return m2 != null ? m2.keySet().iterator() : new ryd(eu2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map m = eu2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!eu2Var.p()) {
                            int q = eu2Var.q();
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
                            int a = gtf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                eu2Var.o(a, q);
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
                Map m2 = eu2Var.m();
                if (m2 == null) {
                    if (eu2Var.v(obj) == eu2.x) {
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
