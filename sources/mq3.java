// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq3 b;

    public /* synthetic */ mq3(sq3 sq3Var, byte b) {
        this.a = b;
        this.b = sq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                sq3Var.b();
                break;
            case 1:
                sq3Var.e = false;
                pq3 pq3Var = sq3Var.s;
                if (pq3Var != null) {
                    pq3Var.a(true);
                    sq3Var.s = null;
                }
                rq3 rq3Var = sq3Var.n;
                if (rq3Var != null) {
                    rq3Var.a();
                }
                sq3Var.c = false;
                sq3Var.d();
                break;
            default:
                if (sq3Var.c && sq3Var.r != null) {
                    sq3Var.n.b(R.raw.error, 3500, xd6.N0("VideoConvertFail"));
                    sq3Var.c = false;
                    sq3Var.d();
                    break;
                }
                break;
        }
    }
}
