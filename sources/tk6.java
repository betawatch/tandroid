// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tk6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk6 b;

    public /* synthetic */ tk6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new pc6(this, (byte) 11));
                break;
            default:
                if (this.b.U != null) {
                    ol.d3(new pc6(this, (byte) 12));
                    break;
                }
                break;
        }
    }
}
