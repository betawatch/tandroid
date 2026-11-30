// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rp2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up2 b;

    public /* synthetic */ rp2(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.clear();
                break;
            default:
                up2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map d = up2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = up2Var.f(entry.getKey());
                    if (f != -1 && sxe.a(up2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return up2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map d = up2Var.d();
                return d != null ? d.entrySet().iterator() : new qp2(up2Var, (byte) 1);
            default:
                Map d2 = up2Var.d();
                return d2 != null ? d2.keySet().iterator() : new qp2(up2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map d = up2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!up2Var.i()) {
                            int e = up2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = up2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = up2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = up2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = up2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = qzd.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                up2Var.h(c, e);
                                up2Var.h--;
                                up2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = up2Var.d();
                if (d2 == null) {
                    if (up2Var.j(obj) != up2.w) {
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
        up2 up2Var = this.b;
        switch (b) {
        }
        return up2Var.size();
    }
}
