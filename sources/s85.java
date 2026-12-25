// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u85 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s85(u85 u85Var, boolean z, byte b) {
        this.a = b;
        this.b = u85Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u85 u85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u85Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    u85Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
