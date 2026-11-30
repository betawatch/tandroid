// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mg4 extends kg4 {
    public final /* synthetic */ ng4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg4(ng4 ng4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = ng4Var;
    }

    @Override // kg4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.q0(tL_exportedChatlistInvite);
    }
}
