// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cj6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;

    public /* synthetic */ cj6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hl.d3(new hb6(this, (byte) 9));
                break;
            default:
                if (this.b.U != null) {
                    hl.d3(new hb6(this, (byte) 10));
                    break;
                }
                break;
        }
    }
}
