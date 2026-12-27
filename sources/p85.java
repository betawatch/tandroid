// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r85 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p85(r85 r85Var, boolean z, byte b) {
        this.a = b;
        this.b = r85Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        r85 r85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    r85Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    r85Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
