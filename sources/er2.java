// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class er2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hr2 b;

    public /* synthetic */ er2(hr2 hr2Var, byte b) {
        this.a = b;
        this.b = hr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                hr2Var.clear();
                break;
            default:
                hr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map d = hr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = hr2Var.f(entry.getKey());
                    if (f != -1 && qth.a(hr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return hr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map d = hr2Var.d();
                return d != null ? d.entrySet().iterator() : new dr2(hr2Var, (byte) 1);
            default:
                Map d2 = hr2Var.d();
                return d2 != null ? d2.keySet().iterator() : new dr2(hr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map d = hr2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!hr2Var.i()) {
                            int e = hr2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = hr2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = hr2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = hr2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = hr2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = gch.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                hr2Var.h(c, e);
                                hr2Var.h--;
                                hr2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = hr2Var.d();
                if (d2 == null) {
                    if (hr2Var.j(obj) != hr2.w) {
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
        hr2 hr2Var = this.b;
        switch (b) {
        }
        return hr2Var.size();
    }
}
