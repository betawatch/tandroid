// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ng4 extends lg4 {
    public final /* synthetic */ og4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng4(og4 og4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = og4Var;
    }

    @Override // lg4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
