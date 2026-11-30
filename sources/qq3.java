// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq3 b;

    public /* synthetic */ qq3(rq3 rq3Var, byte b) {
        this.a = b;
        this.b = rq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rq3 rq3Var = this.b;
        switch (b) {
            case 0:
                if (rq3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) rq3Var.getParent()).removeView(rq3Var);
                    break;
                }
                break;
            default:
                rq3Var.a();
                break;
        }
    }
}
