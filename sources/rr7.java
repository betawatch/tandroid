// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ rr7(byte b) {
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
                return bua.a1((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return bua.a1((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return bua.a1((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((djc) obj).a;
        }
    }
}
