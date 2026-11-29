// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oq2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq2 b;

    public /* synthetic */ oq2(rq2 rq2Var, byte b) {
        this.a = b;
        this.b = rq2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                rq2Var.clear();
                break;
            default:
                rq2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map d = rq2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = rq2Var.f(entry.getKey());
                    if (f != -1 && eye.a(rq2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return rq2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map d = rq2Var.d();
                return d != null ? d.entrySet().iterator() : new nq2(rq2Var, (byte) 1);
            default:
                Map d2 = rq2Var.d();
                return d2 != null ? d2.keySet().iterator() : new nq2(rq2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map d = rq2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!rq2Var.i()) {
                            int e = rq2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = rq2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = rq2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = rq2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = rq2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = h0e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                rq2Var.h(c, e);
                                rq2Var.h--;
                                rq2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = rq2Var.d();
                if (d2 == null) {
                    if (rq2Var.j(obj) != rq2.w) {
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
        rq2 rq2Var = this.b;
        switch (b) {
        }
        return rq2Var.size();
    }
}
