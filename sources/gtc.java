// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gtc extends AnimatorListenerAdapter {
    public final /* synthetic */ yc2 a;
    public final /* synthetic */ a77 b;
    public final /* synthetic */ htc c;

    public gtc(htc htcVar, yc2 yc2Var, a77 a77Var) {
        this.c = htcVar;
        this.a = yc2Var;
        this.b = a77Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        a77 a77Var = this.b;
        ArrayList arrayList = a77Var.a;
        htc htcVar = this.c;
        arrayList.remove(htcVar);
        a77Var.a();
        a77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = htcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
