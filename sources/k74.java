// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k74 extends o54 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ p94 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k74(p94 p94Var, e eVar, Context context, h8c h8cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, h8cVar, arrayList);
        this.Q1 = p94Var;
        this.P1 = stickerSet;
    }

    @Override // o54
    public final void B0(boolean z) {
        p94 p94Var = this.Q1;
        ArrayList arrayList = p94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        p94Var.T();
    }

    @Override // o54, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
