// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class un4 extends sn4 {
    public final /* synthetic */ vn4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un4(vn4 vn4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = vn4Var;
    }

    @Override // sn4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
