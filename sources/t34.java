// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t34 extends e24 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ t54 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(t54 t54Var, e eVar, Context context, wie wieVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, wieVar, arrayList);
        this.Q1 = t54Var;
        this.P1 = stickerSet;
    }

    @Override // e24
    public final void B0(boolean z) {
        t54 t54Var = this.Q1;
        ArrayList arrayList = t54Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        t54Var.T();
    }

    @Override // e24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
