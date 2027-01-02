// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k00 b;

    public /* synthetic */ r0a(k00 k00Var, byte b) {
        this.a = b;
        this.b = k00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k00 k00Var = this.b;
        switch (b) {
            case 0:
                pm.J3(((wz9) k00Var.j2).h);
                break;
            default:
                k00Var.requestFocus();
                break;
        }
    }
}
