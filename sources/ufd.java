// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ufd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp2 b;

    public /* synthetic */ ufd(vp2 vp2Var, byte b) {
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
                Map m = vp2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = vp2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = vp2Var.e;
                        objArr.getClass();
                        if (vaf.a(objArr[s], entry.getValue())) {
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
                Map m = vp2Var.m();
                return m != null ? m.entrySet().iterator() : new bfd(vp2Var, (byte) 1);
            default:
                Map m2 = vp2Var.m();
                return m2 != null ? m2.keySet().iterator() : new bfd(vp2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map m = vp2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!vp2Var.p()) {
                            int q = vp2Var.q();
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
                            int a = u8f.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                vp2Var.o(a, q);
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
                Map m2 = vp2Var.m();
                if (m2 == null) {
                    if (vp2Var.v(obj) == vp2.x) {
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
