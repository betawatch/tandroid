// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d64 extends h44 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ i84 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d64(i84 i84Var, e eVar, Context context, f6c f6cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, f6cVar, arrayList);
        this.Q1 = i84Var;
        this.P1 = stickerSet;
    }

    @Override // h44
    public final void A0(boolean z) {
        i84 i84Var = this.Q1;
        ArrayList arrayList = i84Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        i84Var.T();
    }

    @Override // h44, jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
