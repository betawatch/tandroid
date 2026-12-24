// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eo6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo6 b;

    public /* synthetic */ eo6(fo6 fo6Var, byte b) {
        this.a = b;
        this.b = fo6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.g3(new v86(this, (byte) 14));
                break;
            default:
                if (this.b.U != null) {
                    bm.g3(new v86(this, (byte) 15));
                    break;
                }
                break;
        }
    }
}
