// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fr2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir2 b;

    public /* synthetic */ fr2(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                ir2Var.clear();
                break;
            default:
                ir2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map d = ir2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = ir2Var.f(entry.getKey());
                    if (f != -1 && jxh.a(ir2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return ir2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map d = ir2Var.d();
                return d != null ? d.entrySet().iterator() : new er2(ir2Var, (byte) 1);
            default:
                Map d2 = ir2Var.d();
                return d2 != null ? d2.keySet().iterator() : new er2(ir2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                Map d = ir2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!ir2Var.i()) {
                            int e = ir2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = ir2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = ir2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = ir2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = ir2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = vfh.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                ir2Var.h(c, e);
                                ir2Var.h--;
                                ir2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = ir2Var.d();
                if (d2 == null) {
                    if (ir2Var.j(obj) != ir2.w) {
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
        ir2 ir2Var = this.b;
        switch (b) {
        }
        return ir2Var.size();
    }
}
