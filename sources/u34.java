// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u34 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new u34());
    }

    public static cec i(TLRPC.StickerSetCovered stickerSetCovered, l34 l34Var, boolean z) {
        cec L = cec.L(u34.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = l34Var;
        L.e = z;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ur4 ur4Var = (ur4) view;
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ur4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((l34) cecVar.I).e;
            ur4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ur4Var.c.d(document, null, null, null, false, false);
        }
        ur4Var.a(cecVar.e, false);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C && cecVar.e == cecVar2.e;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ur4 ur4Var = new ur4(context, stbVar);
        ur4Var.setLayoutParams(new bd9(pl.M(64.0f), -1));
        return ur4Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C;
    }
}
