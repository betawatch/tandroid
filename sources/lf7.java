// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ TL_update.TL_updatePeerBlocked c;

    public /* synthetic */ lf7(pk7 pk7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new lf7(pk7Var, tL_updatePeerBlocked, b2));
                break;
            default:
                long F1 = fc7.F1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                if (!z) {
                    longSparseIntArray.delete(F1);
                } else if (longSparseIntArray.indexOfKey(F1) < 0) {
                    longSparseIntArray.put(F1, 1);
                }
                pk7Var.getNotificationCenter().k(46, new Object[0]);
                pk7Var.Q1().m0(F1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                break;
        }
    }
}
