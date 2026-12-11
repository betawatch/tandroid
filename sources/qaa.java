// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ raa c;

    public /* synthetic */ qaa(raa raaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = raaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        raa raaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    raaVar.removeView((View) arrayList.get(i));
                }
                raaVar.getClass();
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                ((saa) raaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    raaVar.removeView((View) arrayList.get(i2));
                }
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                ((saa) raaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
