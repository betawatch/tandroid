// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tcb extends zz5 {
    public int f;
    public final /* synthetic */ adb g;

    public tcb(adb adbVar) {
        this.g = adbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // xz5
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        int i = zf9Var.f;
        if (i == 3 || i != zf9Var2.f) {
            return false;
        }
        adb adbVar = this.g;
        if (adbVar.I1 == null) {
            return false;
        }
        int b = zf9Var.b();
        int b2 = zf9Var2.b();
        adbVar.I1.documents.add(b2, adbVar.I1.documents.remove(b));
        adbVar.j1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // xz5
    public final void q(zf9 zf9Var, int i) {
        adb adbVar = this.g;
        if (i != 0 || adbVar.l1 == null || this.f <= 0) {
            if (i == 2) {
                adbVar.l1 = ((ebb) zf9Var.a).getSticker();
            }
        } else {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = rx6.c0(adbVar.l1, "").document;
            this.f = -1;
            adbVar.l1 = null;
        }
    }

    @Override // xz5
    public final void r(zf9 zf9Var) {
    }

    @Override // xz5
    public final void p(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2, int i, int i2, int i3) {
    }
}
