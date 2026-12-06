// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ubb implements o7, ek7 {
    public final /* synthetic */ icb a;

    public /* synthetic */ ubb(icb icbVar) {
        this.a = icbVar;
    }

    @Override // ek7
    public final void a(String str) {
        icb icbVar = this.a;
        new nt5(icbVar.getContext(), icbVar.e2, null, icbVar.H0).show();
    }

    @Override // o7
    public final void g(int i) {
        String str;
        icb icbVar = this.a;
        e eVar = icbVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = icbVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + qh7.s1(icbVar.a).P2 + "/addstickers/" + icbVar.I1.set.short_name;
            } else {
                str = "https://" + qh7.s1(icbVar.a).P2 + "/addemoji/" + icbVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = icbVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = icbVar.getContext();
                }
                wbb wbbVar = new wbb(icbVar, context, str2, str2, icbVar.H0);
                if (eVar == null) {
                    wbbVar.show();
                    return;
                }
                eVar.showDialog(wbbVar);
                if (eVar instanceof gw1) {
                    boolean X7 = ((gw1) eVar).X7();
                    wbbVar.g0 = X7;
                    wbbVar.h = X7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    ul.g(str2);
                    new h41((FrameLayout) icbVar.b, icbVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (icbVar.H1) {
                    icbVar.A0();
                    return;
                } else {
                    icbVar.C0();
                    return;
                }
            }
            if (i == 4) {
                ncb.c(icbVar.I1.set, icbVar.H0, icbVar.getContext(), new x6b(icbVar, b));
            } else if (i == 5) {
                ncb.b(icbVar.I1.set, icbVar.H0, icbVar.getContext(), new vbb(icbVar, b2));
            }
        }
    }
}
