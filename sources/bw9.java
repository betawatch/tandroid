// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bw9 extends l86 {
    public final zd1 e;

    public bw9(zd1 zd1Var) {
        this.e = zd1Var;
    }

    @Override // l86
    public final boolean k() {
        return false;
    }

    @Override // l86
    public final void l(Throwable th) {
        this.e.resumeWith(nuc.a);
    }
}
