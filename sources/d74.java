// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d74 extends h54 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ i94 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d74(i94 i94Var, e eVar, Context context, bqd bqdVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, bqdVar, arrayList);
        this.Q1 = i94Var;
        this.P1 = stickerSet;
    }

    @Override // h54
    public final void B0(boolean z) {
        i94 i94Var = this.Q1;
        ArrayList arrayList = i94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        i94Var.T();
    }

    @Override // h54, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
