// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rpd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur2 b;

    public /* synthetic */ rpd(ur2 ur2Var, byte b) {
        this.a = b;
        this.b = ur2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                ur2Var.clear();
                break;
            default:
                ur2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map m = ur2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = ur2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = ur2Var.e;
                        objArr.getClass();
                        if (vkf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ur2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map m = ur2Var.m();
                return m != null ? m.entrySet().iterator() : new yod(ur2Var, (byte) 1);
            default:
                Map m2 = ur2Var.m();
                return m2 != null ? m2.keySet().iterator() : new yod(ur2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map m = ur2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!ur2Var.p()) {
                            int q = ur2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = ur2Var.b;
                            obj2.getClass();
                            int[] iArr = ur2Var.c;
                            iArr.getClass();
                            Object[] objArr = ur2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = ur2Var.e;
                            objArr2.getClass();
                            int a = vif.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                ur2Var.o(a, q);
                                ur2Var.h--;
                                ur2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = ur2Var.m();
                if (m2 == null) {
                    if (ur2Var.v(obj) == ur2.x) {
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
        ur2 ur2Var = this.b;
        switch (b) {
        }
        return ur2Var.size();
    }
}
