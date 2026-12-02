// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lq2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq2 b;

    public /* synthetic */ lq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                oq2Var.clear();
                break;
            default:
                oq2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map d = oq2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = oq2Var.f(entry.getKey());
                    if (f != -1 && q0f.a(oq2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return oq2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map d = oq2Var.d();
                return d != null ? d.entrySet().iterator() : new kq2(oq2Var, (byte) 1);
            default:
                Map d2 = oq2Var.d();
                return d2 != null ? d2.keySet().iterator() : new kq2(oq2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map d = oq2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!oq2Var.i()) {
                            int e = oq2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = oq2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = oq2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = oq2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = oq2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = b4e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                oq2Var.h(c, e);
                                oq2Var.h--;
                                oq2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = oq2Var.d();
                if (d2 == null) {
                    if (oq2Var.j(obj) != oq2.w) {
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
        oq2 oq2Var = this.b;
        switch (b) {
        }
        return oq2Var.size();
    }
}
