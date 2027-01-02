// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lv0(sw0 sw0Var, String str, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sw0 sw0Var = this.b;
        switch (b) {
            case 0:
                ow0 ow0Var = sw0Var.a;
                if (ow0Var != null) {
                    ow0Var.c(str);
                    break;
                }
                break;
            default:
                sw0Var.R = false;
                sw0Var.T = 0L;
                sw0Var.a0 = false;
                sw0Var.b = str;
                sw0Var.a();
                ow0 ow0Var2 = sw0Var.a;
                if (ow0Var2 != null) {
                    ow0Var2.onResume();
                    sw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
