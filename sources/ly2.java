// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ly2 extends lc9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ oy2 d;

    public ly2(oy2 oy2Var, ArrayList arrayList) {
        this.d = oy2Var;
        this.c = arrayList;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.c.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ny2 ny2Var = (ny2) pd9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        af0 af0Var = ny2Var.a;
        ny2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        ura uraVar = ny2Var.b;
        if (z) {
            uraVar.l(pf6.M0(2131748005, null), false);
            af0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        uraVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            af0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
        cmb f = mr3.f(stickerSetCovered.cover, xtb.a7, 1.0f, ny2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            af0Var.o(dr5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            af0Var.o(dr5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            af0Var.o(dr5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ny2 ny2Var = new ny2(viewGroup.getContext(), this.d.c0);
        ny2Var.setLayoutParams(new bd9(-2, ol.M(48.0f)));
        return new wb9(ny2Var);
    }
}
