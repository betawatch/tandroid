// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kn9 extends w16 {
    public final jc1 e;

    public kn9(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override // w16
    public final boolean k() {
        return false;
    }

    @Override // w16
    public final void l(Throwable th) {
        this.e.resumeWith(ojc.a);
    }
}
