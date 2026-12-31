// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pp2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp2 b;

    public /* synthetic */ pp2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.clear();
                break;
            default:
                sp2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map d = sp2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = sp2Var.f(entry.getKey());
                    if (f != -1 && Objects.equals(sp2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return sp2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map d = sp2Var.d();
                return d != null ? d.entrySet().iterator() : new op2(sp2Var, (byte) 1);
            default:
                Map d2 = sp2Var.d();
                return d2 != null ? d2.keySet().iterator() : new op2(sp2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map d = sp2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!sp2Var.i()) {
                            int e = sp2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = sp2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = sp2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = sp2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = sp2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = uoh.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                sp2Var.h(c, e);
                                sp2Var.h--;
                                sp2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = sp2Var.d();
                if (d2 == null) {
                    if (sp2Var.j(obj) != sp2.w) {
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
        sp2 sp2Var = this.b;
        switch (b) {
        }
        return sp2Var.size();
    }
}
