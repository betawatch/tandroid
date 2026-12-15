// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gj4 extends ej4 {
    public final /* synthetic */ hj4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj4(hj4 hj4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = hj4Var;
    }

    @Override // ej4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
