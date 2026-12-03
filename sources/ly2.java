// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ly2 extends kc9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ oy2 d;

    public ly2(oy2 oy2Var, ArrayList arrayList) {
        this.d = oy2Var;
        this.c = arrayList;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.c.size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        ny2 ny2Var = (ny2) od9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        af0 af0Var = ny2Var.a;
        ny2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        tra traVar = ny2Var.b;
        if (z) {
            traVar.l(of6.M0(2131748005, null), false);
            af0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        traVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            af0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
        bmb f = mr3.f(stickerSetCovered.cover, wtb.a7, 1.0f, ny2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            af0Var.o(cr5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            af0Var.o(cr5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            af0Var.o(cr5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        ny2 ny2Var = new ny2(viewGroup.getContext(), this.d.c0);
        ny2Var.setLayoutParams(new ad9(-2, ol.M(48.0f)));
        return new vb9(ny2Var);
    }
}
