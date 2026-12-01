// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r14 extends uz3 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ x34 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r14(x34 x34Var, e eVar, Context context, ysb ysbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, ysbVar, arrayList);
        this.N1 = x34Var;
        this.M1 = stickerSet;
    }

    @Override // uz3
    public final void A0(boolean z) {
        x34 x34Var = this.N1;
        ArrayList arrayList = x34Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        x34Var.U();
    }

    @Override // uz3, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
