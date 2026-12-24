// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rr2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur2 b;

    public /* synthetic */ rr2(ur2 ur2Var, byte b) {
        this.a = b;
        this.b = ur2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                ur2Var.clear();
                break;
            default:
                ur2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map d = ur2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = ur2Var.f(entry.getKey());
                    if (f != -1 && n9f.a(ur2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return ur2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map d = ur2Var.d();
                return d != null ? d.entrySet().iterator() : new qr2(ur2Var, (byte) 1);
            default:
                Map d2 = ur2Var.d();
                return d2 != null ? d2.keySet().iterator() : new qr2(ur2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map d = ur2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!ur2Var.i()) {
                            int e = ur2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = ur2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = ur2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = ur2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = ur2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = cce.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                ur2Var.h(c, e);
                                ur2Var.h--;
                                ur2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = ur2Var.d();
                if (d2 == null) {
                    if (ur2Var.j(obj) != ur2.w) {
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
        ur2 ur2Var = this.b;
        switch (b) {
        }
        return ur2Var.size();
    }
}
