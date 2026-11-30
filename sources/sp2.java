// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sp2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp2 b;

    public /* synthetic */ sp2(vp2 vp2Var, byte b) {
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
                Map d = vp2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = vp2Var.f(entry.getKey());
                    if (f != -1 && mze.a(vp2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = vp2Var.d();
                return d != null ? d.entrySet().iterator() : new rp2(vp2Var, (byte) 1);
            default:
                Map d2 = vp2Var.d();
                return d2 != null ? d2.keySet().iterator() : new rp2(vp2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map d = vp2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!vp2Var.i()) {
                            int e = vp2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = vp2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = vp2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = vp2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = vp2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = f2e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                vp2Var.h(c, e);
                                vp2Var.h--;
                                vp2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = vp2Var.d();
                if (d2 == null) {
                    if (vp2Var.j(obj) != vp2.w) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return true;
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
