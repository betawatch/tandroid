// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jbd extends AnimatorListenerAdapter {
    public final /* synthetic */ eg2 a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ kbd c;

    public jbd(kbd kbdVar, eg2 eg2Var, hh7 hh7Var) {
        this.c = kbdVar;
        this.a = eg2Var;
        this.b = hh7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        hh7 hh7Var = this.b;
        ArrayList arrayList = hh7Var.a;
        kbd kbdVar = this.c;
        arrayList.remove(kbdVar);
        hh7Var.a();
        hh7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = kbdVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
