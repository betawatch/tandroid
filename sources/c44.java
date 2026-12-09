// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c44 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new c44());
    }

    public static sgc i(TLRPC.StickerSetCovered stickerSetCovered, t34 t34Var, boolean z) {
        sgc L = sgc.L(c44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = t34Var;
        L.e = z;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ks4 ks4Var = (ks4) view;
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ks4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((t34) sgcVar.I).e;
            ks4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ks4Var.c.d(document, null, null, null, false, false);
        }
        ks4Var.a(sgcVar.e, false);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.C == sgcVar2.C && sgcVar.e == sgcVar2.e;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        ks4 ks4Var = new ks4(context, iwbVar);
        ks4Var.setLayoutParams(new uf9(bm.M(64.0f), -1));
        return ks4Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.C == sgcVar2.C;
    }
}
