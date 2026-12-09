// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u24 extends y04 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ a54 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(a54 a54Var, e eVar, Context context, iwb iwbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, iwbVar, arrayList);
        this.N1 = a54Var;
        this.M1 = stickerSet;
    }

    @Override // y04
    public final void A0(boolean z) {
        a54 a54Var = this.N1;
        ArrayList arrayList = a54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        a54Var.U();
    }

    @Override // y04, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
