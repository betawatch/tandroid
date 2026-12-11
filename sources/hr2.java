// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hr2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr2 b;

    public /* synthetic */ hr2(kr2 kr2Var, byte b) {
        this.a = b;
        this.b = kr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                kr2Var.clear();
                break;
            default:
                kr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map d = kr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = kr2Var.f(entry.getKey());
                    if (f != -1 && z3f.a(kr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return kr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map d = kr2Var.d();
                return d != null ? d.entrySet().iterator() : new gr2(kr2Var, (byte) 1);
            default:
                Map d2 = kr2Var.d();
                return d2 != null ? d2.keySet().iterator() : new gr2(kr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map d = kr2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!kr2Var.i()) {
                            int e = kr2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = kr2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = kr2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = kr2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = kr2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = g7e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                kr2Var.h(c, e);
                                kr2Var.h--;
                                kr2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = kr2Var.d();
                if (d2 == null) {
                    if (kr2Var.j(obj) != kr2.w) {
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
        kr2 kr2Var = this.b;
        switch (b) {
        }
        return kr2Var.size();
    }
}
