// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ekg extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp2 b;

    public /* synthetic */ ekg(sp2 sp2Var, byte b) {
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
                Map m = sp2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = sp2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = sp2Var.e;
                        objArr.getClass();
                        if (rji.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = sp2Var.m();
                return m != null ? m.entrySet().iterator() : new ojg(sp2Var, (byte) 1);
            default:
                Map m2 = sp2Var.m();
                return m2 != null ? m2.keySet().iterator() : new ojg(sp2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map m = sp2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!sp2Var.p()) {
                            int q = sp2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = sp2Var.b;
                            obj2.getClass();
                            int[] iArr = sp2Var.c;
                            iArr.getClass();
                            Object[] objArr = sp2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = sp2Var.e;
                            objArr2.getClass();
                            int a = tfi.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                sp2Var.o(a, q);
                                sp2Var.h--;
                                sp2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = sp2Var.m();
                if (m2 == null) {
                    if (sp2Var.v(obj) == sp2.x) {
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
        sp2 sp2Var = this.b;
        switch (b) {
        }
        return sp2Var.size();
    }
}
