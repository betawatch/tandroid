// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ndb extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ndb());
    }

    @Override // hic
    public final void a(eg9 eg9Var, View view, iic iicVar) {
        odb odbVar = (odb) view;
        boolean z = false;
        odbVar.b(iicVar != null && iicVar.e, true);
        if ((eg9Var instanceof yjc) && ((yjc) eg9Var).l3) {
            z = true;
        }
        odbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // hic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        int i = tjcVar.f;
        odb odbVar = (odb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) iicVar.H;
        boolean z2 = false;
        odbVar.d(tL_messages_stickerSet, z, false);
        odbVar.b(iicVar.e, false);
        odbVar.c(yjcVar.l3);
        odbVar.setOnOptionsClick(iicVar.E);
        odbVar.E.setOnClickListener(iicVar.F);
        odbVar.F.setOnClickListener(iicVar.F);
        odbVar.G.setOnClickListener(iicVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = qy6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = glc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (bb7.o3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            odbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        odbVar.e(i2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        odb odbVar = new odb(context, 1);
        if (eg9Var instanceof yjc) {
            odbVar.setOnReorderButtonTouchListener(new h8((yjc) eg9Var, odbVar, (byte) 7));
        }
        return odbVar;
    }
}
