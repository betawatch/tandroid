// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fz2 extends dg9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ iz2 d;

    public fz2(iz2 iz2Var, ArrayList arrayList) {
        this.d = iz2Var;
        this.c = arrayList;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.c.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        hz2 hz2Var = (hz2) fh9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        mf0 mf0Var = hz2Var.a;
        hz2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        wva wvaVar = hz2Var.b;
        if (z) {
            wvaVar.l(ii6.M0(2131747973, null), false);
            mf0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        wvaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            mf0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
        lqb f = ls3.f(stickerSetCovered.cover, eyb.U6, 1.0f, hz2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            mf0Var.o(tt5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            mf0Var.o(tt5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            mf0Var.o(tt5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        hz2 hz2Var = new hz2(viewGroup.getContext(), this.d.c0);
        hz2Var.setLayoutParams(new rg9(-2, bm.M(48.0f)));
        return new of9(hz2Var);
    }
}
