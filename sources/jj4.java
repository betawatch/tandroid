// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jj4 extends hj4 {
    public final /* synthetic */ kj4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj4(kj4 kj4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = kj4Var;
    }

    @Override // hj4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
