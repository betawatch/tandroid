// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ux2 extends t99 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ xx2 d;

    public ux2(xx2 xx2Var, ArrayList arrayList) {
        this.d = xx2Var;
        this.c = arrayList;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.c.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        wx2 wx2Var = (wx2) xa9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        df0 df0Var = wx2Var.a;
        wx2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        yoa yoaVar = wx2Var.b;
        if (z) {
            yoaVar.l(nd6.M0(2131747984, null), false);
            df0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        yoaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            df0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
        gjb f = sq3.f(stickerSetCovered.cover, brb.a7, 1.0f, wx2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            df0Var.o(ep5.c(w, document2), null, "webp", null, stickerSetCovered);
        } else if (w != null) {
            df0Var.o(ep5.c(w, document2), null, "webp", f, stickerSetCovered);
        } else {
            df0Var.o(ep5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wx2 wx2Var = new wx2(viewGroup.getContext(), this.d.c0);
        wx2Var.setLayoutParams(new ja9(-2, hm.L(48.0f)));
        return new e99(wx2Var);
    }
}
