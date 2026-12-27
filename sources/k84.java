// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k84 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new k84());
    }

    public static zae i(TLRPC.StickerSetCovered stickerSetCovered, b84 b84Var, boolean z) {
        zae M = zae.M(k84.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = b84Var;
        M.e = z;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        rx4 rx4Var = (rx4) view;
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            rx4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((b84) zaeVar.I).e;
            rx4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            rx4Var.c.d(document, null, null, null, false, false);
        }
        rx4Var.a(zaeVar.e, false);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.C == zaeVar2.C && zaeVar.e == zaeVar2.e;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        rx4 rx4Var = new rx4(context, bqdVar);
        rx4Var.setLayoutParams(new co9(an.M(64.0f), -1));
        return rx4Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.C == zaeVar2.C;
    }
}
