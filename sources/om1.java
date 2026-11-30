// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ dy9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ om1(cv1 cv1Var, dy9 dy9Var, String str, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = dy9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        dy9 dy9Var = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                dy9Var.dismiss();
                hl.g(str);
                e31.b0(cv1Var).i(xd6.M0(2131746054, null)).j();
                break;
            case 1:
                cv1Var.getClass();
                dy9Var.dismiss();
                hl.g(str);
                e31.b0(cv1Var).i(xd6.M0(2131742844, null)).j();
                break;
            case 2:
                dy9Var.dismiss();
                hl.g(str);
                e31.b0(cv1Var).i(xd6.M0(2131752526, null)).j();
                break;
            default:
                dy9Var.dismiss();
                hl.g("@".concat(str));
                e31.b0(cv1Var).i(xd6.M0(2131743312, null)).j();
                break;
        }
    }
}
