// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d13 extends on9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ g13 d;

    public d13(g13 g13Var, ArrayList arrayList) {
        this.d = g13Var;
        this.c = arrayList;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        f13 f13Var = (f13) qo9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        vg0 vg0Var = f13Var.a;
        f13Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        j4b j4bVar = f13Var.b;
        if (z) {
            j4bVar.l(oo6.M0(2131747896, null), false);
            vg0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        j4bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            vg0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
        czb f = aw3.f(stickerSetCovered.cover, fqd.U6, 1.0f, f13Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            vg0Var.o(mz5.c(y, document2), null, "webp", null, stickerSetCovered);
        } else if (y != null) {
            vg0Var.o(mz5.c(y, document2), null, "webp", f, stickerSetCovered);
        } else {
            vg0Var.o(mz5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        f13 f13Var = new f13(viewGroup.getContext(), this.d.c0);
        f13Var.setLayoutParams(new co9(-2, an.M(48.0f)));
        return new zm9(f13Var);
    }
}
