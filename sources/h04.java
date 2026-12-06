// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h04 extends qp {
    public final /* synthetic */ t04 c;

    public h04(t04 t04Var) {
        this.c = t04Var;
    }

    @Override // qp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        t04 t04Var = this.c;
        ba5 ba5Var = t04Var.t1;
        f04 f04Var = t04Var.k1;
        zw zwVar = t04Var.m1;
        if (zwVar.getAdapter() == null || zwVar.getAdapter().d(i) != 1) {
            return ba5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = f04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (f04Var.c.length > 1) {
                size = Math.min(ba5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = f04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) f04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
