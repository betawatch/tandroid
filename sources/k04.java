// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k04 extends xp {
    public final /* synthetic */ w04 c;

    public k04(w04 w04Var) {
        this.c = w04Var;
    }

    @Override // xp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        w04 w04Var = this.c;
        gb5 gb5Var = w04Var.t1;
        i04 i04Var = w04Var.k1;
        dx dxVar = w04Var.m1;
        if (dxVar.getAdapter() == null || dxVar.getAdapter().d(i) != 1) {
            return gb5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = i04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (i04Var.c.length > 1) {
                size = Math.min(gb5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = i04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) i04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
