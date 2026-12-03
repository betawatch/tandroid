// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ar2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ br2 d;

    public ar2(br2 br2Var, int i) {
        super((byte) 0, false);
        this.d = br2Var;
        Object obj = br2.w;
        this.b = br2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        br2 br2Var = this.d;
        if (i == -1 || i >= br2Var.size() || !n1f.a(obj, br2Var.g(this.c))) {
            Object obj2 = br2.w;
            this.c = br2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        br2 br2Var = this.d;
        Map d = br2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return br2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        br2 br2Var = this.d;
        Map d = br2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            br2Var.put(obj2, obj);
            return null;
        }
        Object l = br2Var.l(i);
        int i2 = this.c;
        Object[] objArr = br2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
