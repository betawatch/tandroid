// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ui6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;

    public /* synthetic */ ui6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hm.c3(new z76(this, (byte) 12));
                break;
            default:
                if (this.b.U != null) {
                    hm.c3(new z76(this, (byte) 13));
                    break;
                }
                break;
        }
    }
}
