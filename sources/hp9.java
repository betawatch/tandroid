// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hp9 extends j26 {
    public final k26 e;

    public hp9(k26 k26Var) {
        this.e = k26Var;
    }

    @Override // j26
    public final boolean k() {
        return false;
    }

    @Override // j26
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof hs2;
        k26 k26Var = this.e;
        if (z) {
            k26Var.resumeWith(jcf.a(((hs2) v).a));
        } else {
            k26Var.resumeWith(ltd.a(v));
        }
    }
}
