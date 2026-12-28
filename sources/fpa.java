// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fpa extends rma {
    public final /* synthetic */ e T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpa(Context context, String str, String str2, wie wieVar, e eVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = eVar;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        nm.i3(new wz8(this.T2, xo6Var, i, (byte) 13), 100L);
    }
}
