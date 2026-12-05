// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ry1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ry1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((ld2) obj).Ad);
            case 2:
                return Float.valueOf(((uj8) obj).a);
            case 3:
                return Float.valueOf(((za9) obj).w);
            default:
                return Float.valueOf(((gyb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((ld2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((uj8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((za9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                gyb gybVar = (gyb) obj;
                gybVar.h = ((Float) obj2).floatValue();
                gybVar.invalidate();
                break;
        }
    }
}
