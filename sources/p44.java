// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class p44 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new p44());
    }

    public static ykc i(TLRPC.StickerSetCovered stickerSetCovered, g44 g44Var, boolean z) {
        ykc M = ykc.M(p44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = g44Var;
        M.e = z;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ys4 ys4Var = (ys4) view;
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ys4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((g44) ykcVar.I).e;
            ys4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ys4Var.c.d(document, null, null, null, false, false);
        }
        ys4Var.a(ykcVar.e, false);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.C == ykcVar2.C && ykcVar.e == ykcVar2.e;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        ys4 ys4Var = new ys4(context, k0cVar);
        ys4Var.setLayoutParams(new oi9(bm.M(64.0f), -1));
        return ys4Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.C == ykcVar2.C;
    }
}
