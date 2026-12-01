// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ st7(byte b) {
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
                return ewa.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return ewa.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return ewa.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((flc) obj).a;
        }
    }
}
