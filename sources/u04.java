// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u04 extends xy3 {
    public final /* synthetic */ TLRPC.StickerSet Q1;
    public final /* synthetic */ a34 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(a34 a34Var, e eVar, Context context, trb trbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, trbVar, arrayList);
        this.R1 = a34Var;
        this.Q1 = stickerSet;
    }

    @Override // xy3
    public final void G0(boolean z) {
        a34 a34Var = this.R1;
        ArrayList arrayList = a34Var.q1;
        TLRPC.StickerSet stickerSet = this.Q1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        a34Var.T();
    }

    @Override // xy3, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        this.R1.w2 = false;
        super.dismiss();
    }
}
