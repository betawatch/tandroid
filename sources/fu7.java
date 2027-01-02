// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu7 b;

    public /* synthetic */ fu7(iu7 iu7Var, byte b) {
        this.a = b;
        this.b = iu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iu7 iu7Var = this.b;
        switch (b) {
            case 0:
                iu7Var.i0();
                break;
            default:
                iu7Var.h0();
                break;
        }
    }
}
