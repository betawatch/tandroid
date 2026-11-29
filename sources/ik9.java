// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ik9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ik9(vi9 vi9Var, int i, byte b) {
        this.a = b;
        this.b = vi9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                break;
            case 1:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                break;
            case 2:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                break;
            case 3:
                vi9Var.O();
                vi9Var.setSelection(Math.min(i, vi9Var.length()));
                break;
            default:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                break;
        }
    }
}
