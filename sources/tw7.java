// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ tw7(byte b) {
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
                return kza.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return kza.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return kza.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((koc) obj).a;
        }
    }
}
