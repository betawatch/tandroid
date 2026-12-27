// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g58 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ g58(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((t9c) obj).rating;
            case 1:
                return ((t9c) obj).rating;
            case 2:
                return ((t9c) obj).rating;
            case 3:
                return iab.V0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return iab.V0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return iab.V0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((lme) obj).a;
        }
    }
}
