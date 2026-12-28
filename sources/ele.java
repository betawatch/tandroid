// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ele extends rma {
    public final /* synthetic */ uv8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ele(uv8 uv8Var, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = uv8Var;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = xo6Var.m();
            ple pleVar = (ple) this.T2.b;
            if (m == 1) {
                pleVar.q0.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                pleVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(xo6Var.m()), null, null);
            }
        }
    }
}
