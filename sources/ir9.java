// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ir9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ir9(wp9 wp9Var, int i, byte b) {
        this.a = b;
        this.b = wp9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                break;
            case 1:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                break;
            case 2:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                break;
            case 3:
                wp9Var.P();
                wp9Var.setSelection(Math.min(i, wp9Var.length()));
                break;
            default:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                break;
        }
    }
}
