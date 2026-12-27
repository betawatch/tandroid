// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l84 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new l84());
    }

    public static lce i(TLRPC.StickerSetCovered stickerSetCovered, c84 c84Var, boolean z) {
        lce M = lce.M(l84.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = c84Var;
        M.e = z;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        sx4 sx4Var = (sx4) view;
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            sx4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((c84) lceVar.I).e;
            sx4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            sx4Var.c.d(document, null, null, null, false, false);
        }
        sx4Var.a(lceVar.e, false);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.C == lceVar2.C && lceVar.e == lceVar2.e;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        sx4 sx4Var = new sx4(context, krdVar);
        sx4Var.setLayoutParams(new bp9(an.M(64.0f), -1));
        return sx4Var;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.C == lceVar2.C;
    }
}
