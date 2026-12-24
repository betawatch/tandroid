// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class mp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    public /* synthetic */ mp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                tp4Var.t();
                if (tp4Var.b.i()) {
                    bm.h3(this, 500L);
                    break;
                }
                break;
            default:
                if (!tp4Var.b.F()) {
                    tp4Var.x = false;
                    tp4Var.q(false);
                    tp4Var.z = false;
                    break;
                } else {
                    bm.h3(this, 1500L);
                    break;
                }
        }
    }
}
