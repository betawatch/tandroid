// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class buc extends AnimatorListenerAdapter {
    public final /* synthetic */ md2 a;
    public final /* synthetic */ v77 b;
    public final /* synthetic */ cuc c;

    public buc(cuc cucVar, md2 md2Var, v77 v77Var) {
        this.c = cucVar;
        this.a = md2Var;
        this.b = v77Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        v77 v77Var = this.b;
        ArrayList arrayList = v77Var.a;
        cuc cucVar = this.c;
        arrayList.remove(cucVar);
        v77Var.a();
        v77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cucVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
