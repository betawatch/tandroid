// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q24 extends t04 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ w44 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q24(w44 w44Var, e eVar, Context context, nvb nvbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, nvbVar, arrayList);
        this.N1 = w44Var;
        this.M1 = stickerSet;
    }

    @Override // t04
    public final void A0(boolean z) {
        w44 w44Var = this.N1;
        ArrayList arrayList = w44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        w44Var.U();
    }

    @Override // t04, qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
