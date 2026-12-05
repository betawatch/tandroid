// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ni4 extends li4 {
    public final /* synthetic */ oi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni4(oi4 oi4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = oi4Var;
    }

    @Override // li4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
