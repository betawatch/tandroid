// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class acb extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new acb());
    }

    @Override // rgc
    public final void a(hf9 hf9Var, View view, sgc sgcVar) {
        bcb bcbVar = (bcb) view;
        boolean z = false;
        bcbVar.b(sgcVar != null && sgcVar.e, true);
        if ((hf9Var instanceof gic) && ((gic) hf9Var).l3) {
            z = true;
        }
        bcbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // rgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i = bicVar.f;
        bcb bcbVar = (bcb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) sgcVar.H;
        boolean z2 = false;
        bcbVar.d(tL_messages_stickerSet, z, false);
        bcbVar.b(sgcVar.e, false);
        bcbVar.c(gicVar.l3);
        bcbVar.setOnOptionsClick(sgcVar.E);
        bcbVar.E.setOnClickListener(sgcVar.F);
        bcbVar.F.setOnClickListener(sgcVar.F);
        bcbVar.G.setOnClickListener(sgcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = dy6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = njc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (pa7.n3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            bcbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        bcbVar.e(i2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        bcb bcbVar = new bcb(context, 1);
        if (hf9Var instanceof gic) {
            bcbVar.setOnReorderButtonTouchListener(new h8((gic) hf9Var, bcbVar, (byte) 7));
        }
        return bcbVar;
    }
}
