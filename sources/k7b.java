// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k7b extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new k7b());
    }

    @Override // zbc
    public final void a(ra9 ra9Var, View view, acc accVar) {
        l7b l7bVar = (l7b) view;
        boolean z = false;
        l7bVar.b(accVar != null && accVar.e, true);
        if ((ra9Var instanceof odc) && ((odc) ra9Var).k3) {
            z = true;
        }
        l7bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // zbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i = jdcVar.f;
        l7b l7bVar = (l7b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) accVar.H;
        boolean z2 = false;
        l7bVar.d(tL_messages_stickerSet, z, false);
        l7bVar.b(accVar.e, false);
        l7bVar.c(odcVar.k3);
        l7bVar.setOnOptionsClick(accVar.E);
        l7bVar.E.setOnClickListener(accVar.F);
        l7bVar.F.setOnClickListener(accVar.F);
        l7bVar.G.setOnClickListener(accVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = qu6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = wec.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (a77.m3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            l7bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        l7bVar.e(i2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        l7b l7bVar = new l7b(context, 1);
        if (ra9Var instanceof odc) {
            l7bVar.setOnReorderButtonTouchListener(new f8((odc) ra9Var, l7bVar, (byte) 7));
        }
        return l7bVar;
    }
}
