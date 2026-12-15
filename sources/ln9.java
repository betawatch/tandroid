// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ln9 extends y16 {
    public final z16 e;

    public ln9(z16 z16Var) {
        this.e = z16Var;
    }

    @Override // y16
    public final boolean k() {
        return false;
    }

    @Override // y16
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        z16 z16Var = this.e;
        if (z) {
            z16Var.resumeWith(e9f.a(((js2) v).a));
        } else {
            z16Var.resumeWith(iqd.a(v));
        }
    }
}
