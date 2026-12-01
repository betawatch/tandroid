// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sx2 extends sb9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ vx2 d;

    public sx2(vx2 vx2Var, ArrayList arrayList) {
        this.d = vx2Var;
        this.c = arrayList;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.c.size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        ux2 ux2Var = (ux2) yc9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        ne0 ne0Var = ux2Var.a;
        ux2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        dra draVar = ux2Var.b;
        if (z) {
            draVar.l(ve6.M0(2131748008, null), false);
            ne0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        draVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            ne0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = vd4.x(document.thumbs, 90, false, null, false);
        ilb f = sq3.f(stickerSetCovered.cover, ctb.a7, 1.0f, ux2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            ne0Var.o(jq5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            ne0Var.o(jq5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            ne0Var.o(jq5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ux2 ux2Var = new ux2(viewGroup.getContext(), this.d.c0);
        ux2Var.setLayoutParams(new kc9(-2, gl.M(48.0f)));
        return new db9(ux2Var);
    }
}
