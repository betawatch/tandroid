// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class a38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ a38(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
            case 2:
                j38Var.c();
                break;
            case 1:
                j38Var.getClass();
                j38Var.i = new a38(j38Var, (byte) 2);
                break;
            default:
                j38Var.o();
                break;
        }
    }
}
