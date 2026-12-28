// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uy8 extends rma {
    public final /* synthetic */ vy8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy8(vy8 vy8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = vy8Var;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nm.i3(new fw8(this, xo6Var, i, (byte) 13), 250L);
        }
    }
}
