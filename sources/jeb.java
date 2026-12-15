// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jeb extends y06 {
    public int f;
    public final /* synthetic */ qeb g;

    public jeb(qeb qebVar) {
        this.g = qebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // w06
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        int i = fh9Var.f;
        if (i == 3 || i != fh9Var2.f) {
            return false;
        }
        qeb qebVar = this.g;
        if (qebVar.I1 == null) {
            return false;
        }
        int b = fh9Var.b();
        int b2 = fh9Var2.b();
        qebVar.I1.documents.add(b2, qebVar.I1.documents.remove(b));
        qebVar.j1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // w06
    public final void q(fh9 fh9Var, int i) {
        qeb qebVar = this.g;
        if (i != 0 || qebVar.l1 == null || this.f <= 0) {
            if (i == 2) {
                qebVar.l1 = ((vcb) fh9Var.a).getSticker();
            }
        } else {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = qy6.c0(qebVar.l1, "").document;
            this.f = -1;
            qebVar.l1 = null;
        }
    }

    @Override // w06
    public final void r(fh9 fh9Var) {
    }

    @Override // w06
    public final void p(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
    }
}
