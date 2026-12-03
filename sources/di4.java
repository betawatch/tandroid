// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class di4 extends bi4 {
    public final /* synthetic */ ei4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di4(ei4 ei4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = ei4Var;
    }

    @Override // bi4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
