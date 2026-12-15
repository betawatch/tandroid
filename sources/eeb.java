// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eeb implements o7, am7 {
    public final /* synthetic */ seb a;

    public /* synthetic */ eeb(seb sebVar) {
        this.a = sebVar;
    }

    @Override // am7
    public final void a(String str) {
        seb sebVar = this.a;
        new qv5(sebVar.getContext(), sebVar.e2, null, sebVar.H0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        seb sebVar = this.a;
        e eVar = sebVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = sebVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + oj7.s1(sebVar.a).P2 + "/addstickers/" + sebVar.I1.set.short_name;
            } else {
                str = "https://" + oj7.s1(sebVar.a).P2 + "/addemoji/" + sebVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = sebVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = sebVar.getContext();
                }
                geb gebVar = new geb(sebVar, context, str2, str2, sebVar.H0);
                if (eVar == null) {
                    gebVar.show();
                    return;
                }
                eVar.showDialog(gebVar);
                if (eVar instanceof gw1) {
                    boolean U7 = ((gw1) eVar).U7();
                    gebVar.g0 = U7;
                    gebVar.h = U7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) sebVar.b, sebVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (sebVar.H1) {
                    sebVar.A0();
                    return;
                } else {
                    sebVar.C0();
                    return;
                }
            }
            if (i == 4) {
                yeb.c(sebVar.I1.set, sebVar.H0, sebVar.getContext(), new i9b(sebVar, b));
            } else if (i == 5) {
                yeb.b(sebVar.I1.set, sebVar.H0, sebVar.getContext(), new feb(sebVar, b2));
            }
        }
    }
}
