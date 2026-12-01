// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw7 b;

    public /* synthetic */ pw7(tw7 tw7Var, byte b) {
        this.a = b;
        this.b = tw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tw7 tw7Var = this.b;
        switch (b) {
            case 0:
                if (tw7Var.g2) {
                    tw7Var.g2 = false;
                    tw7Var.Y1.setLoading(false);
                    tw7Var.V0();
                    break;
                }
                break;
            case 1:
                if (!tw7Var.e2) {
                    tw7Var.e2 = true;
                    tw7Var.d2 = false;
                    tw7Var.c2 = false;
                    tw7Var.dismiss();
                    Runnable runnable = tw7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!tw7Var.f2) {
                    tw7Var.f2 = true;
                    k95 k95Var = tw7Var.o2;
                    if (k95Var != null) {
                        k95Var.run();
                        break;
                    }
                }
                break;
            case 2:
                tw7Var.U0();
                break;
            default:
                tw7Var.dismiss();
                break;
        }
    }
}
