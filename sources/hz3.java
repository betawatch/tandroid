// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hz3 extends xo {
    public final /* synthetic */ tz3 c;

    public hz3(tz3 tz3Var) {
        this.c = tz3Var;
    }

    @Override // xo
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        tz3 tz3Var = this.c;
        r85 r85Var = tz3Var.t1;
        fz3 fz3Var = tz3Var.k1;
        gw gwVar = tz3Var.m1;
        if (gwVar.getAdapter() == null || gwVar.getAdapter().d(i) != 1) {
            return r85Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = fz3Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (fz3Var.c.length > 1) {
                size = Math.min(r85Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = fz3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) fz3Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
