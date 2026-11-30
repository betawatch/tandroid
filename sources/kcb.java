// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class kcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l5a c;

    public /* synthetic */ kcb(l5a l5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = l5aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5a l5aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    l5aVar.removeView((View) arrayList.get(i));
                }
                l5aVar.getClass();
                lcb lcbVar = (lcb) l5aVar.n;
                l5aVar.h.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                lcbVar.b.setAllowDrawCursor(true);
                acb acbVar = lcbVar.h;
                if (acbVar != null) {
                    acbVar.run();
                }
                if (lcbVar.M) {
                    lcbVar.fullScroll(ep7.N1);
                    lcbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l5aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = l5aVar.h;
                lcb lcbVar2 = (lcb) l5aVar.n;
                arrayList2.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                lcbVar2.b.setAllowDrawCursor(true);
                acb acbVar2 = lcbVar2.h;
                if (acbVar2 != null) {
                    acbVar2.run();
                }
                if (lcbVar2.M) {
                    lcbVar2.fullScroll(ep7.N1);
                    lcbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
