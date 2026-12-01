// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m9b extends nx5 {
    public int f;
    public final /* synthetic */ t9b g;

    public m9b(t9b t9bVar) {
        this.g = t9bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // lx5
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        int i = yc9Var.f;
        if (i == 3 || i != yc9Var2.f) {
            return false;
        }
        t9b t9bVar = this.g;
        if (t9bVar.I1 == null) {
            return false;
        }
        int b = yc9Var.b();
        int b2 = yc9Var2.b();
        t9bVar.I1.documents.add(b2, t9bVar.I1.documents.remove(b));
        t9bVar.j1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // lx5
    public final void q(yc9 yc9Var, int i) {
        t9b t9bVar = this.g;
        if (i != 0 || t9bVar.l1 == null || this.f <= 0) {
            if (i == 2) {
                t9bVar.l1 = ((x7b) yc9Var.a).getSticker();
            }
        } else {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = ov6.c0(t9bVar.l1, "").document;
            this.f = -1;
            t9bVar.l1 = null;
        }
    }

    @Override // lx5
    public final void r(yc9 yc9Var) {
    }

    @Override // lx5
    public final void p(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
    }
}
