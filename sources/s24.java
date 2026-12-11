// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s24 extends w04 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ y44 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(y44 y44Var, e eVar, Context context, ewb ewbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, ewbVar, arrayList);
        this.N1 = y44Var;
        this.M1 = stickerSet;
    }

    @Override // w04
    public final void A0(boolean z) {
        y44 y44Var = this.N1;
        ArrayList arrayList = y44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        y44Var.U();
    }

    @Override // w04, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
