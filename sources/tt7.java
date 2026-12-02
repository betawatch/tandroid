// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ tt7(byte b) {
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
                return fwa.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return fwa.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return fwa.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((ilc) obj).a;
        }
    }
}
