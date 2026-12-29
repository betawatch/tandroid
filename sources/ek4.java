// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ek4 extends ck4 {
    public final /* synthetic */ fk4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek4(fk4 fk4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = fk4Var;
    }

    @Override // ck4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
