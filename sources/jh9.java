// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jh9 extends b4 {
    public final boolean m(da6 da6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (da6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(da6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, da6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    da6Var.b(y3Var, bp3.a);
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
            da6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
