// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws8 b;

    public /* synthetic */ os8(ws8 ws8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ws8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws8 ws8Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new os8(ws8Var, (byte) 3));
                yd2 yd2Var = ws8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = ws8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                su1 su1Var = ws8Var.f0;
                if (su1Var != null) {
                    bm.g3(su1Var);
                    ws8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                ws8Var.b(false);
                break;
            case 2:
                ws8Var.b(false);
                break;
            default:
                ws8Var.c();
                break;
        }
    }

    public /* synthetic */ os8(ws8 ws8Var, byte b) {
        this.a = b;
        this.b = ws8Var;
    }
}
