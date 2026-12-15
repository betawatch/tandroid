// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class byc extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ y97 b;
    public final /* synthetic */ cyc c;

    public byc(cyc cycVar, yd2 yd2Var, y97 y97Var) {
        this.c = cycVar;
        this.a = yd2Var;
        this.b = y97Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        y97 y97Var = this.b;
        ArrayList arrayList = y97Var.a;
        cyc cycVar = this.c;
        arrayList.remove(cycVar);
        y97Var.a();
        y97Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
