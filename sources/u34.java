// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u34 extends f24 {
    public final /* synthetic */ TLRPC.StickerSet P1;
    public final /* synthetic */ u54 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u34(u54 u54Var, e eVar, Context context, ule uleVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, uleVar, arrayList);
        this.Q1 = u54Var;
        this.P1 = stickerSet;
    }

    @Override // f24
    public final void B0(boolean z) {
        u54 u54Var = this.Q1;
        ArrayList arrayList = u54Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(stickerSet.id));
        } else if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
            arrayList.add(Long.valueOf(stickerSet.id));
        }
        u54Var.T();
    }

    @Override // f24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
