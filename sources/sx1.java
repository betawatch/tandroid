// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                return Float.valueOf(((ec2) obj).xd);
            case 2:
                return Float.valueOf(((kf8) obj).a);
            case 3:
                return Float.valueOf(((q69) obj).w);
            default:
                return Float.valueOf(((jtb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((ec2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((kf8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((q69) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                jtb jtbVar = (jtb) obj;
                jtbVar.h = ((Float) obj2).floatValue();
                jtbVar.invalidate();
                break;
        }
    }
}
