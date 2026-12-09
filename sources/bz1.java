// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bz1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bz1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((vd2) obj).yd);
            case 2:
                return Float.valueOf(((jl8) obj).a);
            case 3:
                return Float.valueOf(((nc9) obj).w);
            default:
                return Float.valueOf(((hzb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((vd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((jl8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((nc9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                hzb hzbVar = (hzb) obj;
                hzbVar.h = ((Float) obj2).floatValue();
                hzbVar.invalidate();
                break;
        }
    }
}
