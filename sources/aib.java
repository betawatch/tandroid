// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class aib extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ raa c;

    public /* synthetic */ aib(raa raaVar, ArrayList arrayList, byte b) {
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
                bib bibVar = (bib) raaVar.n;
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                bibVar.b.setAllowDrawCursor(true);
                qhb qhbVar = bibVar.h;
                if (qhbVar != null) {
                    qhbVar.run();
                }
                if (bibVar.M) {
                    bibVar.fullScroll(ru7.N1);
                    bibVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    raaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = raaVar.h;
                bib bibVar2 = (bib) raaVar.n;
                arrayList2.clear();
                raaVar.b = null;
                raaVar.c = false;
                bibVar2.b.setAllowDrawCursor(true);
                qhb qhbVar2 = bibVar2.h;
                if (qhbVar2 != null) {
                    qhbVar2.run();
                }
                if (bibVar2.M) {
                    bibVar2.fullScroll(ru7.N1);
                    bibVar2.M = false;
                    break;
                }
                break;
        }
    }
}
