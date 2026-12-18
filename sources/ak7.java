// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ TL_update.TL_updatePeerBlocked c;

    public /* synthetic */ ak7(ep7 ep7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new ak7(ep7Var, tL_updatePeerBlocked, b2));
                break;
            default:
                long C1 = ug7.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(C1);
                } else if (longSparseIntArray.indexOfKey(C1) < 0) {
                    longSparseIntArray.put(C1, 1);
                }
                ep7Var.getNotificationCenter().k(46, new Object[0]);
                ep7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                break;
        }
    }
}
