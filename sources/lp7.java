// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lp7(hq7 hq7Var, int i, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dq7 dq7Var;
        byte b = this.a;
        int i = this.c;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                if (!hq7Var.h && (dq7Var = hq7Var.b[i].g) != null) {
                    dq7Var.post(new lp7(hq7Var, i, (byte) 2));
                    break;
                }
                break;
            case 1:
                hq7Var.Z0(i);
                hq7Var.X0(i);
                break;
            case 2:
                hq7Var.X0(i);
                break;
            default:
                hq7Var.Z0(i);
                hq7Var.X0(i);
                hq7Var.v1();
                hq7Var.s1(i, false);
                break;
        }
    }
}
