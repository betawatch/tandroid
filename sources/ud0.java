// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ud0 implements rb1 {
    public final td0[] a;

    public ud0(td0[] td0VarArr) {
        this.a = td0VarArr;
    }

    @Override // rb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (td0 td0Var : this.a) {
            fr3 fr3Var = td0Var.f;
            if (fr3Var == null) {
                pv5.e("handle");
                throw null;
            }
            fr3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
