// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qoa implements iw2, ex2 {
    public final iw2 a;
    public final uw2 b;

    public qoa(iw2 iw2Var, uw2 uw2Var) {
        this.a = iw2Var;
        this.b = uw2Var;
    }

    @Override // ex2
    public final ex2 getCallerFrame() {
        iw2 iw2Var = this.a;
        if (iw2Var instanceof ex2) {
            return (ex2) iw2Var;
        }
        return null;
    }

    @Override // iw2
    public final uw2 getContext() {
        return this.b;
    }

    @Override // iw2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
