// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ih4 extends gh4 {
    public final /* synthetic */ jh4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih4(jh4 jh4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = jh4Var;
    }

    @Override // gh4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.q0(tL_exportedChatlistInvite);
    }
}
