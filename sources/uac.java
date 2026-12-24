// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uac extends jxa {
    public final /* synthetic */ wac T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uac(wac wacVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = wacVar;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = mv6Var.m();
            hbc hbcVar = this.T2.a;
            if (m == 1) {
                hbcVar.q0.m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                hbcVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
            }
        }
    }
}
