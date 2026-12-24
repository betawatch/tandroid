// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r84 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new r84());
    }

    public static htc i(TLRPC.StickerSetCovered stickerSetCovered, i84 i84Var, boolean z) {
        htc M = htc.M(r84.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = i84Var;
        M.e = z;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        yx4 yx4Var = (yx4) view;
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            yx4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((i84) htcVar.I).e;
            yx4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            yx4Var.c.d(document, null, null, null, false, false);
        }
        yx4Var.a(htcVar.e, false);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.C == htcVar2.C && htcVar.e == htcVar2.e;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        yx4 yx4Var = new yx4(context, h8cVar);
        yx4Var.setLayoutParams(new hp9(cn.M(64.0f), -1));
        return yx4Var;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.C == htcVar2.C;
    }
}
