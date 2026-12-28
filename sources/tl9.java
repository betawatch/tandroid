// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tl9 extends b4 {
    public final boolean m(se6 se6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (se6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(se6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, se6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    se6Var.b(y3Var, ds3.a);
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
            se6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
