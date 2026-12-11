// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ipa extends gma {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipa(Context context, String str, String str2, ewb ewbVar, e eVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = eVar;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        am.g3(new hz8(this.Q2, vn6Var, i, (byte) 11), 100L);
    }
}
