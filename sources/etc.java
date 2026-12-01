// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class etc extends AnimatorListenerAdapter {
    public final /* synthetic */ yc2 a;
    public final /* synthetic */ b77 b;
    public final /* synthetic */ ftc c;

    public etc(ftc ftcVar, yc2 yc2Var, b77 b77Var) {
        this.c = ftcVar;
        this.a = yc2Var;
        this.b = b77Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        b77 b77Var = this.b;
        ArrayList arrayList = b77Var.a;
        ftc ftcVar = this.c;
        arrayList.remove(ftcVar);
        b77Var.a();
        b77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = ftcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
