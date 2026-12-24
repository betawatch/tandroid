// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kfb extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new kfb());
    }

    @Override // xkc
    public final void a(bi9 bi9Var, View view, ykc ykcVar) {
        lfb lfbVar = (lfb) view;
        boolean z = false;
        lfbVar.b(ykcVar != null && ykcVar.e, true);
        if ((bi9Var instanceof pmc) && ((pmc) bi9Var).k3) {
            z = true;
        }
        lfbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i = jmcVar.f;
        lfb lfbVar = (lfb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) ykcVar.H;
        boolean z2 = false;
        lfbVar.d(tL_messages_stickerSet, z, false);
        lfbVar.b(ykcVar.e, false);
        lfbVar.c(pmcVar.k3);
        lfbVar.setOnOptionsClick(ykcVar.E);
        lfbVar.E.setOnClickListener(ykcVar.F);
        lfbVar.F.setOnClickListener(ykcVar.F);
        lfbVar.G.setOnClickListener(ykcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = uz6.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = znc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (fc7.w3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            lfbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        lfbVar.e(i2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        lfb lfbVar = new lfb(context, 1);
        if (bi9Var instanceof pmc) {
            lfbVar.setOnReorderButtonTouchListener(new h8((pmc) bi9Var, lfbVar, (byte) 7));
        }
        return lfbVar;
    }
}
