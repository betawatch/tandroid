// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uk9 extends b4 {
    public final boolean m(lc6 lc6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (lc6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(lc6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, lc6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    lc6Var.b(y3Var, vq3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        v3Var = new v3(th);
                    } catch (Throwable unused) {
                        v3Var = v3.b;
                    }
                    b4.f.b(this, y3Var, v3Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof u3) {
            lc6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
