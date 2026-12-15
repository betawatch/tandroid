// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mdb extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new mdb());
    }

    @Override // fic
    public final void a(dg9 dg9Var, View view, gic gicVar) {
        ndb ndbVar = (ndb) view;
        boolean z = false;
        ndbVar.b(gicVar != null && gicVar.e, true);
        if ((dg9Var instanceof wjc) && ((wjc) dg9Var).l3) {
            z = true;
        }
        ndbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // fic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        int i = rjcVar.f;
        ndb ndbVar = (ndb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) gicVar.H;
        boolean z2 = false;
        ndbVar.d(tL_messages_stickerSet, z, false);
        ndbVar.b(gicVar.e, false);
        ndbVar.c(wjcVar.l3);
        ndbVar.setOnOptionsClick(gicVar.E);
        ndbVar.E.setOnClickListener(gicVar.F);
        ndbVar.F.setOnClickListener(gicVar.F);
        ndbVar.G.setOnClickListener(gicVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = py6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = dlc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (ab7.o3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            ndbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        ndbVar.e(i2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ndb ndbVar = new ndb(context, 1);
        if (dg9Var instanceof wjc) {
            ndbVar.setOnReorderButtonTouchListener(new h8((wjc) dg9Var, ndbVar, (byte) 7));
        }
        return ndbVar;
    }
}
