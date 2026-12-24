// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cz2 extends ai9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ fz2 d;

    public cz2(fz2 fz2Var, ArrayList arrayList) {
        this.d = fz2Var;
        this.c = arrayList;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.c.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        ez2 ez2Var = (ez2) cj9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        mf0 mf0Var = ez2Var.a;
        ez2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        xxa xxaVar = ez2Var.b;
        if (z) {
            xxaVar.l(wi6.M0(2131747924, null), false);
            mf0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        xxaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            mf0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
        tsb f = os3.f(stickerSetCovered.cover, p0c.U6, 1.0f, ez2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            mf0Var.o(gu5.c(y, document2), null, "webp", null, stickerSetCovered);
        } else if (y != null) {
            mf0Var.o(gu5.c(y, document2), null, "webp", f, stickerSetCovered);
        } else {
            mf0Var.o(gu5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        ez2 ez2Var = new ez2(viewGroup.getContext(), this.d.c0);
        ez2Var.setLayoutParams(new oi9(-2, bm.M(48.0f)));
        return new lh9(ez2Var);
    }
}
