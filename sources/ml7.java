// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ml7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TL_update.TL_updatePeerBlocked c;

    public /* synthetic */ ml7(pq7 pq7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ml7(pq7Var, tL_updatePeerBlocked, b2));
                break;
            default:
                long F1 = fi7.F1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(F1);
                } else if (longSparseIntArray.indexOfKey(F1) < 0) {
                    longSparseIntArray.put(F1, 1);
                }
                pq7Var.getNotificationCenter().k(46, new Object[0]);
                pq7Var.R1().m0(F1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                break;
        }
    }
}
