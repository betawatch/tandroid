// default package

import android.animation.ValueAnimator;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mab implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp b;
    public final /* synthetic */ int c;

    public /* synthetic */ mab(rp rpVar, int i, byte b) {
        this.a = b;
        this.b = rpVar;
        this.c = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.c;
        rp rpVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) rpVar.d;
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                arrayList.set(i, f);
                break;
            case 1:
                ArrayList arrayList2 = (ArrayList) rpVar.e;
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                f2.getClass();
                arrayList2.set(i, f2);
                break;
            case 2:
                ArrayList arrayList3 = (ArrayList) rpVar.f;
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                f3.getClass();
                arrayList3.set(i, f3);
                break;
            case 3:
                ArrayList arrayList4 = (ArrayList) rpVar.d;
                Float f4 = (Float) valueAnimator.getAnimatedValue();
                f4.getClass();
                arrayList4.set(i, f4);
                break;
            case 4:
                ArrayList arrayList5 = (ArrayList) rpVar.e;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                f5.getClass();
                arrayList5.set(i, f5);
                break;
            default:
                ArrayList arrayList6 = (ArrayList) rpVar.f;
                Float f6 = (Float) valueAnimator.getAnimatedValue();
                f6.getClass();
                arrayList6.set(i, f6);
                break;
        }
    }
}
