// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qvc extends AnimatorListenerAdapter {
    public final /* synthetic */ ld2 a;
    public final /* synthetic */ f87 b;
    public final /* synthetic */ rvc c;

    public qvc(rvc rvcVar, ld2 ld2Var, f87 f87Var) {
        this.c = rvcVar;
        this.a = ld2Var;
        this.b = f87Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        f87 f87Var = this.b;
        ArrayList arrayList = f87Var.a;
        rvc rvcVar = this.c;
        arrayList.remove(rvcVar);
        f87Var.a();
        f87Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = rvcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
