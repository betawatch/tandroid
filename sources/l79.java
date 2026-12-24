// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l79 extends jxa {
    public final /* synthetic */ m79 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l79(m79 m79Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = m79Var;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cn.h3(new l49(this, mv6Var, i, (byte) 16), 250L);
        }
    }
}
