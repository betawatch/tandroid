// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn8 b;

    public /* synthetic */ hn8(pn8 pn8Var, boolean z) {
        this.a = (byte) 0;
        this.b = pn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pn8 pn8Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new hn8(pn8Var, (byte) 3));
                ld2 ld2Var = pn8Var.M;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    ld2 ld2Var2 = pn8Var.M;
                    ld2Var2.g6 = null;
                    ld2Var2.invalidate();
                }
                uu1 uu1Var = pn8Var.f0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    pn8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                pn8Var.b(false);
                break;
            case 2:
                pn8Var.b(false);
                break;
            default:
                pn8Var.c();
                break;
        }
    }

    public /* synthetic */ hn8(pn8 pn8Var, byte b) {
        this.a = b;
        this.b = pn8Var;
    }
}
