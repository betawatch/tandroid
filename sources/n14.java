// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n14 extends qz3 {
    public final /* synthetic */ TLRPC.StickerSet Q1;
    public final /* synthetic */ t34 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n14(t34 t34Var, e eVar, Context context, wqb wqbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, wqbVar, arrayList);
        this.R1 = t34Var;
        this.Q1 = stickerSet;
    }

    @Override // qz3
    public final void G0(boolean z) {
        t34 t34Var = this.R1;
        ArrayList arrayList = t34Var.q1;
        TLRPC.StickerSet stickerSet = this.Q1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        t34Var.T();
    }

    @Override // qz3, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        this.R1.w2 = false;
        super.dismiss();
    }
}
