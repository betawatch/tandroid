// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i74 extends m54 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ n94 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i74(n94 n94Var, e eVar, Context context, z6c z6cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, z6cVar, arrayList);
        this.Q1 = n94Var;
        this.P1 = stickerSet;
    }

    @Override // m54
    public final void B0(boolean z) {
        n94 n94Var = this.Q1;
        ArrayList arrayList = n94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        n94Var.T();
    }

    @Override // m54, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
