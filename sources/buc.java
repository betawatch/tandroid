// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class buc extends AnimatorListenerAdapter {
    public final /* synthetic */ ld2 a;
    public final /* synthetic */ u77 b;
    public final /* synthetic */ cuc c;

    public buc(cuc cucVar, ld2 ld2Var, u77 u77Var) {
        this.c = cucVar;
        this.a = ld2Var;
        this.b = u77Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        u77 u77Var = this.b;
        ArrayList arrayList = u77Var.a;
        cuc cucVar = this.c;
        arrayList.remove(cucVar);
        u77Var.a();
        u77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cucVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
