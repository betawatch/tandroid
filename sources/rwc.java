// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rwc extends AnimatorListenerAdapter {
    public final /* synthetic */ vd2 a;
    public final /* synthetic */ q97 b;
    public final /* synthetic */ swc c;

    public rwc(swc swcVar, vd2 vd2Var, q97 q97Var) {
        this.c = swcVar;
        this.a = vd2Var;
        this.b = q97Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        q97 q97Var = this.b;
        ArrayList arrayList = q97Var.a;
        swc swcVar = this.c;
        arrayList.remove(swcVar);
        q97Var.a();
        q97Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = swcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
