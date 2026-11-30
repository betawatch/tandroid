// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gg4 extends eg4 {
    public final /* synthetic */ hg4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg4(hg4 hg4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = hg4Var;
    }

    @Override // eg4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.p0(tL_exportedChatlistInvite);
    }
}
