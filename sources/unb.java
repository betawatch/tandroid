// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class unb implements o7, ct7 {
    public final /* synthetic */ iob a;

    public /* synthetic */ unb(iob iobVar) {
        this.a = iobVar;
    }

    @Override // ct7
    public final void a(String str) {
        iob iobVar = this.a;
        new q16(iobVar.getContext(), iobVar.h2, null, iobVar.K0).show();
    }

    @Override // o7
    public final void h(int i) {
        String str;
        iob iobVar = this.a;
        e eVar = iobVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + pq7.v1(iobVar.a).S2 + "/addstickers/" + iobVar.L1.set.short_name;
            } else {
                str = "https://" + pq7.v1(iobVar.a).S2 + "/addemoji/" + iobVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = iobVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = iobVar.getContext();
                }
                wnb wnbVar = new wnb(iobVar, context, str2, str2, iobVar.K0);
                if (eVar == null) {
                    wnbVar.show();
                    return;
                }
                eVar.showDialog(wnbVar);
                if (eVar instanceof yx1) {
                    boolean c8 = ((yx1) eVar).c8();
                    wnbVar.j0 = c8;
                    wnbVar.h = c8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    cn.g(str2);
                    new d61((FrameLayout) iobVar.b, iobVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (iobVar.K1) {
                    iobVar.B0();
                    return;
                } else {
                    iobVar.D0();
                    return;
                }
            }
            if (i == 4) {
                nob.c(iobVar.L1.set, iobVar.K0, iobVar.getContext(), new zib(iobVar, b));
            } else if (i == 5) {
                nob.b(iobVar.L1.set, iobVar.K0, iobVar.getContext(), new vnb(iobVar, b2));
            }
        }
    }
}
