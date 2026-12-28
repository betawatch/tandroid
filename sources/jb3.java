// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jb3 extends rma {
    public final /* synthetic */ kb3 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb3(kb3 kb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = kb3Var;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nm.i3(new yw2(this, xo6Var, i), 250L);
        }
    }
}
