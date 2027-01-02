// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class no9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ no9(bp9 bp9Var, Exception exc, byte b) {
        this.a = b;
        this.b = bp9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        bp9 bp9Var = this.b;
        switch (b) {
            case 0:
                bp9Var.l(exc);
                break;
            case 1:
                bp9Var.l(exc);
                break;
            case 2:
                bp9Var.l(exc);
                break;
            default:
                bp9Var.l(exc);
                break;
        }
    }
}
