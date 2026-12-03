// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                    w86 w86Var = new w86(r44Var.Q.getContext(), 0, f);
                    w86Var.a = i;
                    r44Var.R.v0(w86Var);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                x6a x6aVar = (x6a) obj;
                try {
                    w86 w86Var2 = new w86(x6aVar.i0.getContext(), 0, f);
                    w86Var2.a = i;
                    x6aVar.s0.v0(w86Var2);
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
        }
    }
}
