// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j34 extends m14 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ p54 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(p54 p54Var, e eVar, Context context, cyb cybVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, cybVar, arrayList);
        this.N1 = p54Var;
        this.M1 = stickerSet;
    }

    @Override // m14
    public final void A0(boolean z) {
        p54 p54Var = this.N1;
        ArrayList arrayList = p54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        p54Var.U();
    }

    @Override // m14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
