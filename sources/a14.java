// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a14 extends yp {
    public final /* synthetic */ m14 c;

    public a14(m14 m14Var) {
        this.c = m14Var;
    }

    @Override // yp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        m14 m14Var = this.c;
        bc5 bc5Var = m14Var.t1;
        y04 y04Var = m14Var.k1;
        ex exVar = m14Var.m1;
        if (exVar.getAdapter() == null || exVar.getAdapter().d(i) != 1) {
            return bc5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = y04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (y04Var.c.length > 1) {
                size = Math.min(bc5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = y04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) y04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
