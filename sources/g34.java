// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g34 extends j14 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ m54 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g34(m54 m54Var, e eVar, Context context, rxb rxbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, rxbVar, arrayList);
        this.N1 = m54Var;
        this.M1 = stickerSet;
    }

    @Override // j14
    public final void A0(boolean z) {
        m54 m54Var = this.N1;
        ArrayList arrayList = m54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        m54Var.U();
    }

    @Override // j14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
