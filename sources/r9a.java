// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ s9a c;

    public /* synthetic */ r9a(s9a s9aVar, ArrayList arrayList, byte b) {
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
                s9aVar.h.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                ((t9a) s9aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s9aVar.removeView((View) arrayList.get(i2));
                }
                s9aVar.h.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                ((t9a) s9aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
