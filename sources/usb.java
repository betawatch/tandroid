// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class usb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ mka c;

    public /* synthetic */ usb(mka mkaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = mkaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mka mkaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    mkaVar.removeView((View) arrayList.get(i));
                }
                mkaVar.getClass();
                vsb vsbVar = (vsb) mkaVar.n;
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                vsbVar.b.setAllowDrawCursor(true);
                jsb jsbVar = vsbVar.h;
                if (jsbVar != null) {
                    jsbVar.run();
                }
                if (vsbVar.P) {
                    vsbVar.fullScroll(v28.N1);
                    vsbVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mkaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = mkaVar.h;
                vsb vsbVar2 = (vsb) mkaVar.n;
                arrayList2.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                vsbVar2.b.setAllowDrawCursor(true);
                jsb jsbVar2 = vsbVar2.h;
                if (jsbVar2 != null) {
                    jsbVar2.run();
                }
                if (vsbVar2.P) {
                    vsbVar2.fullScroll(v28.N1);
                    vsbVar2.P = false;
                    break;
                }
                break;
        }
    }
}
