// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nq2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ oq2 d;

    public nq2(oq2 oq2Var, int i) {
        super((byte) 0, false);
        this.d = oq2Var;
        Object obj = oq2.w;
        this.b = oq2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        oq2 oq2Var = this.d;
        if (i == -1 || i >= oq2Var.size() || !q0f.a(obj, oq2Var.g(this.c))) {
            Object obj2 = oq2.w;
            this.c = oq2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        oq2 oq2Var = this.d;
        Map d = oq2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return oq2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        oq2 oq2Var = this.d;
        Map d = oq2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            oq2Var.put(obj2, obj);
            return null;
        }
        Object l = oq2Var.l(i);
        int i2 = this.c;
        Object[] objArr = oq2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
