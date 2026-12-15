// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class beb implements o7, xl7 {
    public final /* synthetic */ peb a;

    public /* synthetic */ beb(peb pebVar) {
        this.a = pebVar;
    }

    @Override // xl7
    public final void a(String str) {
        peb pebVar = this.a;
        new nv5(pebVar.getContext(), pebVar.e2, null, pebVar.H0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        peb pebVar = this.a;
        e eVar = pebVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + lj7.s1(pebVar.a).P2 + "/addstickers/" + pebVar.I1.set.short_name;
            } else {
                str = "https://" + lj7.s1(pebVar.a).P2 + "/addemoji/" + pebVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = pebVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = pebVar.getContext();
                }
                deb debVar = new deb(pebVar, context, str2, str2, pebVar.H0);
                if (eVar == null) {
                    debVar.show();
                    return;
                }
                eVar.showDialog(debVar);
                if (eVar instanceof gw1) {
                    boolean U7 = ((gw1) eVar).U7();
                    debVar.g0 = U7;
                    debVar.h = U7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) pebVar.b, pebVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (pebVar.H1) {
                    pebVar.A0();
                    return;
                } else {
                    pebVar.C0();
                    return;
                }
            }
            if (i == 4) {
                veb.c(pebVar.I1.set, pebVar.H0, pebVar.getContext(), new f9b(pebVar, b));
            } else if (i == 5) {
                veb.b(pebVar.I1.set, pebVar.H0, pebVar.getContext(), new ceb(pebVar, b2));
            }
        }
    }
}
