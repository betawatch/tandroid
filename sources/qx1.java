// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qx1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((hc2) obj).ze);
            case 2:
                return Float.valueOf(((qi8) obj).a);
            case 3:
                return Float.valueOf(((c99) obj).w);
            default:
                return Float.valueOf(((qxe) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((hc2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((qi8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((c99) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                qxe qxeVar = (qxe) obj;
                qxeVar.h = ((Float) obj2).floatValue();
                qxeVar.invalidate();
                break;
        }
    }
}
