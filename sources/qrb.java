// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qrb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ uja c;

    public /* synthetic */ qrb(uja ujaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ujaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uja ujaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ujaVar.removeView((View) arrayList.get(i));
                }
                ujaVar.getClass();
                rrb rrbVar = (rrb) ujaVar.n;
                ujaVar.h.clear();
                ujaVar.b = null;
                ujaVar.c = false;
                rrbVar.b.setAllowDrawCursor(true);
                frb frbVar = rrbVar.h;
                if (frbVar != null) {
                    frbVar.run();
                }
                if (rrbVar.P) {
                    rrbVar.fullScroll(v18.N1);
                    rrbVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ujaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = ujaVar.h;
                rrb rrbVar2 = (rrb) ujaVar.n;
                arrayList2.clear();
                ujaVar.b = null;
                ujaVar.c = false;
                rrbVar2.b.setAllowDrawCursor(true);
                frb frbVar2 = rrbVar2.h;
                if (frbVar2 != null) {
                    frbVar2.run();
                }
                if (rrbVar2.P) {
                    rrbVar2.fullScroll(v18.N1);
                    rrbVar2.P = false;
                    break;
                }
                break;
        }
    }
}
