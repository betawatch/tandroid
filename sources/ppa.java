// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ppa extends nma {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppa(Context context, String str, String str2, iwb iwbVar, e eVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = eVar;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new qz8(this.Q2, wn6Var, i, (byte) 11), 100L);
    }
}
