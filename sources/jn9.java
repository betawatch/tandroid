// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jn9 extends w16 {
    public final x16 e;

    public jn9(x16 x16Var) {
        this.e = x16Var;
    }

    @Override // w16
    public final boolean k() {
        return false;
    }

    @Override // w16
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        x16 x16Var = this.e;
        if (z) {
            x16Var.resumeWith(c9f.a(((js2) v).a));
        } else {
            x16Var.resumeWith(gqd.a(v));
        }
    }
}
