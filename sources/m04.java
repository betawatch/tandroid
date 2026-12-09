// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m04 extends xp {
    public final /* synthetic */ y04 c;

    public m04(y04 y04Var) {
        this.c = y04Var;
    }

    @Override // xp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        y04 y04Var = this.c;
        gb5 gb5Var = y04Var.t1;
        k04 k04Var = y04Var.k1;
        ex exVar = y04Var.m1;
        if (exVar.getAdapter() == null || exVar.getAdapter().d(i) != 1) {
            return gb5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = k04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (k04Var.c.length > 1) {
                size = Math.min(gb5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = k04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) k04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
