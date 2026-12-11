// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ui4 extends si4 {
    public final /* synthetic */ vi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui4(vi4 vi4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = vi4Var;
    }

    @Override // si4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
