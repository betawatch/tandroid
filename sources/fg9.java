// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;

    public /* synthetic */ fg9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                int i = hg9Var.a;
                ig9 ig9Var = hg9Var.w;
                if (i != 0) {
                    ig9Var.onBackPressed();
                    break;
                } else {
                    ig9Var.dismiss();
                    break;
                }
            default:
                gl.F3(hg9Var.n.d);
                break;
        }
    }
}
