// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bsc extends AnimatorListenerAdapter {
    public final /* synthetic */ fc2 a;
    public final /* synthetic */ r12 b;
    public final /* synthetic */ csc c;

    public bsc(csc cscVar, fc2 fc2Var, r12 r12Var) {
        this.c = cscVar;
        this.a = fc2Var;
        this.b = r12Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        r12 r12Var = this.b;
        ArrayList arrayList = (ArrayList) r12Var.c;
        csc cscVar = this.c;
        arrayList.remove(cscVar);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cscVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
