// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
