// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ qx7(byte b) {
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
                return u0b.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return u0b.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return u0b.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((dqc) obj).a;
        }
    }
}
