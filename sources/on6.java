// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class on6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn6 b;

    public /* synthetic */ on6(pn6 pn6Var, byte b) {
        this.a = b;
        this.b = pn6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new g86(this, (byte) 14));
                break;
            default:
                if (this.b.U != null) {
                    bm.f3(new g86(this, (byte) 15));
                    break;
                }
                break;
        }
    }
}
