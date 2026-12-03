// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m24 extends p04 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ s44 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m24(s44 s44Var, e eVar, Context context, stb stbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, stbVar, arrayList);
        this.N1 = s44Var;
        this.M1 = stickerSet;
    }

    @Override // p04
    public final void A0(boolean z) {
        s44 s44Var = this.N1;
        ArrayList arrayList = s44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        s44Var.U();
    }

    @Override // p04, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
