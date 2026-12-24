// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class v1d extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ gb7 b;
    public final /* synthetic */ w1d c;

    public v1d(w1d w1dVar, yd2 yd2Var, gb7 gb7Var) {
        this.c = w1dVar;
        this.a = yd2Var;
        this.b = gb7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        gb7 gb7Var = this.b;
        ArrayList arrayList = gb7Var.a;
        w1d w1dVar = this.c;
        arrayList.remove(w1dVar);
        gb7Var.a();
        gb7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = w1dVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
