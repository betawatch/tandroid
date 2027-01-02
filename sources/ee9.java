// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ee9 extends d4 {
    public final boolean m(f96 f96Var) {
        x3 x3Var;
        Object obj = this.a;
        if (obj == null) {
            if (f96Var.isDone()) {
                if (d4.f.b(this, null, d4.h(f96Var))) {
                    d4.e(this);
                    return true;
                }
                return false;
            }
            a4 a4Var = new a4(this, f96Var);
            if (d4.f.b(this, null, a4Var)) {
                try {
                    f96Var.b(a4Var, fp3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        x3Var = new x3(th);
                    } catch (Throwable unused) {
                        x3Var = x3.b;
                    }
                    d4.f.b(this, a4Var, x3Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof v3) {
            f96Var.cancel(((v3) obj).a);
        }
        return false;
    }
}
