// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh5 b;

    public /* synthetic */ lh5(mh5 mh5Var, byte b) {
        this.a = b;
        this.b = mh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mh5 mh5Var = this.b;
        switch (b) {
            case 0:
                int width = mh5Var.getWidth();
                int height = mh5Var.getHeight();
                if (mh5Var.w && !mh5Var.y && width > 0 && height > 0 && !mh5Var.a.isEmpty() && mh5Var.F > 0.0f && mh5Var.b() && Math.abs(Math.log((width / height) / mh5Var.F)) > 0.06d) {
                    mh5Var.f(true);
                    break;
                }
                break;
            default:
                if (mh5Var.y) {
                    mh5Var.g();
                    mh5Var.post(new lh5(mh5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
