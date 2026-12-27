// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ut2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ vt2 d;

    public ut2(vt2 vt2Var, int i) {
        super((byte) 0, false);
        this.d = vt2Var;
        Object obj = vt2.w;
        this.b = vt2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        vt2 vt2Var = this.d;
        if (i == -1 || i >= vt2Var.size() || !l1h.a(obj, vt2Var.g(this.c))) {
            Object obj2 = vt2.w;
            this.c = vt2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        vt2 vt2Var = this.d;
        Map d = vt2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return vt2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        vt2 vt2Var = this.d;
        Map d = vt2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            vt2Var.put(obj2, obj);
            return null;
        }
        Object l = vt2Var.l(i);
        int i2 = this.c;
        Object[] objArr = vt2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
