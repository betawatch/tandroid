// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class st2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt2 b;

    public /* synthetic */ st2(vt2 vt2Var, byte b) {
        this.a = b;
        this.b = vt2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                vt2Var.clear();
                break;
            default:
                vt2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map d = vt2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = vt2Var.f(entry.getKey());
                    if (f != -1 && l1h.a(vt2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return vt2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map d = vt2Var.d();
                return d != null ? d.entrySet().iterator() : new rt2(vt2Var, (byte) 1);
            default:
                Map d2 = vt2Var.d();
                return d2 != null ? d2.keySet().iterator() : new rt2(vt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map d = vt2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!vt2Var.i()) {
                            int e = vt2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = vt2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = vt2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = vt2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = vt2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = mjg.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                vt2Var.h(c, e);
                                vt2Var.h--;
                                vt2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = vt2Var.d();
                if (d2 == null) {
                    if (vt2Var.j(obj) != vt2.w) {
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
        vt2 vt2Var = this.b;
        switch (b) {
        }
        return vt2Var.size();
    }
}
