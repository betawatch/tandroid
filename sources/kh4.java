// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh4 b;

    public /* synthetic */ kh4(xh4 xh4Var, byte b) {
        this.a = b;
        this.b = xh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xh4 xh4Var = this.b;
        switch (b) {
            case 0:
                xh4Var.C();
                break;
            default:
                xh4Var.requestLayout();
                break;
        }
    }
}
