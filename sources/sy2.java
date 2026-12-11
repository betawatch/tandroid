// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sy2 extends xe9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ vy2 d;

    public sy2(vy2 vy2Var, ArrayList arrayList) {
        this.d = vy2Var;
        this.c = arrayList;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        return this.c.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        uy2 uy2Var = (uy2) zf9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        lf0 lf0Var = uy2Var.a;
        uy2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        kua kuaVar = uy2Var.b;
        if (z) {
            kuaVar.l(jh6.M0(2131747989, null), false);
            lf0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        kuaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            lf0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
        pob f = ur3.f(stickerSetCovered.cover, jwb.a7, 1.0f, uy2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            lf0Var.o(vs5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            lf0Var.o(vs5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            lf0Var.o(vs5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        uy2 uy2Var = new uy2(viewGroup.getContext(), this.d.c0);
        uy2Var.setLayoutParams(new lf9(-2, am.M(48.0f)));
        return new ie9(uy2Var);
    }
}
