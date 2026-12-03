// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i9b extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new i9b());
    }

    @Override // aec
    public final void a(lc9 lc9Var, View view, bec becVar) {
        j9b j9bVar = (j9b) view;
        boolean z = false;
        j9bVar.b(becVar != null && becVar.e, true);
        if ((lc9Var instanceof pfc) && ((pfc) lc9Var).k3) {
            z = true;
        }
        j9bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // aec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i = kfcVar.f;
        j9b j9bVar = (j9b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) becVar.H;
        boolean z2 = false;
        j9bVar.d(tL_messages_stickerSet, z, false);
        j9bVar.b(becVar.e, false);
        j9bVar.c(pfcVar.k3);
        j9bVar.setOnOptionsClick(becVar.E);
        j9bVar.E.setOnClickListener(becVar.F);
        j9bVar.F.setOnClickListener(becVar.F);
        j9bVar.G.setOnClickListener(becVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = gw6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = xgc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (s87.m3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            j9bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        j9bVar.e(i2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        j9b j9bVar = new j9b(context, 1);
        if (lc9Var instanceof pfc) {
            j9bVar.setOnReorderButtonTouchListener(new f8((pfc) lc9Var, j9bVar, (byte) 7));
        }
        return j9bVar;
    }
}
