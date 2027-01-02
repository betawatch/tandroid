// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ex1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ex1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((nb2) obj).ze);
            case 2:
                return Float.valueOf(((wf8) obj).a);
            case 3:
                return Float.valueOf(((o59) obj).w);
            default:
                return Float.valueOf(((uxe) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((nb2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((wf8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((o59) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                uxe uxeVar = (uxe) obj;
                uxeVar.h = ((Float) obj2).floatValue();
                uxeVar.invalidate();
                break;
        }
    }
}
