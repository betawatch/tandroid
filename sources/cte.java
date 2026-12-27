// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cte extends AnimatorListenerAdapter {
    public final /* synthetic */ vf2 a;
    public final /* synthetic */ jg7 b;
    public final /* synthetic */ dte c;

    public cte(dte dteVar, vf2 vf2Var, jg7 jg7Var) {
        this.c = dteVar;
        this.a = vf2Var;
        this.b = jg7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        jg7 jg7Var = this.b;
        ArrayList arrayList = jg7Var.a;
        dte dteVar = this.c;
        arrayList.remove(dteVar);
        jg7Var.a();
        jg7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = dteVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
