// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s48 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ s48(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((l8c) obj).rating;
            case 1:
                return ((l8c) obj).rating;
            case 2:
                return ((l8c) obj).rating;
            case 3:
                return j9b.V0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return j9b.V0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return j9b.V0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((wke) obj).a;
        }
    }
}
