// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class azd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt2 b;

    public /* synthetic */ azd(bt2 bt2Var, byte b) {
        this.a = b;
        this.b = bt2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                bt2Var.clear();
                break;
            default:
                bt2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map n = bt2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = bt2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = bt2Var.e;
                        objArr.getClass();
                        if (gwf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return bt2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map n = bt2Var.n();
                return n != null ? n.entrySet().iterator() : new qyd(bt2Var, (byte) 1);
            default:
                Map n2 = bt2Var.n();
                return n2 != null ? n2.keySet().iterator() : new qyd(bt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map n = bt2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!bt2Var.t()) {
                            int w = bt2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = bt2Var.b;
                            obj2.getClass();
                            int[] iArr = bt2Var.c;
                            iArr.getClass();
                            Object[] objArr = bt2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = bt2Var.e;
                            objArr2.getClass();
                            int a = vqf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                bt2Var.r(a, w);
                                bt2Var.h--;
                                bt2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = bt2Var.n();
                if (n2 == null) {
                    if (bt2Var.z(obj) == bt2.y) {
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
        bt2 bt2Var = this.b;
        switch (b) {
        }
        return bt2Var.size();
    }
}
