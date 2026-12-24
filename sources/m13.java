// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m13 extends to9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ p13 d;

    public m13(p13 p13Var, ArrayList arrayList) {
        this.d = p13Var;
        this.c = arrayList;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.c.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        o13 o13Var = (o13) vp9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        yg0 yg0Var = o13Var.a;
        o13Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        p5b p5bVar = o13Var.b;
        if (z) {
            p5bVar.l(xo6.M0(2131747893, null), false);
            yg0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        p5bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            yg0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
        q0c f = hw3.f(stickerSetCovered.cover, l8c.U6, 1.0f, o13Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            yg0Var.o(xz5.c(y, document2), null, "webp", null, stickerSetCovered);
        } else if (y != null) {
            yg0Var.o(xz5.c(y, document2), null, "webp", f, stickerSetCovered);
        } else {
            yg0Var.o(xz5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        o13 o13Var = new o13(viewGroup.getContext(), this.d.c0);
        o13Var.setLayoutParams(new hp9(-2, cn.M(48.0f)));
        return new eo9(o13Var);
    }
}
