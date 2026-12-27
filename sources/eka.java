// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eka extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ fka c;

    public /* synthetic */ eka(fka fkaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = fkaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fka fkaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    fkaVar.removeView((View) arrayList.get(i));
                }
                fkaVar.getClass();
                fkaVar.h.clear();
                fkaVar.b = null;
                fkaVar.c = false;
                ((gka) fkaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fkaVar.removeView((View) arrayList.get(i2));
                }
                fkaVar.h.clear();
                fkaVar.b = null;
                fkaVar.c = false;
                ((gka) fkaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
