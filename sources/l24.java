// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l24 extends o04 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ r44 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l24(r44 r44Var, e eVar, Context context, stb stbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, stbVar, arrayList);
        this.N1 = r44Var;
        this.M1 = stickerSet;
    }

    @Override // o04
    public final void A0(boolean z) {
        r44 r44Var = this.N1;
        ArrayList arrayList = r44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        r44Var.U();
    }

    @Override // o04, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}
