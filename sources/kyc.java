// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kyc extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ ba7 b;
    public final /* synthetic */ lyc c;

    public kyc(lyc lycVar, yd2 yd2Var, ba7 ba7Var) {
        this.c = lycVar;
        this.a = yd2Var;
        this.b = ba7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        ba7 ba7Var = this.b;
        ArrayList arrayList = ba7Var.a;
        lyc lycVar = this.c;
        arrayList.remove(lycVar);
        ba7Var.a();
        ba7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = lycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
