// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ ica c;
    public final /* synthetic */ String d;

    public /* synthetic */ hp1(rx1 rx1Var, ica icaVar, String str, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = icaVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ica icaVar = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                icaVar.dismiss();
                an.g(str);
                x51.b0(rx1Var).i(qo6.M0(2131745899, null)).j();
                break;
            case 1:
                rx1Var.getClass();
                icaVar.dismiss();
                an.g(str);
                x51.b0(rx1Var).i(qo6.M0(2131742645, null)).j();
                break;
            case 2:
                icaVar.dismiss();
                an.g(str);
                x51.b0(rx1Var).i(qo6.M0(2131752496, null)).j();
                break;
            default:
                icaVar.dismiss();
                an.g("@".concat(str));
                x51.b0(rx1Var).i(qo6.M0(2131743114, null)).j();
                break;
        }
    }
}
