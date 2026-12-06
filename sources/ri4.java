// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ri4 extends pi4 {
    public final /* synthetic */ si4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri4(si4 si4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = si4Var;
    }

    @Override // pi4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
