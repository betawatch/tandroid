// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iwc extends AnimatorListenerAdapter {
    public final /* synthetic */ td2 a;
    public final /* synthetic */ d97 b;
    public final /* synthetic */ jwc c;

    public iwc(jwc jwcVar, td2 td2Var, d97 d97Var) {
        this.c = jwcVar;
        this.a = td2Var;
        this.b = d97Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        d97 d97Var = this.b;
        ArrayList arrayList = d97Var.a;
        jwc jwcVar = this.c;
        arrayList.remove(jwcVar);
        d97Var.a();
        d97Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = jwcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
