// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fcb implements m7, vl7 {
    public final /* synthetic */ tcb a;

    public /* synthetic */ fcb(tcb tcbVar) {
        this.a = tcbVar;
    }

    @Override // vl7
    public final void a(String str) {
        tcb tcbVar = this.a;
        new sv5(tcbVar.getContext(), tcbVar.h2, null, tcbVar.K0).show();
    }

    @Override // m7
    public final void h(int i) {
        String str;
        tcb tcbVar = this.a;
        e eVar = tcbVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tcbVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + gj7.w1(tcbVar.a).S2 + "/addstickers/" + tcbVar.L1.set.short_name;
            } else {
                str = "https://" + gj7.w1(tcbVar.a).S2 + "/addemoji/" + tcbVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = tcbVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = tcbVar.getContext();
                }
                hcb hcbVar = new hcb(tcbVar, context, str2, str2, tcbVar.K0);
                if (eVar == null) {
                    hcbVar.show();
                    return;
                }
                eVar.showDialog(hcbVar);
                if (eVar instanceof yv1) {
                    boolean g8 = ((yv1) eVar).g8();
                    hcbVar.j0 = g8;
                    hcbVar.h = g8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    nm.g(str2);
                    new u41((FrameLayout) tcbVar.b, tcbVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (tcbVar.K1) {
                    tcbVar.B0();
                    return;
                } else {
                    tcbVar.D0();
                    return;
                }
            }
            if (i == 4) {
                xcb.c(tcbVar.L1.set, tcbVar.K0, tcbVar.getContext(), new o7b(tcbVar, b));
            } else if (i == 5) {
                xcb.b(tcbVar.L1.set, tcbVar.K0, tcbVar.getContext(), new gcb(tcbVar, b2));
            }
        }
    }
}
