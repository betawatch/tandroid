// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lcb implements o7, xk7 {
    public final /* synthetic */ adb a;

    public /* synthetic */ lcb(adb adbVar) {
        this.a = adbVar;
    }

    @Override // xk7
    public final void a(String str) {
        adb adbVar = this.a;
        new qu5(adbVar.getContext(), adbVar.e2, null, adbVar.H0).show();
    }

    @Override // o7
    public final void j(int i) {
        String str;
        adb adbVar = this.a;
        e eVar = adbVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + li7.s1(adbVar.a).P2 + "/addstickers/" + adbVar.I1.set.short_name;
            } else {
                str = "https://" + li7.s1(adbVar.a).P2 + "/addemoji/" + adbVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = adbVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = adbVar.getContext();
                }
                ncb ncbVar = new ncb(adbVar, context, str2, str2, adbVar.H0);
                if (eVar == null) {
                    ncbVar.show();
                    return;
                }
                eVar.showDialog(ncbVar);
                if (eVar instanceof hw1) {
                    boolean Y7 = ((hw1) eVar).Y7();
                    ncbVar.g0 = Y7;
                    ncbVar.h = Y7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    am.g(str2);
                    new m41((FrameLayout) adbVar.b, adbVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (adbVar.H1) {
                    adbVar.A0();
                    return;
                } else {
                    adbVar.C0();
                    return;
                }
            }
            if (i == 4) {
                fdb.c(adbVar.I1.set, adbVar.H0, adbVar.getContext(), new p7b(adbVar, b));
            } else if (i == 5) {
                fdb.b(adbVar.I1.set, adbVar.H0, adbVar.getContext(), new mcb(adbVar, b2));
            }
        }
    }
}
