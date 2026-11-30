// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fl9(tj9 tj9Var, int i, byte b) {
        this.a = b;
        this.b = tj9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                break;
            case 1:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                break;
            case 2:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                break;
            case 3:
                tj9Var.O();
                tj9Var.setSelection(Math.min(i, tj9Var.length()));
                break;
            default:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                break;
        }
    }
}
