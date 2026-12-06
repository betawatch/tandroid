// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dr2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr2 b;

    public /* synthetic */ dr2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                gr2Var.clear();
                break;
            default:
                gr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map d = gr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = gr2Var.f(entry.getKey());
                    if (f != -1 && n3f.a(gr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return gr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map d = gr2Var.d();
                return d != null ? d.entrySet().iterator() : new cr2(gr2Var, (byte) 1);
            default:
                Map d2 = gr2Var.d();
                return d2 != null ? d2.keySet().iterator() : new cr2(gr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map d = gr2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!gr2Var.i()) {
                            int e = gr2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = gr2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = gr2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = gr2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = gr2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = u6e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                gr2Var.h(c, e);
                                gr2Var.h--;
                                gr2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = gr2Var.d();
                if (d2 == null) {
                    if (gr2Var.j(obj) != gr2.w) {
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
        gr2 gr2Var = this.b;
        switch (b) {
        }
        return gr2Var.size();
    }
}
