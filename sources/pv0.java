// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pv0(ww0 ww0Var, String str, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                sw0 sw0Var = ww0Var.a;
                if (sw0Var != null) {
                    sw0Var.c(str);
                    break;
                }
                break;
            default:
                ww0Var.R = false;
                ww0Var.T = 0L;
                ww0Var.a0 = false;
                ww0Var.b = str;
                ww0Var.a();
                sw0 sw0Var2 = ww0Var.a;
                if (sw0Var2 != null) {
                    sw0Var2.onResume();
                    ww0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
