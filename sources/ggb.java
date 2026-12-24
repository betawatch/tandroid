// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tlgen.TLMethod_stickers_changeStickerPosition;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ggb extends l16 {
    public int f;
    public final /* synthetic */ ngb g;

    public ggb(ngb ngbVar) {
        this.g = ngbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        int i = cj9Var.f;
        if (i == 3 || i != cj9Var2.f) {
            return false;
        }
        ngb ngbVar = this.g;
        if (ngbVar.I1 == null) {
            return false;
        }
        int b = cj9Var.b();
        int b2 = cj9Var2.b();
        ngbVar.I1.documents.add(b2, ngbVar.I1.documents.remove(b));
        ngbVar.j1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // j16
    public final void q(cj9 cj9Var, int i) {
        ngb ngbVar = this.g;
        if (i != 0 || ngbVar.l1 == null || this.f <= 0) {
            if (i == 2) {
                ngbVar.l1 = ((reb) cj9Var.a).getSticker();
            }
        } else {
            TLMethod_stickers_changeStickerPosition tLMethod_stickers_changeStickerPosition = new TLMethod_stickers_changeStickerPosition();
            tLMethod_stickers_changeStickerPosition.position = this.f;
            tLMethod_stickers_changeStickerPosition.sticker = uz6.d0(ngbVar.l1, "").document;
            this.f = -1;
            ngbVar.l1 = null;
        }
    }

    @Override // j16
    public final void r(cj9 cj9Var) {
    }

    @Override // j16
    public final void p(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
    }
}
