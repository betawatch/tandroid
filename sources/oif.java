// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oif extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt2 b;

    public /* synthetic */ oif(wt2 wt2Var, byte b) {
        this.a = b;
        this.b = wt2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                wt2Var.clear();
                break;
            default:
                wt2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map m = wt2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = wt2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = wt2Var.e;
                        objArr.getClass();
                        if (eeh.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wt2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map m = wt2Var.m();
                return m != null ? m.entrySet().iterator() : new yhf(wt2Var, (byte) 1);
            default:
                Map m2 = wt2Var.m();
                return m2 != null ? m2.keySet().iterator() : new yhf(wt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map m = wt2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wt2Var.p()) {
                            int q = wt2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wt2Var.b;
                            obj2.getClass();
                            int[] iArr = wt2Var.c;
                            iArr.getClass();
                            Object[] objArr = wt2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = wt2Var.e;
                            objArr2.getClass();
                            int a = rch.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                wt2Var.o(a, q);
                                wt2Var.h--;
                                wt2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = wt2Var.m();
                if (m2 == null) {
                    if (wt2Var.v(obj) == wt2.x) {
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
        wt2 wt2Var = this.b;
        switch (b) {
        }
        return wt2Var.size();
    }
}
