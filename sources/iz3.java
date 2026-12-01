// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class iz3 extends xo {
    public final /* synthetic */ uz3 c;

    public iz3(uz3 uz3Var) {
        this.c = uz3Var;
    }

    @Override // xo
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        uz3 uz3Var = this.c;
        s85 s85Var = uz3Var.t1;
        gz3 gz3Var = uz3Var.k1;
        gw gwVar = uz3Var.m1;
        if (gwVar.getAdapter() == null || gwVar.getAdapter().d(i) != 1) {
            return s85Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = gz3Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (gz3Var.c.length > 1) {
                size = Math.min(s85Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = gz3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) gz3Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
