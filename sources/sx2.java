// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sx2 extends tb9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ vx2 d;

    public sx2(vx2 vx2Var, ArrayList arrayList) {
        this.d = vx2Var;
        this.c = arrayList;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.c.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ux2 ux2Var = (ux2) zc9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        ne0 ne0Var = ux2Var.a;
        ux2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        era eraVar = ux2Var.b;
        if (z) {
            eraVar.l(ue6.M0(2131748005, null), false);
            ne0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        eraVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            ne0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
        jlb f = rq3.f(stickerSetCovered.cover, etb.a7, 1.0f, ux2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            ne0Var.o(iq5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            ne0Var.o(iq5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            ne0Var.o(iq5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        ux2 ux2Var = new ux2(viewGroup.getContext(), this.d.c0);
        ux2Var.setLayoutParams(new lc9(-2, gl.M(48.0f)));
        return new eb9(ux2Var);
    }
}
