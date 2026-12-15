// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q44 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new q44());
    }

    public static gic i(TLRPC.StickerSetCovered stickerSetCovered, h44 h44Var, boolean z) {
        gic M = gic.M(q44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = h44Var;
        M.e = z;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        xs4 xs4Var = (xs4) view;
        Object obj = gicVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            xs4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((h44) gicVar.I).e;
            xs4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            xs4Var.c.d(document, null, null, null, false, false);
        }
        xs4Var.a(gicVar.e, false);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.C == gicVar2.C && gicVar.e == gicVar2.e;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        xs4 xs4Var = new xs4(context, yxbVar);
        xs4Var.setLayoutParams(new qg9(bm.M(64.0f), -1));
        return xs4Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.C == gicVar2.C;
    }
}
