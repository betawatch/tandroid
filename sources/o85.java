// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q85 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o85(q85 q85Var, boolean z, byte b) {
        this.a = b;
        this.b = q85Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        q85 q85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q85Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    q85Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
