// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                return Float.valueOf(((bd2) obj).xd);
            case 2:
                return Float.valueOf(((uf8) obj).a);
            case 3:
                return Float.valueOf(((x69) obj).w);
            default:
                return Float.valueOf(((wtb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((bd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((uf8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((x69) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                wtb wtbVar = (wtb) obj;
                wtbVar.h = ((Float) obj2).floatValue();
                wtbVar.invalidate();
                break;
        }
    }
}
