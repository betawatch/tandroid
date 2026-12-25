// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b54 extends zq {
    public final /* synthetic */ m54 c;

    public b54(m54 m54Var) {
        this.c = m54Var;
    }

    @Override // zq
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        m54 m54Var = this.c;
        wh5 wh5Var = m54Var.w1;
        z44 z44Var = m54Var.n1;
        hy hyVar = m54Var.p1;
        if (hyVar.getAdapter() == null || hyVar.getAdapter().d(i) != 1) {
            return wh5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = z44Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (z44Var.c.length > 1) {
                size = Math.min(wh5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = z44Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) z44Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
