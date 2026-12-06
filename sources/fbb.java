// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fbb extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new fbb());
    }

    @Override // xfc
    public final void a(ce9 ce9Var, View view, yfc yfcVar) {
        gbb gbbVar = (gbb) view;
        boolean z = false;
        gbbVar.b(yfcVar != null && yfcVar.e, true);
        if ((ce9Var instanceof mhc) && ((mhc) ce9Var).l3) {
            z = true;
        }
        gbbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // xfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i = hhcVar.f;
        gbb gbbVar = (gbb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) yfcVar.H;
        boolean z2 = false;
        gbbVar.d(tL_messages_stickerSet, z, false);
        gbbVar.b(yfcVar.e, false);
        gbbVar.c(mhcVar.l3);
        gbbVar.setOnOptionsClick(yfcVar.E);
        gbbVar.E.setOnClickListener(yfcVar.F);
        gbbVar.F.setOnClickListener(yfcVar.F);
        gbbVar.G.setOnClickListener(yfcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = yw6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = uic.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (k97.n3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            gbbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        gbbVar.e(i2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        gbb gbbVar = new gbb(context, 1);
        if (ce9Var instanceof mhc) {
            gbbVar.setOnReorderButtonTouchListener(new h8((mhc) ce9Var, gbbVar, (byte) 7));
        }
        return gbbVar;
    }
}
