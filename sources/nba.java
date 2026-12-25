// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class nba extends b2 implements s23 {
    public final v13 e;

    public nba(v13 v13Var, i23 i23Var) {
        super(i23Var, true);
        this.e = v13Var;
    }

    @Override // s86
    public final boolean A() {
        return true;
    }

    @Override // s86
    public void f(Object obj) {
        nrc.c(fdf.a(this.e), s0f.a(obj));
    }

    @Override // s86
    public void g(Object obj) {
        this.e.resumeWith(s0f.a(obj));
    }

    @Override // s23
    public final s23 getCallerFrame() {
        v13 v13Var = this.e;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }
}
