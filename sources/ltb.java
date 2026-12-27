// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ltb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ fla c;

    public /* synthetic */ ltb(fla flaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = flaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fla flaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    flaVar.removeView((View) arrayList.get(i));
                }
                flaVar.getClass();
                mtb mtbVar = (mtb) flaVar.n;
                flaVar.h.clear();
                flaVar.b = null;
                flaVar.c = false;
                mtbVar.b.setAllowDrawCursor(true);
                btb btbVar = mtbVar.h;
                if (btbVar != null) {
                    btbVar.run();
                }
                if (mtbVar.P) {
                    mtbVar.fullScroll(e38.N1);
                    mtbVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    flaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = flaVar.h;
                mtb mtbVar2 = (mtb) flaVar.n;
                arrayList2.clear();
                flaVar.b = null;
                flaVar.c = false;
                mtbVar2.b.setAllowDrawCursor(true);
                btb btbVar2 = mtbVar2.h;
                if (btbVar2 != null) {
                    btbVar2.run();
                }
                if (mtbVar2.P) {
                    mtbVar2.fullScroll(e38.N1);
                    mtbVar2.P = false;
                    break;
                }
                break;
        }
    }
}
