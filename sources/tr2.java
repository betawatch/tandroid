// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tr2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr2 b;

    public /* synthetic */ tr2(wr2 wr2Var, byte b) {
        this.a = b;
        this.b = wr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                wr2Var.clear();
                break;
            default:
                wr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map d = wr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = wr2Var.f(entry.getKey());
                    if (f != -1 && g6f.a(wr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return wr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map d = wr2Var.d();
                return d != null ? d.entrySet().iterator() : new sr2(wr2Var, (byte) 1);
            default:
                Map d2 = wr2Var.d();
                return d2 != null ? d2.keySet().iterator() : new sr2(wr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map d = wr2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wr2Var.i()) {
                            int e = wr2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wr2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = wr2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = wr2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = wr2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = o9e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                wr2Var.h(c, e);
                                wr2Var.h--;
                                wr2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = wr2Var.d();
                if (d2 == null) {
                    if (wr2Var.j(obj) != wr2.w) {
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
        wr2 wr2Var = this.b;
        switch (b) {
        }
        return wr2Var.size();
    }
}
