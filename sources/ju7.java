// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ ju7(byte b) {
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
                return ywa.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return ywa.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return ywa.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((dmc) obj).a;
        }
    }
}
