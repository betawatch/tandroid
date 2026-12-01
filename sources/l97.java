// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa7 b;

    public /* synthetic */ l97(aa7 aa7Var, byte b) {
        this.a = b;
        this.b = aa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                aa7Var.l();
                break;
            case 1:
                aa7Var.getClass();
                kua.f(false);
                kua kuaVar = aa7Var.i0;
                if (kuaVar != null) {
                    kuaVar.b(aa7Var.F);
                }
                gl.d3(new l97(aa7Var, b2));
                break;
            case 2:
                kua.f(false);
                kua kuaVar2 = aa7Var.i0;
                if (kuaVar2 != null) {
                    kuaVar2.b(aa7Var.F);
                }
                gl.d3(new l97(aa7Var, (byte) 3));
                break;
            default:
                aa7Var.k();
                break;
        }
    }
}
