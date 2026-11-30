// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r04 extends uy3 {
    public final /* synthetic */ TLRPC.StickerSet Q1;
    public final /* synthetic */ x24 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(x24 x24Var, e eVar, Context context, kqb kqbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, kqbVar, arrayList);
        this.R1 = x24Var;
        this.Q1 = stickerSet;
    }

    @Override // uy3
    public final void G0(boolean z) {
        x24 x24Var = this.R1;
        ArrayList arrayList = x24Var.q1;
        TLRPC.StickerSet stickerSet = this.Q1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        x24Var.T();
    }

    @Override // uy3, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        this.R1.w2 = false;
        super.dismiss();
    }
}
