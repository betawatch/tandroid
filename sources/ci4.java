// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ci4 extends ai4 {
    public final /* synthetic */ di4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci4(di4 di4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = di4Var;
    }

    @Override // ai4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
