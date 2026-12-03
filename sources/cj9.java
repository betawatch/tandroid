// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cj9 extends b4 {
    public final boolean m(ub6 ub6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (ub6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(ub6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, ub6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    ub6Var.b(y3Var, pq3.a);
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
            ub6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
