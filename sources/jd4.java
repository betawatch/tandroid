// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class jd4 implements bl6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td4 b;

    public /* synthetic */ jd4(td4 td4Var, byte b) {
        this.a = b;
        this.b = td4Var;
    }

    @Override // bl6
    public final void invoke(Object obj) {
        byte b = this.a;
        td4 td4Var = this.b;
        xw8 xw8Var = (xw8) obj;
        switch (b) {
            case 2:
                xw8Var.L(td4Var.P);
                break;
            default:
                xw8Var.D(td4Var.R);
                break;
        }
    }
}
