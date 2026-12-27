// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nnb implements o7, ys7 {
    public final /* synthetic */ bob a;

    public /* synthetic */ nnb(bob bobVar) {
        this.a = bobVar;
    }

    @Override // ys7
    public final void a(String str) {
        bob bobVar = this.a;
        new i16(bobVar.getContext(), bobVar.h2, null, bobVar.K0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        bob bobVar = this.a;
        e eVar = bobVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + kq7.w1(bobVar.a).S2 + "/addstickers/" + bobVar.L1.set.short_name;
            } else {
                str = "https://" + kq7.w1(bobVar.a).S2 + "/addemoji/" + bobVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = bobVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = bobVar.getContext();
                }
                pnb pnbVar = new pnb(bobVar, context, str2, str2, bobVar.K0);
                if (eVar == null) {
                    pnbVar.show();
                    return;
                }
                eVar.showDialog(pnbVar);
                if (eVar instanceof rx1) {
                    boolean g8 = ((rx1) eVar).g8();
                    pnbVar.j0 = g8;
                    pnbVar.h = g8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    an.g(str2);
                    new x51((FrameLayout) bobVar.b, bobVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (bobVar.K1) {
                    bobVar.B0();
                    return;
                } else {
                    bobVar.D0();
                    return;
                }
            }
            if (i == 4) {
                gob.c(bobVar.L1.set, bobVar.K0, bobVar.getContext(), new sib(bobVar, b));
            } else if (i == 5) {
                gob.b(bobVar.L1.set, bobVar.K0, bobVar.getContext(), new onb(bobVar, b2));
            }
        }
    }
}
