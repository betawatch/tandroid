// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class myc extends AnimatorListenerAdapter {
    public final /* synthetic */ yd2 a;
    public final /* synthetic */ ca7 b;
    public final /* synthetic */ nyc c;

    public myc(nyc nycVar, yd2 yd2Var, ca7 ca7Var) {
        this.c = nycVar;
        this.a = yd2Var;
        this.b = ca7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        ca7 ca7Var = this.b;
        ArrayList arrayList = ca7Var.a;
        nyc nycVar = this.c;
        arrayList.remove(nycVar);
        ca7Var.a();
        ca7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = nycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
