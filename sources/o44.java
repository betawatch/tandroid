// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o44 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new o44());
    }

    public static zhc i(TLRPC.StickerSetCovered stickerSetCovered, f44 f44Var, boolean z) {
        zhc M = zhc.M(o44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = f44Var;
        M.e = z;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        vs4 vs4Var = (vs4) view;
        Object obj = zhcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            vs4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((f44) zhcVar.I).e;
            vs4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            vs4Var.c.d(document, null, null, null, false, false);
        }
        vs4Var.a(zhcVar.e, false);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.C == zhcVar2.C && zhcVar.e == zhcVar2.e;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        vs4 vs4Var = new vs4(context, rxbVar);
        vs4Var.setLayoutParams(new ng9(bm.M(64.0f), -1));
        return vs4Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.C == zhcVar2.C;
    }
}
