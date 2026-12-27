// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class que extends AnimatorListenerAdapter {
    public final /* synthetic */ wf2 a;
    public final /* synthetic */ xg7 b;
    public final /* synthetic */ rue c;

    public que(rue rueVar, wf2 wf2Var, xg7 xg7Var) {
        this.c = rueVar;
        this.a = wf2Var;
        this.b = xg7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        xg7 xg7Var = this.b;
        ArrayList arrayList = xg7Var.a;
        rue rueVar = this.c;
        arrayList.remove(rueVar);
        xg7Var.a();
        xg7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = rueVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
