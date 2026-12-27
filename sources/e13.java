// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e13 extends no9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ h13 d;

    public e13(h13 h13Var, ArrayList arrayList) {
        this.d = h13Var;
        this.c = arrayList;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        return this.c.size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        g13 g13Var = (g13) pp9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        vg0 vg0Var = g13Var.a;
        g13Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        i5b i5bVar = g13Var.b;
        if (z) {
            i5bVar.l(qo6.M0(2131747896, null), false);
            vg0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        i5bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            vg0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
        j0c f = bw3.f(stickerSetCovered.cover, ord.U6, 1.0f, g13Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            vg0Var.o(oz5.c(y, document2), null, "webp", null, stickerSetCovered);
        } else if (y != null) {
            vg0Var.o(oz5.c(y, document2), null, "webp", f, stickerSetCovered);
        } else {
            vg0Var.o(oz5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        g13 g13Var = new g13(viewGroup.getContext(), this.d.c0);
        g13Var.setLayoutParams(new bp9(-2, an.M(48.0f)));
        return new yn9(g13Var);
    }
}
