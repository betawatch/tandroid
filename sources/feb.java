// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class feb extends v06 {
    public int f;
    public final /* synthetic */ meb g;

    public feb(meb mebVar) {
        this.g = mebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // t06
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        int i = bh9Var.f;
        if (i == 3 || i != bh9Var2.f) {
            return false;
        }
        meb mebVar = this.g;
        if (mebVar.I1 == null) {
            return false;
        }
        int b = bh9Var.b();
        int b2 = bh9Var2.b();
        mebVar.I1.documents.add(b2, mebVar.I1.documents.remove(b));
        mebVar.j1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // t06
    public final void q(bh9 bh9Var, int i) {
        meb mebVar = this.g;
        if (i != 0 || mebVar.l1 == null || this.f <= 0) {
            if (i == 2) {
                mebVar.l1 = ((rcb) bh9Var.a).getSticker();
            }
        } else {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = my6.c0(mebVar.l1, "").document;
            this.f = -1;
            mebVar.l1 = null;
        }
    }

    @Override // t06
    public final void r(bh9 bh9Var) {
    }

    @Override // t06
    public final void p(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
    }
}
