// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j9b extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new j9b());
    }

    @Override // bec
    public final void a(mc9 mc9Var, View view, cec cecVar) {
        k9b k9bVar = (k9b) view;
        boolean z = false;
        k9bVar.b(cecVar != null && cecVar.e, true);
        if ((mc9Var instanceof qfc) && ((qfc) mc9Var).k3) {
            z = true;
        }
        k9bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // bec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        int i = lfcVar.f;
        k9b k9bVar = (k9b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) cecVar.H;
        boolean z2 = false;
        k9bVar.d(tL_messages_stickerSet, z, false);
        k9bVar.b(cecVar.e, false);
        k9bVar.c(qfcVar.k3);
        k9bVar.setOnOptionsClick(cecVar.E);
        k9bVar.E.setOnClickListener(cecVar.F);
        k9bVar.F.setOnClickListener(cecVar.F);
        k9bVar.G.setOnClickListener(cecVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = iw6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = ygc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (u87.n3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            k9bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        k9bVar.e(i2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        k9b k9bVar = new k9b(context, 1);
        if (mc9Var instanceof qfc) {
            k9bVar.setOnReorderButtonTouchListener(new f8((qfc) mc9Var, k9bVar, (byte) 7));
        }
        return k9bVar;
    }
}
