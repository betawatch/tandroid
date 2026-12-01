// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ey1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((yc2) obj).xd);
            case 2:
                return Float.valueOf(((wh8) obj).a);
            case 3:
                return Float.valueOf(((y89) obj).w);
            default:
                return Float.valueOf(((wvb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((yc2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((wh8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((y89) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                wvb wvbVar = (wvb) obj;
                wvbVar.h = ((Float) obj2).floatValue();
                wvbVar.invalidate();
                break;
        }
    }
}
