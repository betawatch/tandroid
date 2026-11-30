// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ela extends dia {
    public final /* synthetic */ e U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ela(Context context, String str, String str2, trb trbVar, e eVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = eVar;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        hl.e3(new o69(this.U2, ik6Var, i, (byte) 8), 100L);
    }
}
