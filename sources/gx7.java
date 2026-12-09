// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ gx7(byte b) {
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
                return qza.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return qza.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return qza.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((uoc) obj).a;
        }
    }
}
