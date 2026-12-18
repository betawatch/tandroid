// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uz1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((bf2) obj).be);
            case 2:
                return Float.valueOf(((vs8) obj).a);
            case 3:
                return Float.valueOf(((hk9) obj).w);
            default:
                return Float.valueOf(((l9c) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((bf2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((vs8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((hk9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                l9c l9cVar = (l9c) obj;
                l9cVar.h = ((Float) obj2).floatValue();
                l9cVar.invalidate();
                break;
        }
    }
}
