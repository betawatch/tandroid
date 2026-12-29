// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                return Float.valueOf(((pd2) obj).ze);
            case 2:
                return Float.valueOf(((ln8) obj).a);
            case 3:
                return Float.valueOf(((ne9) obj).w);
            default:
                return Float.valueOf(((uoe) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((pd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((ln8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((ne9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                uoe uoeVar = (uoe) obj;
                uoeVar.h = ((Float) obj2).floatValue();
                uoeVar.invalidate();
                break;
        }
    }
}
