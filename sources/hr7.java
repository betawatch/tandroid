// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ hr7(byte b) {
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
                return sta.a1((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return sta.a1((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return sta.a1((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((sic) obj).a;
        }
    }
}
