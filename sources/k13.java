// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k13 extends tn9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ n13 d;

    public k13(n13 n13Var, ArrayList arrayList) {
        this.d = n13Var;
        this.c = arrayList;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.c.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        m13 m13Var = (m13) vo9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        yg0 yg0Var = m13Var.a;
        m13Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        q4b q4bVar = m13Var.b;
        if (z) {
            q4bVar.l(uo6.M0(2131747896, null), false);
            yg0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        q4bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            yg0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
        jzb f = fw3.f(stickerSetCovered.cover, d7c.U6, 1.0f, m13Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            yg0Var.o(tz5.c(y, document2), null, "webp", null, stickerSetCovered);
        } else if (y != null) {
            yg0Var.o(tz5.c(y, document2), null, "webp", f, stickerSetCovered);
        } else {
            yg0Var.o(tz5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        m13 m13Var = new m13(viewGroup.getContext(), this.d.c0);
        m13Var.setLayoutParams(new ho9(-2, cn.M(48.0f)));
        return new en9(m13Var);
    }
}
