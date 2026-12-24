// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dcc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ scc c;

    public /* synthetic */ dcc(scc sccVar, boolean z, byte b) {
        this.a = b;
        this.c = sccVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        scc sccVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                sccVar.X0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = sccVar.getParentActivity();
                    i = ((e) sccVar).classGuid;
                    bm.k3(parentActivity, i);
                    sccVar.s0.setVisibility(8);
                    sccVar.V0(true);
                    break;
                } else {
                    sccVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    sccVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
