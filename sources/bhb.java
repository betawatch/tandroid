// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class bhb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ s9a c;

    public /* synthetic */ bhb(s9a s9aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s9aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s9a s9aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s9aVar.removeView((View) arrayList.get(i));
                }
                s9aVar.getClass();
                chb chbVar = (chb) s9aVar.n;
                s9aVar.h.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                chbVar.b.setAllowDrawCursor(true);
                rgb rgbVar = chbVar.h;
                if (rgbVar != null) {
                    rgbVar.run();
                }
                if (chbVar.M) {
                    chbVar.fullScroll(rt7.N1);
                    chbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s9aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = s9aVar.h;
                chb chbVar2 = (chb) s9aVar.n;
                arrayList2.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                chbVar2.b.setAllowDrawCursor(true);
                rgb rgbVar2 = chbVar2.h;
                if (rgbVar2 != null) {
                    rgbVar2.run();
                }
                if (chbVar2.M) {
                    chbVar2.fullScroll(rt7.N1);
                    chbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
