// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bu2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ cu2 d;

    public bu2(cu2 cu2Var, int i) {
        super((byte) 0, false);
        this.d = cu2Var;
        Object obj = cu2.w;
        this.b = cu2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        cu2 cu2Var = this.d;
        if (i == -1 || i >= cu2Var.size() || !kif.a(obj, cu2Var.g(this.c))) {
            Object obj2 = cu2.w;
            this.c = cu2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        cu2 cu2Var = this.d;
        Map d = cu2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return cu2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        cu2 cu2Var = this.d;
        Map d = cu2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            cu2Var.put(obj2, obj);
            return null;
        }
        Object l = cu2Var.l(i);
        int i2 = this.c;
        Object[] objArr = cu2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
