// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class msb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ fka c;

    public /* synthetic */ msb(fka fkaVar, ArrayList arrayList, byte b) {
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
                nsb nsbVar = (nsb) fkaVar.n;
                fkaVar.h.clear();
                fkaVar.b = null;
                fkaVar.c = false;
                nsbVar.b.setAllowDrawCursor(true);
                csb csbVar = nsbVar.h;
                if (csbVar != null) {
                    csbVar.run();
                }
                if (nsbVar.P) {
                    nsbVar.fullScroll(q28.N1);
                    nsbVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fkaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = fkaVar.h;
                nsb nsbVar2 = (nsb) fkaVar.n;
                arrayList2.clear();
                fkaVar.b = null;
                fkaVar.c = false;
                nsbVar2.b.setAllowDrawCursor(true);
                csb csbVar2 = nsbVar2.h;
                if (csbVar2 != null) {
                    csbVar2.run();
                }
                if (nsbVar2.P) {
                    nsbVar2.fullScroll(q28.N1);
                    nsbVar2.P = false;
                    break;
                }
                break;
        }
    }
}
