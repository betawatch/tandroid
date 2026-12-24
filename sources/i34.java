// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class i34 extends l14 {
    public final /* synthetic */ TLRPC.StickerSet M1;
    public final /* synthetic */ n54 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i34(n54 n54Var, e eVar, Context context, k0c k0cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, k0cVar, arrayList);
        this.N1 = n54Var;
        this.M1 = stickerSet;
    }

    @Override // l14
    public final void B0(boolean z) {
        n54 n54Var = this.N1;
        ArrayList arrayList = n54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        n54Var.T();
    }

    @Override // l14, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        this.N1.v2 = false;
        super.dismiss();
    }
}
