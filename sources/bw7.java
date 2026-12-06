// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ bw7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 1:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 2:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 3:
                return vya.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return vya.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return vya.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((aoc) obj).a;
        }
    }
}
