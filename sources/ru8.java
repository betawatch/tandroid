// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu8 b;

    public /* synthetic */ ru8(uu8 uu8Var, byte b) {
        this.a = b;
        this.b = uu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uu8 uu8Var = this.b;
        switch (b) {
            case 0:
                uu8Var.invalidate();
                break;
            default:
                lc9 lc9Var = uu8Var.L;
                lc9Var.getAnimatedDrawable().J(0, true, false);
                lc9Var.d();
                break;
        }
    }
}
