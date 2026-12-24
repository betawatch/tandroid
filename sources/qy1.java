// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qy1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((yd2) obj).ce);
            case 2:
                return Float.valueOf(((wn8) obj).a);
            case 3:
                return Float.valueOf(((hf9) obj).w);
            default:
                return Float.valueOf(((q3c) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((yd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((wn8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((hf9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                q3c q3cVar = (q3c) obj;
                q3cVar.h = ((Float) obj2).floatValue();
                q3cVar.invalidate();
                break;
        }
    }
}
