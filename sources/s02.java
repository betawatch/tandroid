// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s02 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s02(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((eg2) obj).le);
            case 2:
                return Float.valueOf(((iu8) obj).a);
            case 3:
                return Float.valueOf(((bm9) obj).w);
            default:
                return Float.valueOf(((nbc) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((eg2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((iu8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((bm9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                nbc nbcVar = (nbc) obj;
                nbcVar.h = ((Float) obj2).floatValue();
                nbcVar.invalidate();
                break;
        }
    }
}
