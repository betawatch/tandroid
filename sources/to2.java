// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class to2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo2 b;

    public /* synthetic */ to2(wo2 wo2Var, byte b) {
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
                Map d = wo2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = wo2Var.f(entry.getKey());
                    if (f != -1 && Objects.equals(wo2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = wo2Var.d();
                return d != null ? d.entrySet().iterator() : new so2(wo2Var, (byte) 1);
            default:
                Map d2 = wo2Var.d();
                return d2 != null ? d2.keySet().iterator() : new so2(wo2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map d = wo2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wo2Var.i()) {
                            int e = wo2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wo2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = wo2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = wo2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = wo2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = xoh.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                wo2Var.h(c, e);
                                wo2Var.h--;
                                wo2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = wo2Var.d();
                if (d2 == null) {
                    if (wo2Var.j(obj) != wo2.w) {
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
        wo2 wo2Var = this.b;
        switch (b) {
        }
        return wo2Var.size();
    }
}
