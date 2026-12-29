// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u14 extends kq {
    public final /* synthetic */ f24 c;

    public u14(f24 f24Var) {
        this.c = f24Var;
    }

    @Override // kq
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        f24 f24Var = this.c;
        pd5 pd5Var = f24Var.w1;
        t14 t14Var = f24Var.n1;
        qx qxVar = f24Var.p1;
        if (qxVar.getAdapter() == null || qxVar.getAdapter().d(i) != 1) {
            return pd5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = t14Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (t14Var.c.length > 1) {
                size = Math.min(pd5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = t14Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) t14Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
