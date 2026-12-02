// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hh4 extends fh4 {
    public final /* synthetic */ ih4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh4(ih4 ih4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = ih4Var;
    }

    @Override // fh4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
