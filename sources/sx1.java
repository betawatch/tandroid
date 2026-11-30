// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sx1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((fc2) obj).xd);
            case 2:
                return Float.valueOf(((sg8) obj).a);
            case 3:
                return Float.valueOf(((w79) obj).w);
            default:
                return Float.valueOf(((rub) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((fc2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((sg8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((w79) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                rub rubVar = (rub) obj;
                rubVar.h = ((Float) obj2).floatValue();
                rubVar.invalidate();
                break;
        }
    }
}
