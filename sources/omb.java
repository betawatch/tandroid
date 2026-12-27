// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class omb implements o7, ks7 {
    public final /* synthetic */ cnb a;

    public /* synthetic */ omb(cnb cnbVar) {
        this.a = cnbVar;
    }

    @Override // ks7
    public final void a(String str) {
        cnb cnbVar = this.a;
        new g16(cnbVar.getContext(), cnbVar.h2, null, cnbVar.K0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        cnb cnbVar = this.a;
        e eVar = cnbVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cnbVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + wp7.w1(cnbVar.a).S2 + "/addstickers/" + cnbVar.L1.set.short_name;
            } else {
                str = "https://" + wp7.w1(cnbVar.a).S2 + "/addemoji/" + cnbVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = cnbVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = cnbVar.getContext();
                }
                qmb qmbVar = new qmb(cnbVar, context, str2, str2, cnbVar.K0);
                if (eVar == null) {
                    qmbVar.show();
                    return;
                }
                eVar.showDialog(qmbVar);
                if (eVar instanceof qx1) {
                    boolean g8 = ((qx1) eVar).g8();
                    qmbVar.j0 = g8;
                    qmbVar.h = g8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    an.g(str2);
                    new w51((FrameLayout) cnbVar.b, cnbVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (cnbVar.K1) {
                    cnbVar.B0();
                    return;
                } else {
                    cnbVar.D0();
                    return;
                }
            }
            if (i == 4) {
                hnb.c(cnbVar.L1.set, cnbVar.K0, cnbVar.getContext(), new thb(cnbVar, b));
            } else if (i == 5) {
                hnb.b(cnbVar.L1.set, cnbVar.K0, cnbVar.getContext(), new pmb(cnbVar, b2));
            }
        }
    }
}
