// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ceb implements o7, yl7 {
    public final /* synthetic */ qeb a;

    public /* synthetic */ ceb(qeb qebVar) {
        this.a = qebVar;
    }

    @Override // yl7
    public final void a(String str) {
        qeb qebVar = this.a;
        new ov5(qebVar.getContext(), qebVar.e2, null, qebVar.H0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        qeb qebVar = this.a;
        e eVar = qebVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qebVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + mj7.s1(qebVar.a).P2 + "/addstickers/" + qebVar.I1.set.short_name;
            } else {
                str = "https://" + mj7.s1(qebVar.a).P2 + "/addemoji/" + qebVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = qebVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = qebVar.getContext();
                }
                eeb eebVar = new eeb(qebVar, context, str2, str2, qebVar.H0);
                if (eVar == null) {
                    eebVar.show();
                    return;
                }
                eVar.showDialog(eebVar);
                if (eVar instanceof gw1) {
                    boolean U7 = ((gw1) eVar).U7();
                    eebVar.g0 = U7;
                    eebVar.h = U7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) qebVar.b, qebVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (qebVar.H1) {
                    qebVar.A0();
                    return;
                } else {
                    qebVar.C0();
                    return;
                }
            }
            if (i == 4) {
                web.c(qebVar.I1.set, qebVar.H0, qebVar.getContext(), new g9b(qebVar, b));
            } else if (i == 5) {
                web.b(qebVar.I1.set, qebVar.H0, qebVar.getContext(), new deb(qebVar, b2));
            }
        }
    }
}
