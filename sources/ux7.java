// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ ux7(byte b) {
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
                return y0b.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return y0b.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return y0b.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((nqc) obj).a;
        }
    }
}
