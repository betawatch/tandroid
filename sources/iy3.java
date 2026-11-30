// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class iy3 extends yo {
    public final /* synthetic */ uy3 c;

    public iy3(uy3 uy3Var) {
        this.c = uy3Var;
    }

    @Override // yo
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        uy3 uy3Var = this.c;
        r65 r65Var = uy3Var.x1;
        gy3 gy3Var = uy3Var.o1;
        hw hwVar = uy3Var.q1;
        if (hwVar.getAdapter() == null || hwVar.getAdapter().d(i) != 1) {
            return r65Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = gy3Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (gy3Var.c.length > 1) {
                size = Math.min(r65Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = gy3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) gy3Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
