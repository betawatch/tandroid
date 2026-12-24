// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l58 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ l58(byte b) {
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
                return pab.V0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return pab.V0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return pab.V0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((f3d) obj).a;
        }
    }
}
