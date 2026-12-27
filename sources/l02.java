// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l02 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l02(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((wf2) obj).le);
            case 2:
                return Float.valueOf(((eu8) obj).a);
            case 3:
                return Float.valueOf(((vl9) obj).w);
            default:
                return Float.valueOf(((pud) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((wf2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((eu8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((vl9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                pud pudVar = (pud) obj;
                pudVar.h = ((Float) obj2).floatValue();
                pudVar.invalidate();
                break;
        }
    }
}
