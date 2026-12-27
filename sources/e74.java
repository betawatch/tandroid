// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e74 extends i54 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ j94 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e74(j94 j94Var, e eVar, Context context, krd krdVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, krdVar, arrayList);
        this.Q1 = j94Var;
        this.P1 = stickerSet;
    }

    @Override // i54
    public final void B0(boolean z) {
        j94 j94Var = this.Q1;
        ArrayList arrayList = j94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        j94Var.T();
    }

    @Override // i54, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
