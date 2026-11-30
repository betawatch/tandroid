// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ ps7(byte b) {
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
                return ava.a1((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return ava.a1((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return ava.a1((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((akc) obj).a;
        }
    }
}
