// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oyc extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ fa7 b;
    public final /* synthetic */ pyc c;

    public oyc(pyc pycVar, yd2 yd2Var, fa7 fa7Var) {
        this.c = pycVar;
        this.a = yd2Var;
        this.b = fa7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        fa7 fa7Var = this.b;
        ArrayList arrayList = fa7Var.a;
        pyc pycVar = this.c;
        arrayList.remove(pycVar);
        fa7Var.a();
        fa7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = pycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
