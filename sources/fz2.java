// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fz2 extends zf9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ iz2 d;

    public fz2(iz2 iz2Var, ArrayList arrayList) {
        this.d = iz2Var;
        this.c = arrayList;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.c.size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        hz2 hz2Var = (hz2) bh9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        mf0 mf0Var = hz2Var.a;
        hz2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        sva svaVar = hz2Var.b;
        if (z) {
            svaVar.l(fi6.M0(2131747973, null), false);
            mf0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        svaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            mf0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
        aqb f = is3.f(stickerSetCovered.cover, vxb.U6, 1.0f, hz2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            mf0Var.o(qt5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            mf0Var.o(qt5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            mf0Var.o(qt5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        hz2 hz2Var = new hz2(viewGroup.getContext(), this.d.c0);
        hz2Var.setLayoutParams(new ng9(-2, bm.M(48.0f)));
        return new kf9(hz2Var);
    }
}
