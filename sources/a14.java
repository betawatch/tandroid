// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a14 extends yp {
    public final /* synthetic */ l14 c;

    public a14(l14 l14Var) {
        this.c = l14Var;
    }

    @Override // yp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        l14 l14Var = this.c;
        jc5 jc5Var = l14Var.t1;
        y04 y04Var = l14Var.k1;
        ex exVar = l14Var.m1;
        if (exVar.getAdapter() == null || exVar.getAdapter().d(i) != 1) {
            return jc5Var.J;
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
                size = Math.min(jc5Var.J << 1, size);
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
