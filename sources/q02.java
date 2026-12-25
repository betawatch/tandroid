// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q02 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q02(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((dg2) obj).le);
            case 2:
                return Float.valueOf(((it8) obj).a);
            case 3:
                return Float.valueOf(((bl9) obj).w);
            default:
                return Float.valueOf(((eac) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((dg2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((it8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((bl9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                eac eacVar = (eac) obj;
                eacVar.h = ((Float) obj2).floatValue();
                eacVar.invalidate();
                break;
        }
    }
}
