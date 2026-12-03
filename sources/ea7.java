// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta7 b;

    public /* synthetic */ ea7(ta7 ta7Var, byte b) {
        this.a = b;
        this.b = ta7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                ta7Var.l();
                break;
            case 1:
                ta7Var.getClass();
                eva.f(false);
                eva evaVar = ta7Var.i0;
                if (evaVar != null) {
                    evaVar.b(ta7Var.F);
                }
                ol.d3(new ea7(ta7Var, b2));
                break;
            case 2:
                eva.f(false);
                eva evaVar2 = ta7Var.i0;
                if (evaVar2 != null) {
                    evaVar2.b(ta7Var.F);
                }
                ol.d3(new ea7(ta7Var, (byte) 3));
                break;
            default:
                ta7Var.k();
                break;
        }
    }
}
