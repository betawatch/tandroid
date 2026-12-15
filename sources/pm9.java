// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pm9 extends b4 {
    public final boolean m(qe6 qe6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (qe6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(qe6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, qe6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    qe6Var.b(y3Var, or3.a);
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
            qe6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
