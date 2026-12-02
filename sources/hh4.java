// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
