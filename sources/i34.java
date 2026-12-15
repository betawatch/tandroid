// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i34 extends l14 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ o54 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i34(o54 o54Var, e eVar, Context context, yxb yxbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, yxbVar, arrayList);
        this.N1 = o54Var;
        this.M1 = stickerSet;
    }

    @Override // l14
    public final void A0(boolean z) {
        o54 o54Var = this.N1;
        ArrayList arrayList = o54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        o54Var.U();
    }

    @Override // l14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
