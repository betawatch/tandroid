// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pdb extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new pdb());
    }

    @Override // jic
    public final void a(gg9 gg9Var, View view, kic kicVar) {
        qdb qdbVar = (qdb) view;
        boolean z = false;
        qdbVar.b(kicVar != null && kicVar.e, true);
        if ((gg9Var instanceof akc) && ((akc) gg9Var).l3) {
            z = true;
        }
        qdbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        int i = vjcVar.f;
        qdb qdbVar = (qdb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) kicVar.H;
        boolean z2 = false;
        qdbVar.d(tL_messages_stickerSet, z, false);
        qdbVar.b(kicVar.e, false);
        qdbVar.c(akcVar.l3);
        qdbVar.setOnOptionsClick(kicVar.E);
        qdbVar.E.setOnClickListener(kicVar.F);
        qdbVar.F.setOnClickListener(kicVar.F);
        qdbVar.G.setOnClickListener(kicVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = sy6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = ilc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (db7.o3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            qdbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        qdbVar.e(i2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        qdb qdbVar = new qdb(context, 1);
        if (gg9Var instanceof akc) {
            qdbVar.setOnReorderButtonTouchListener(new h8((akc) gg9Var, qdbVar, (byte) 7));
        }
        return qdbVar;
    }
}
