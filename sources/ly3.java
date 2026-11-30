// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ly3 extends yo {
    public final /* synthetic */ xy3 c;

    public ly3(xy3 xy3Var) {
        this.c = xy3Var;
    }

    @Override // yo
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        xy3 xy3Var = this.c;
        u75 u75Var = xy3Var.x1;
        jy3 jy3Var = xy3Var.o1;
        hw hwVar = xy3Var.q1;
        if (hwVar.getAdapter() == null || hwVar.getAdapter().d(i) != 1) {
            return u75Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = jy3Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (jy3Var.c.length > 1) {
                size = Math.min(u75Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = jy3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) jy3Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
