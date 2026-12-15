// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uba extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ vba c;

    public /* synthetic */ uba(vba vbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = vbaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vba vbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    vbaVar.removeView((View) arrayList.get(i));
                }
                vbaVar.getClass();
                vbaVar.h.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ((wba) vbaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vbaVar.removeView((View) arrayList.get(i2));
                }
                vbaVar.h.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ((wba) vbaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
