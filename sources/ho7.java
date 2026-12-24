// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ho7(oy2 oy2Var, int i, byte b) {
        this.a = b;
        this.b = oy2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.accept(Integer.valueOf(i));
                break;
            default:
                oy2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
