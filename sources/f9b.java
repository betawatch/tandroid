// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f9b implements m7, ti7 {
    public final /* synthetic */ u9b a;

    public /* synthetic */ f9b(u9b u9bVar) {
        this.a = u9bVar;
    }

    @Override // ti7
    public final void a(String str) {
        u9b u9bVar = this.a;
        new ds5(u9bVar.getContext(), u9bVar.e2, null, u9bVar.H0).show();
    }

    @Override // m7
    public final void k(int i) {
        String str;
        u9b u9bVar = this.a;
        e eVar = u9bVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u9bVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + fg7.s1(u9bVar.a).N2 + "/addstickers/" + u9bVar.I1.set.short_name;
            } else {
                str = "https://" + fg7.s1(u9bVar.a).N2 + "/addemoji/" + u9bVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = u9bVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = u9bVar.getContext();
                }
                i9b i9bVar = new i9b(u9bVar, context, str2, str2, u9bVar.H0);
                if (eVar == null) {
                    i9bVar.show();
                    return;
                }
                eVar.showDialog(i9bVar);
                if (eVar instanceof ov1) {
                    boolean X7 = ((ov1) eVar).X7();
                    i9bVar.g0 = X7;
                    i9bVar.h = X7;
                    return;
                }
                return;
            }
            byte b = 0;
            byte b2 = 2;
            if (i == 2) {
                try {
                    gl.g(str2);
                    new p31((FrameLayout) u9bVar.b, u9bVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (u9bVar.H1) {
                    u9bVar.A0();
                    return;
                } else {
                    u9bVar.C0();
                    return;
                }
            }
            if (i == 4) {
                z9b.c(u9bVar.I1.set, u9bVar.H0, u9bVar.getContext(), new h9b(u9bVar, b));
            } else if (i == 5) {
                z9b.b(u9bVar.I1.set, u9bVar.H0, u9bVar.getContext(), new g9b(u9bVar, b2));
            }
        }
    }
}
