// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rqc extends AnimatorListenerAdapter {
    public final /* synthetic */ ec2 a;
    public final /* synthetic */ r12 b;
    public final /* synthetic */ sqc c;

    public rqc(sqc sqcVar, ec2 ec2Var, r12 r12Var) {
        this.c = sqcVar;
        this.a = ec2Var;
        this.b = r12Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        r12 r12Var = this.b;
        ArrayList arrayList = (ArrayList) r12Var.c;
        sqc sqcVar = this.c;
        arrayList.remove(sqcVar);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = sqcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
