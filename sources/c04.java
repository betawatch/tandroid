// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c04 extends kp {
    public final /* synthetic */ o04 c;

    public c04(o04 o04Var) {
        this.c = o04Var;
    }

    @Override // kp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        o04 o04Var = this.c;
        m95 m95Var = o04Var.t1;
        a04 a04Var = o04Var.k1;
        tw twVar = o04Var.m1;
        if (twVar.getAdapter() == null || twVar.getAdapter().d(i) != 1) {
            return m95Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = a04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (a04Var.c.length > 1) {
                size = Math.min(m95Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = a04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) a04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
