// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a34(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                r44 r44Var = ((b34) obj).G;
                try {
                    x86 x86Var = new x86(r44Var.Q.getContext(), 0, f);
                    x86Var.a = i;
                    r44Var.R.v0(x86Var);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                y6a y6aVar = (y6a) obj;
                try {
                    x86 x86Var2 = new x86(y6aVar.i0.getContext(), 0, f);
                    x86Var2.a = i;
                    y6aVar.s0.v0(x86Var2);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
        }
    }
}
