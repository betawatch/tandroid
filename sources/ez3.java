// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ez3 extends yp {
    public final /* synthetic */ qz3 c;

    public ez3(qz3 qz3Var) {
        this.c = qz3Var;
    }

    @Override // yp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        qz3 qz3Var = this.c;
        m75 m75Var = qz3Var.x1;
        cz3 cz3Var = qz3Var.o1;
        hx hxVar = qz3Var.q1;
        if (hxVar.getAdapter() == null || hxVar.getAdapter().d(i) != 1) {
            return m75Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = cz3Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (cz3Var.c.length > 1) {
                size = Math.min(m75Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = cz3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) cz3Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
