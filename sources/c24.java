// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c24 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new c24());
    }

    public static acc i(TLRPC.StickerSetCovered stickerSetCovered, t14 t14Var, boolean z) {
        acc K = acc.K(c24.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        K.d = (int) (j2 ^ (j2 >>> 32));
        K.C = j;
        K.H = stickerSetCovered;
        K.I = t14Var;
        K.e = z;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        dq4 dq4Var = (dq4) view;
        Object obj = accVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            dq4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((t14) accVar.I).e;
            dq4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            dq4Var.c.d(document, null, null, null, false, false);
        }
        dq4Var.a(accVar.e, false);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.C == accVar2.C && accVar.e == accVar2.e;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        dq4 dq4Var = new dq4(context, trbVar);
        dq4Var.setLayoutParams(new gb9(hl.M(64.0f), -1));
        return dq4Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.C == accVar2.C;
    }
}
