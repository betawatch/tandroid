// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kkd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr2 b;

    public /* synthetic */ kkd(lr2 lr2Var, byte b) {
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
                Map m = lr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = lr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = lr2Var.e;
                        objArr.getClass();
                        if (qff.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = lr2Var.m();
                return m != null ? m.entrySet().iterator() : new rjd(lr2Var, (byte) 1);
            default:
                Map m2 = lr2Var.m();
                return m2 != null ? m2.keySet().iterator() : new rjd(lr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map m = lr2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!lr2Var.p()) {
                            int q = lr2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = lr2Var.b;
                            obj2.getClass();
                            int[] iArr = lr2Var.c;
                            iArr.getClass();
                            Object[] objArr = lr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = lr2Var.e;
                            objArr2.getClass();
                            int a = pdf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                lr2Var.o(a, q);
                                lr2Var.h--;
                                lr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = lr2Var.m();
                if (m2 == null) {
                    if (lr2Var.v(obj) == lr2.x) {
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
        lr2 lr2Var = this.b;
        switch (b) {
        }
        return lr2Var.size();
    }
}
