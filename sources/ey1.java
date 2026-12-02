// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                return Float.valueOf(((xh8) obj).a);
            case 3:
                return Float.valueOf(((a99) obj).w);
            default:
                return Float.valueOf(((yvb) obj).h);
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
                ((xh8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((a99) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                yvb yvbVar = (yvb) obj;
                yvbVar.h = ((Float) obj2).floatValue();
                yvbVar.invalidate();
                break;
        }
    }
}
