// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ sg4 a;

    public qg4(sg4 sg4Var) {
        this.a = sg4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sg4 sg4Var = this.a;
        q19 q19Var = sg4Var.n;
        TextView textView = sg4Var.h;
        md9 md9Var = sg4Var.f;
        if (sg4Var.x) {
            md9Var.setVisibility(4);
            textView.setVisibility(4);
            q19Var.setVisibility(0);
        } else {
            if (sg4Var.w) {
                md9Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            q19Var.setVisibility(8);
        }
    }
}
