// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ s5a c;

    public /* synthetic */ r5a(s5a s5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s5aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s5a s5aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s5aVar.removeView((View) arrayList.get(i));
                }
                s5aVar.getClass();
                s5aVar.h.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                ((t5a) s5aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s5aVar.removeView((View) arrayList.get(i2));
                }
                s5aVar.h.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                ((t5a) s5aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
