// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fka extends dha {
    public final /* synthetic */ e U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fka(Context context, String str, String str2, wqb wqbVar, e eVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = eVar;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        hm.d3(new p59(this.U2, zj6Var, i, (byte) 8), 100L);
    }
}
