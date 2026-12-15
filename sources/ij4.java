// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ij4 extends gj4 {
    public final /* synthetic */ jj4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij4(jj4 jj4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = jj4Var;
    }

    @Override // gj4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
