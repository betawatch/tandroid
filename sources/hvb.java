// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hvb extends jja {
    public final /* synthetic */ jvb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hvb(jvb jvbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = jvbVar;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = fl6Var.m();
            uvb uvbVar = this.Q2.a;
            if (m == 1) {
                uvbVar.n0.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                uvbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(fl6Var.m()), null, null);
            }
        }
    }
}
