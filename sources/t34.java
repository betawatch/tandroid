// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t34 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new t34());
    }

    public static cec i(TLRPC.StickerSetCovered stickerSetCovered, k34 k34Var, boolean z) {
        cec L = cec.L(t34.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = k34Var;
        L.e = z;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        tr4 tr4Var = (tr4) view;
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            tr4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((k34) cecVar.I).e;
            tr4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            tr4Var.c.d(document, null, null, null, false, false);
        }
        tr4Var.a(cecVar.e, false);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C && cecVar.e == cecVar2.e;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        tr4 tr4Var = new tr4(context, stbVar);
        tr4Var.setLayoutParams(new bd9(ol.M(64.0f), -1));
        return tr4Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C;
    }
}
