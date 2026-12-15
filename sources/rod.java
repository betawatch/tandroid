// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rod extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr2 b;

    public /* synthetic */ rod(wr2 wr2Var, byte b) {
        this.a = b;
        this.b = wr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                wr2Var.clear();
                break;
            default:
                wr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map n = wr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = wr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = wr2Var.e;
                        objArr.getClass();
                        if (ikf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map n = wr2Var.n();
                return n != null ? n.entrySet().iterator() : new god(wr2Var, (byte) 1);
            default:
                Map n2 = wr2Var.n();
                return n2 != null ? n2.keySet().iterator() : new god(wr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map n = wr2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wr2Var.t()) {
                            int w = wr2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wr2Var.b;
                            obj2.getClass();
                            int[] iArr = wr2Var.c;
                            iArr.getClass();
                            Object[] objArr = wr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = wr2Var.e;
                            objArr2.getClass();
                            int a = cgf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                wr2Var.r(a, w);
                                wr2Var.h--;
                                wr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = wr2Var.n();
                if (n2 == null) {
                    if (wr2Var.z(obj) == wr2.y) {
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
        wr2 wr2Var = this.b;
        switch (b) {
        }
        return wr2Var.size();
    }
}
