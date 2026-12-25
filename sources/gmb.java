// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gmb extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new gmb());
    }

    @Override // xrc
    public final void a(un9 un9Var, View view, yrc yrcVar) {
        hmb hmbVar = (hmb) view;
        boolean z = false;
        hmbVar.b(yrcVar != null && yrcVar.e, true);
        if ((un9Var instanceof ptc) && ((ptc) un9Var).n3) {
            z = true;
        }
        hmbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // xrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i = jtcVar.f;
        hmb hmbVar = (hmb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) yrcVar.H;
        boolean z2 = false;
        hmbVar.d(tL_messages_stickerSet, z, false);
        hmbVar.b(yrcVar.e, false);
        hmbVar.c(ptcVar.n3);
        hmbVar.setOnOptionsClick(yrcVar.E);
        hmbVar.H.setOnClickListener(yrcVar.F);
        hmbVar.I.setOnClickListener(yrcVar.F);
        hmbVar.J.setOnClickListener(yrcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = i57.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = yuc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (qh7.y3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            hmbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        hmbVar.e(i2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        hmb hmbVar = new hmb(context, 1);
        if (un9Var instanceof ptc) {
            hmbVar.setOnReorderButtonTouchListener(new h8((ptc) un9Var, hmbVar, (byte) 7));
        }
        return hmbVar;
    }
}
