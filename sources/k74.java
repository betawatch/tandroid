// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k74 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new k74());
    }

    public static zqc i(TLRPC.StickerSetCovered stickerSetCovered, b74 b74Var, boolean z) {
        zqc M = zqc.M(k74.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = b74Var;
        M.e = z;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        uw4 uw4Var = (uw4) view;
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            uw4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((b74) zqcVar.I).e;
            uw4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            uw4Var.c.d(document, null, null, null, false, false);
        }
        uw4Var.a(zqcVar.e, false);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.C == zqcVar2.C && zqcVar.e == zqcVar2.e;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        uw4 uw4Var = new uw4(context, f6cVar);
        uw4Var.setLayoutParams(new on9(cm.M(64.0f), -1));
        return uw4Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.C == zqcVar2.C;
    }
}
