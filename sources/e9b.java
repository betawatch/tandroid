// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e9b implements m7, ti7 {
    public final /* synthetic */ t9b a;

    public /* synthetic */ e9b(t9b t9bVar) {
        this.a = t9bVar;
    }

    @Override // ti7
    public final void a(String str) {
        t9b t9bVar = this.a;
        new es5(t9bVar.getContext(), t9bVar.e2, null, t9bVar.H0).show();
    }

    @Override // m7
    public final void m(int i) {
        String str;
        t9b t9bVar = this.a;
        e eVar = t9bVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + fg7.s1(t9bVar.a).N2 + "/addstickers/" + t9bVar.I1.set.short_name;
            } else {
                str = "https://" + fg7.s1(t9bVar.a).N2 + "/addemoji/" + t9bVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = t9bVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = t9bVar.getContext();
                }
                h9b h9bVar = new h9b(t9bVar, context, str2, str2, t9bVar.H0);
                if (eVar == null) {
                    h9bVar.show();
                    return;
                }
                eVar.showDialog(h9bVar);
                if (eVar instanceof ov1) {
                    boolean W7 = ((ov1) eVar).W7();
                    h9bVar.g0 = W7;
                    h9bVar.h = W7;
                    return;
                }
                return;
            }
            byte b = 0;
            byte b2 = 2;
            if (i == 2) {
                try {
                    gl.g(str2);
                    new p31((FrameLayout) t9bVar.b, t9bVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (t9bVar.H1) {
                    t9bVar.A0();
                    return;
                } else {
                    t9bVar.C0();
                    return;
                }
            }
            if (i == 4) {
                y9b.c(t9bVar.I1.set, t9bVar.H0, t9bVar.getContext(), new g9b(t9bVar, b));
            } else if (i == 5) {
                y9b.b(t9bVar.I1.set, t9bVar.H0, t9bVar.getContext(), new f9b(t9bVar, b2));
            }
        }
    }
}
