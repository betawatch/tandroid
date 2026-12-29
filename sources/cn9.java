// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gn9 b;

    public /* synthetic */ cn9(gn9 gn9Var, byte b) {
        this.a = b;
        this.b = gn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gn9 gn9Var = this.b;
        switch (b) {
            case 0:
                gn9Var.U0();
                break;
            default:
                gn9Var.g2.O(true);
                nm.i3(new cn9(gn9Var, (byte) 0), 150L);
                break;
        }
    }
}
