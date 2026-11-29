// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i7b extends gw5 {
    public int f;
    public final /* synthetic */ p7b g;

    public i7b(p7b p7bVar) {
        this.g = p7bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // ew5
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        int i = xa9Var.f;
        if (i == 3 || i != xa9Var2.f) {
            return false;
        }
        p7b p7bVar = this.g;
        if (p7bVar.M1 == null) {
            return false;
        }
        int b = xa9Var.b();
        int b2 = xa9Var2.b();
        p7bVar.M1.documents.add(b2, p7bVar.M1.documents.remove(b));
        p7bVar.n1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // ew5
    public final void q(xa9 xa9Var, int i) {
        p7b p7bVar = this.g;
        if (i != 0 || p7bVar.p1 == null || this.f <= 0) {
            if (i == 2) {
                p7bVar.p1 = ((t5b) xa9Var.a).getSticker();
            }
        } else {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = iu6.c0(p7bVar.p1, "").document;
            this.f = -1;
            p7bVar.p1 = null;
        }
    }

    @Override // ew5
    public final void r(xa9 xa9Var) {
    }

    @Override // ew5
    public final void p(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2, int i, int i2, int i3) {
    }
}
