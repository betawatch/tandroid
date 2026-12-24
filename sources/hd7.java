// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hd7 implements ny2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr b;
    public final /* synthetic */ rn6 c;
    public final /* synthetic */ w67 d;

    public /* synthetic */ hd7(lr lrVar, rn6 rn6Var, w67 w67Var, byte b) {
        this.a = b;
        this.b = lrVar;
        this.c = rn6Var;
        this.d = w67Var;
    }

    @Override // ny2
    public final void accept(Object obj) {
        byte b = this.a;
        w67 w67Var = this.d;
        rn6 rn6Var = this.c;
        lr lrVar = this.b;
        jd7 jd7Var = (jd7) obj;
        switch (b) {
            case 0:
                jd7Var.v(lrVar.b, (fd7) lrVar.c, rn6Var, w67Var);
                break;
            default:
                jd7Var.t(lrVar.b, (fd7) lrVar.c, rn6Var, w67Var);
                break;
        }
    }
}
