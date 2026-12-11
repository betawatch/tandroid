// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a44 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new a44());
    }

    public static ggc i(TLRPC.StickerSetCovered stickerSetCovered, r34 r34Var, boolean z) {
        ggc L = ggc.L(a44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = r34Var;
        L.e = z;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        is4 is4Var = (is4) view;
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            is4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((r34) ggcVar.I).e;
            is4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            is4Var.c.d(document, null, null, null, false, false);
        }
        is4Var.a(ggcVar.e, false);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.C == ggcVar2.C && ggcVar.e == ggcVar2.e;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        is4 is4Var = new is4(context, ewbVar);
        is4Var.setLayoutParams(new lf9(am.M(64.0f), -1));
        return is4Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.C == ggcVar2.C;
    }
}
