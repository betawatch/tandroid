// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fnb extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new fnb());
    }

    @Override // gtc
    public final void a(uo9 uo9Var, View view, htc htcVar) {
        gnb gnbVar = (gnb) view;
        boolean z = false;
        gnbVar.b(htcVar != null && htcVar.e, true);
        if ((uo9Var instanceof yuc) && ((yuc) uo9Var).n3) {
            z = true;
        }
        gnbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // gtc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i = sucVar.f;
        gnb gnbVar = (gnb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) htcVar.H;
        boolean z2 = false;
        gnbVar.d(tL_messages_stickerSet, z, false);
        gnbVar.b(htcVar.e, false);
        gnbVar.c(yucVar.n3);
        gnbVar.setOnOptionsClick(htcVar.E);
        gnbVar.H.setOnClickListener(htcVar.F);
        gnbVar.I.setOnClickListener(htcVar.F);
        gnbVar.J.setOnClickListener(htcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = x57.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = hwc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (fi7.y3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            gnbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        gnbVar.e(i2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        gnb gnbVar = new gnb(context, 1);
        if (uo9Var instanceof yuc) {
            gnbVar.setOnReorderButtonTouchListener(new h8((yuc) uo9Var, gnbVar, (byte) 7));
        }
        return gnbVar;
    }
}
