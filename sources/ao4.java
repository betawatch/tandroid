// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ao4 extends yn4 {
    public final /* synthetic */ bo4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao4(bo4 bo4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = bo4Var;
    }

    @Override // yn4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
