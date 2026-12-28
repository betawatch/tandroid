// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dlf extends AnimatorListenerAdapter {
    public final /* synthetic */ od2 a;
    public final /* synthetic */ z97 b;
    public final /* synthetic */ elf c;

    public dlf(elf elfVar, od2 od2Var, z97 z97Var) {
        this.c = elfVar;
        this.a = od2Var;
        this.b = z97Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        z97 z97Var = this.b;
        ArrayList arrayList = (ArrayList) z97Var.c;
        elf elfVar = this.c;
        arrayList.remove(elfVar);
        z97Var.a();
        ((ViewGroup) z97Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = elfVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
