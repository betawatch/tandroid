// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class axf extends AnimatorListenerAdapter {
    public final /* synthetic */ hc2 a;
    public final /* synthetic */ e77 b;
    public final /* synthetic */ bxf c;

    public axf(bxf bxfVar, hc2 hc2Var, e77 e77Var) {
        this.c = bxfVar;
        this.a = hc2Var;
        this.b = e77Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        e77 e77Var = this.b;
        ArrayList arrayList = (ArrayList) e77Var.b;
        bxf bxfVar = this.c;
        arrayList.remove(bxfVar);
        e77Var.a();
        ((ViewGroup) e77Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = bxfVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
