// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo0 b;
    public final /* synthetic */ w69 c;

    public /* synthetic */ g79(uo0 uo0Var, w69 w69Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = w69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w69 w69Var = this.c;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new g79(uo0Var, w69Var, (byte) 1));
                break;
            default:
                uo0Var.removeView(w69Var);
                break;
        }
    }
}
