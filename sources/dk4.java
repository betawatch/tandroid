// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dk4 extends bk4 {
    public final /* synthetic */ ek4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk4(ek4 ek4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = ek4Var;
    }

    @Override // bk4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
