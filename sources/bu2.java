// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bu2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu2 b;

    public /* synthetic */ bu2(eu2 eu2Var, byte b) {
        this.a = b;
        this.b = eu2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                eu2Var.clear();
                break;
            default:
                eu2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map d = eu2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = eu2Var.f(entry.getKey());
                    if (f != -1 && pjf.a(eu2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return eu2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map d = eu2Var.d();
                return d != null ? d.entrySet().iterator() : new au2(eu2Var, (byte) 1);
            default:
                Map d2 = eu2Var.d();
                return d2 != null ? d2.keySet().iterator() : new au2(eu2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map d = eu2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!eu2Var.i()) {
                            int e = eu2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = eu2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = eu2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = eu2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = eu2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = k1f.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                eu2Var.h(c, e);
                                eu2Var.h--;
                                eu2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = eu2Var.d();
                if (d2 == null) {
                    if (eu2Var.j(obj) != eu2.w) {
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
        eu2 eu2Var = this.b;
        switch (b) {
        }
        return eu2Var.size();
    }
}
