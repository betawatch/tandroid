// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u34 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new u34());
    }

    public static rfc i(TLRPC.StickerSetCovered stickerSetCovered, l34 l34Var, boolean z) {
        rfc L = rfc.L(u34.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = l34Var;
        L.e = z;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        cs4 cs4Var = (cs4) view;
        Object obj = rfcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            cs4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((l34) rfcVar.I).e;
            cs4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            cs4Var.c.d(document, null, null, null, false, false);
        }
        cs4Var.a(rfcVar.e, false);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.C == rfcVar2.C && rfcVar.e == rfcVar2.e;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        cs4 cs4Var = new cs4(context, hvbVar);
        cs4Var.setLayoutParams(new ge9(pl.M(64.0f), -1));
        return cs4Var;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.C == rfcVar2.C;
    }
}
