// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k02 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k02(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((vf2) obj).le);
            case 2:
                return Float.valueOf(((et8) obj).a);
            case 3:
                return Float.valueOf(((wk9) obj).w);
            default:
                return Float.valueOf(((gtd) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((vf2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((et8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((wk9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                gtd gtdVar = (gtd) obj;
                gtdVar.h = ((Float) obj2).floatValue();
                gtdVar.invalidate();
                break;
        }
    }
}
