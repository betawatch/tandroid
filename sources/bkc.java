// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bkc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qkc c;

    public /* synthetic */ bkc(qkc qkcVar, boolean z, byte b) {
        this.a = b;
        this.c = qkcVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        qkc qkcVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qkcVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = qkcVar.getParentActivity();
                    i = ((e) qkcVar).classGuid;
                    cn.k3(parentActivity, i);
                    qkcVar.v0.setVisibility(8);
                    qkcVar.c1(true);
                    break;
                } else {
                    qkcVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    qkcVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
