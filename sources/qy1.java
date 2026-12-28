// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                return Float.valueOf(((od2) obj).le);
            case 2:
                return Float.valueOf(((tl8) obj).a);
            case 3:
                return Float.valueOf(((vc9) obj).w);
            default:
                return Float.valueOf(((vle) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((od2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((tl8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((vc9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                vle vleVar = (vle) obj;
                vleVar.h = ((Float) obj2).floatValue();
                vleVar.invalidate();
                break;
        }
    }
}
