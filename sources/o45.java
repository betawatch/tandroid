// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class o45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q45 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o45(q45 q45Var, boolean z, byte b) {
        this.a = b;
        this.b = q45Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        q45 q45Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q45Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    q45Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
