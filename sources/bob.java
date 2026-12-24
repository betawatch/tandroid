// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tlgen.TLMethod_stickers_changeStickerPosition;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bob extends l76 {
    public int f;
    public final /* synthetic */ iob g;

    public bob(iob iobVar) {
        this.g = iobVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // j76
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        int i = vp9Var.f;
        if (i == 3 || i != vp9Var2.f) {
            return false;
        }
        iob iobVar = this.g;
        if (iobVar.L1 == null) {
            return false;
        }
        int b = vp9Var.b();
        int b2 = vp9Var2.b();
        iobVar.L1.documents.add(b2, iobVar.L1.documents.remove(b));
        iobVar.m1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // j76
    public final void q(vp9 vp9Var, int i) {
        iob iobVar = this.g;
        if (i != 0 || iobVar.o1 == null || this.f <= 0) {
            if (i == 2) {
                iobVar.o1 = ((mmb) vp9Var.a).getSticker();
            }
        } else {
            TLMethod_stickers_changeStickerPosition tLMethod_stickers_changeStickerPosition = new TLMethod_stickers_changeStickerPosition();
            tLMethod_stickers_changeStickerPosition.position = this.f;
            tLMethod_stickers_changeStickerPosition.sticker = x57.d0(iobVar.o1, "").document;
            this.f = -1;
            iobVar.o1 = null;
        }
    }

    @Override // j76
    public final void r(vp9 vp9Var) {
    }

    @Override // j76
    public final void p(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
    }
}
