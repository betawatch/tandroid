// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ni2 extends fz5 implements mi2 {
    public final pi2 e;

    public ni2(pi2 pi2Var) {
        this.e = pi2Var;
    }

    @Override // mi2
    public final boolean a(Throwable th) {
        return j().m(th);
    }

    @Override // mi2
    public final bz5 getParent() {
        return j();
    }

    @Override // fz5
    public final boolean k() {
        return true;
    }

    @Override // fz5
    public final void l(Throwable th) {
        ((pz5) this.e).i(j());
    }
}
