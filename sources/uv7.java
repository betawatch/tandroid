// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ uv7(byte b) {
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
                return mya.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return mya.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return mya.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((tnc) obj).a;
        }
    }
}
