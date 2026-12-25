// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w71 b;
    public final /* synthetic */ v71 c;

    public /* synthetic */ u71(w71 w71Var, v71 v71Var, byte b) {
        this.a = b;
        this.b = w71Var;
        this.c = v71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        v71 v71Var = this.c;
        w71 w71Var = this.b;
        switch (b) {
            case 0:
                w71Var.a.post(new u71(w71Var, v71Var, b2));
                break;
            default:
                w71Var.f0 = false;
                gc2 gc2Var = w71Var.a;
                gc2Var.getMessageObject().N0 = true;
                v71Var.f.clear();
                gc2Var.invalidate();
                break;
        }
    }
}
