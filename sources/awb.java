// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class awb extends zja {
    public final /* synthetic */ cwb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awb(cwb cwbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = cwbVar;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = am6Var.m();
            nwb nwbVar = this.Q2.a;
            if (m == 1) {
                nwbVar.n0.m(((TLRPC.Dialog) am6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                nwbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(am6Var.m()), null, null);
            }
        }
    }
}
