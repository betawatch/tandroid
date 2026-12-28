// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t14 extends kq {
    public final /* synthetic */ e24 c;

    public t14(e24 e24Var) {
        this.c = e24Var;
    }

    @Override // kq
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        e24 e24Var = this.c;
        nd5 nd5Var = e24Var.w1;
        s14 s14Var = e24Var.n1;
        qx qxVar = e24Var.p1;
        if (qxVar.getAdapter() == null || qxVar.getAdapter().d(i) != 1) {
            return nd5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = s14Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (s14Var.c.length > 1) {
                size = Math.min(nd5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = s14Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) s14Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
