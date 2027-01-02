// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hmg extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo2 b;

    public /* synthetic */ hmg(wo2 wo2Var, byte b) {
        this.a = b;
        this.b = wo2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                wo2Var.clear();
                break;
            default:
                wo2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map n = wo2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = wo2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = wo2Var.e;
                        objArr.getClass();
                        if (gni.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wo2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map n = wo2Var.n();
                return n != null ? n.entrySet().iterator() : new wlg(wo2Var, (byte) 1);
            default:
                Map n2 = wo2Var.n();
                return n2 != null ? n2.keySet().iterator() : new wlg(wo2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map n = wo2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wo2Var.t()) {
                            int w = wo2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wo2Var.b;
                            obj2.getClass();
                            int[] iArr = wo2Var.c;
                            iArr.getClass();
                            Object[] objArr = wo2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = wo2Var.e;
                            objArr2.getClass();
                            int a = thi.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                wo2Var.r(a, w);
                                wo2Var.h--;
                                wo2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = wo2Var.n();
                if (n2 == null) {
                    if (wo2Var.z(obj) == wo2.y) {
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
        wo2 wo2Var = this.b;
        switch (b) {
        }
        return wo2Var.size();
    }
}
