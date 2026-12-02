// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q14 extends tz3 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ w34 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q14(w34 w34Var, e eVar, Context context, atb atbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, atbVar, arrayList);
        this.N1 = w34Var;
        this.M1 = stickerSet;
    }

    @Override // tz3
    public final void A0(boolean z) {
        w34 w34Var = this.N1;
        ArrayList arrayList = w34Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        w34Var.U();
    }

    @Override // tz3, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
