// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ iu7(byte b) {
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
                return xwa.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return xwa.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return xwa.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((cmc) obj).a;
        }
    }
}
