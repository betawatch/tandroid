// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                return Float.valueOf(((mi8) obj).a);
            case 3:
                return Float.valueOf(((q99) obj).w);
            default:
                return Float.valueOf(((qwb) obj).h);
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
                ((mi8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((q99) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                qwb qwbVar = (qwb) obj;
                qwbVar.h = ((Float) obj2).floatValue();
                qwbVar.invalidate();
                break;
        }
    }
}
