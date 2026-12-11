// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class hd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ TL_update.TL_updatePeerBlocked c;

    public /* synthetic */ hd7(li7 li7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                am.f3(new hd7(li7Var, tL_updatePeerBlocked, b2));
                break;
            default:
                long C1 = ca7.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = li7Var.z0;
                if (!z) {
                    longSparseIntArray.delete(C1);
                } else if (longSparseIntArray.indexOfKey(C1) < 0) {
                    longSparseIntArray.put(C1, 1);
                }
                li7Var.getNotificationCenter().k(46, new Object[0]);
                li7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                break;
        }
    }
}
