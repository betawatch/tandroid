// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ir2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr2 b;

    public /* synthetic */ ir2(lr2 lr2Var, byte b) {
        this.a = b;
        this.b = lr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                lr2Var.clear();
                break;
            default:
                lr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map d = lr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = lr2Var.f(entry.getKey());
                    if (f != -1 && i4f.a(lr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return lr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map d = lr2Var.d();
                return d != null ? d.entrySet().iterator() : new hr2(lr2Var, (byte) 1);
            default:
                Map d2 = lr2Var.d();
                return d2 != null ? d2.keySet().iterator() : new hr2(lr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map d = lr2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!lr2Var.i()) {
                            int e = lr2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = lr2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = lr2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = lr2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = lr2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = n7e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                lr2Var.h(c, e);
                                lr2Var.h--;
                                lr2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = lr2Var.d();
                if (d2 == null) {
                    if (lr2Var.j(obj) != lr2.w) {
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
        lr2 lr2Var = this.b;
        switch (b) {
        }
        return lr2Var.size();
    }
}
