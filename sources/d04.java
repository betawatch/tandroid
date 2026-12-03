// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d04 extends lp {
    public final /* synthetic */ p04 c;

    public d04(p04 p04Var) {
        this.c = p04Var;
    }

    @Override // lp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        p04 p04Var = this.c;
        n95 n95Var = p04Var.t1;
        b04 b04Var = p04Var.k1;
        uw uwVar = p04Var.m1;
        if (uwVar.getAdapter() == null || uwVar.getAdapter().d(i) != 1) {
            return n95Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = b04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (b04Var.c.length > 1) {
                size = Math.min(n95Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = b04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) b04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
