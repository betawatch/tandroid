// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class cb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ TL_update.TL_updatePeerBlocked c;

    public /* synthetic */ cb7(fg7 fg7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new cb7(fg7Var, tL_updatePeerBlocked, b2));
                break;
            default:
                long B1 = z77.B1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                if (!z) {
                    longSparseIntArray.delete(B1);
                } else if (longSparseIntArray.indexOfKey(B1) < 0) {
                    longSparseIntArray.put(B1, 1);
                }
                fg7Var.getNotificationCenter().k(44, new Object[0]);
                fg7Var.O1().m0(B1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                break;
        }
    }
}
