// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sy1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((md2) obj).Ad);
            case 2:
                return Float.valueOf(((ni8) obj).a);
            case 3:
                return Float.valueOf(((s99) obj).w);
            default:
                return Float.valueOf(((qwb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((md2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((ni8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((s99) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                qwb qwbVar = (qwb) obj;
                qwbVar.h = ((Float) obj2).floatValue();
                qwbVar.invalidate();
                break;
        }
    }
}
