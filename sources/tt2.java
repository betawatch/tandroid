// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tt2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt2 b;

    public /* synthetic */ tt2(wt2 wt2Var, byte b) {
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
                Map d = wt2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = wt2Var.f(entry.getKey());
                    if (f != -1 && z2h.a(wt2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = wt2Var.d();
                return d != null ? d.entrySet().iterator() : new st2(wt2Var, (byte) 1);
            default:
                Map d2 = wt2Var.d();
                return d2 != null ? d2.keySet().iterator() : new st2(wt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map d = wt2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wt2Var.i()) {
                            int e = wt2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wt2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = wt2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = wt2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = wt2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = wkg.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                wt2Var.h(c, e);
                                wt2Var.h--;
                                wt2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = wt2Var.d();
                if (d2 == null) {
                    if (wt2Var.j(obj) != wt2.w) {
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
        wt2 wt2Var = this.b;
        switch (b) {
        }
        return wt2Var.size();
    }
}
