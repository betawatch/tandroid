// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g0b extends jxa {
    public final /* synthetic */ e T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0b(Context context, String str, String str2, h8c h8cVar, e eVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = eVar;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cn.h3(new s89(this.T2, mv6Var, i, (byte) 11), 100L);
    }
}
