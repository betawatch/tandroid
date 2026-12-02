// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q8b extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new q8b());
    }

    @Override // gdc
    public final void a(ub9 ub9Var, View view, hdc hdcVar) {
        r8b r8bVar = (r8b) view;
        boolean z = false;
        r8bVar.b(hdcVar != null && hdcVar.e, true);
        if ((ub9Var instanceof vec) && ((vec) ub9Var).k3) {
            z = true;
        }
        r8bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // gdc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        int i = qecVar.f;
        r8b r8bVar = (r8b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) hdcVar.H;
        boolean z2 = false;
        r8bVar.d(tL_messages_stickerSet, z, false);
        r8bVar.b(hdcVar.e, false);
        r8bVar.c(vecVar.k3);
        r8bVar.setOnOptionsClick(hdcVar.E);
        r8bVar.E.setOnClickListener(hdcVar.F);
        r8bVar.F.setOnClickListener(hdcVar.F);
        r8bVar.G.setOnClickListener(hdcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = nv6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = dgc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (z77.m3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            r8bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        r8bVar.e(i2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        r8b r8bVar = new r8b(context, 1);
        if (ub9Var instanceof vec) {
            r8bVar.setOnReorderButtonTouchListener(new f8((vec) ub9Var, r8bVar, (byte) 7));
        }
        return r8bVar;
    }
}
