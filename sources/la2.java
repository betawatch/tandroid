// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya2 b;

    public /* synthetic */ la2(ya2 ya2Var, byte b) {
        this.a = b;
        this.b = ya2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ya2 ya2Var = this.b;
        switch (b) {
            case 0:
                ya2Var.d0 = true;
                ya2Var.h0();
                break;
            case 1:
                ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(ya2Var.a0));
                ya2Var.e0();
                break;
            case 2:
                ya2Var.g0(false);
                break;
            case 3:
                ya2Var.d0 = true;
                if (ya2Var.b.length() > 0) {
                    ya2Var.c0(ya2Var.b.getText().toString());
                }
                ya2Var.h0();
                break;
            case 4:
                ya2Var.e0();
                break;
            default:
                ya2Var.g0(true);
                break;
        }
    }
}
