// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class r44 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new r44());
    }

    public static kic i(TLRPC.StickerSetCovered stickerSetCovered, i44 i44Var, boolean z) {
        kic M = kic.M(r44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = i44Var;
        M.e = z;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ys4 ys4Var = (ys4) view;
        Object obj = kicVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ys4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((i44) kicVar.I).e;
            ys4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ys4Var.c.d(document, null, null, null, false, false);
        }
        ys4Var.a(kicVar.e, false);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.C == kicVar2.C && kicVar.e == kicVar2.e;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        ys4 ys4Var = new ys4(context, cybVar);
        ys4Var.setLayoutParams(new tg9(bm.M(64.0f), -1));
        return ys4Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.C == kicVar2.C;
    }
}
