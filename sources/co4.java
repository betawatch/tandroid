// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class co4 extends ao4 {
    public final /* synthetic */ do4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co4(do4 do4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = do4Var;
    }

    @Override // ao4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
