// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class iz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz4 b;

    public /* synthetic */ iz4(lz4 lz4Var, byte b) {
        this.a = b;
        this.b = lz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lz4 lz4Var = this.b;
        switch (b) {
            case 0:
                lz4Var.dismiss();
                break;
            default:
                lz4Var.A0();
                break;
        }
    }
}
