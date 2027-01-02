// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s94 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea4 b;

    public /* synthetic */ s94(ea4 ea4Var, byte b) {
        this.a = b;
        this.b = ea4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ea4 ea4Var = this.b;
        switch (b) {
            case 0:
                ea4Var.C();
                break;
            default:
                ea4Var.requestLayout();
                break;
        }
    }
}
