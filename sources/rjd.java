// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rjd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr2 b;

    public /* synthetic */ rjd(gr2 gr2Var, byte b) {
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
                Map m = gr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = gr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = gr2Var.e;
                        objArr.getClass();
                        if (vef.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = gr2Var.m();
                return m != null ? m.entrySet().iterator() : new yid(gr2Var, (byte) 1);
            default:
                Map m2 = gr2Var.m();
                return m2 != null ? m2.keySet().iterator() : new yid(gr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map m = gr2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!gr2Var.p()) {
                            int q = gr2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = gr2Var.b;
                            obj2.getClass();
                            int[] iArr = gr2Var.c;
                            iArr.getClass();
                            Object[] objArr = gr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = gr2Var.e;
                            objArr2.getClass();
                            int a = vcf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                gr2Var.o(a, q);
                                gr2Var.h--;
                                gr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = gr2Var.m();
                if (m2 == null) {
                    if (gr2Var.v(obj) == gr2.x) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return false;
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
