// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jia extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ pja c;

    public /* synthetic */ jia(pja pjaVar, boolean z, byte b) {
        this.a = b;
        this.c = pjaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        pja pjaVar = this.c;
        switch (b) {
            case 0:
                pjaVar.m0.setVisibility(z ? 0 : 8);
                pjaVar.l0.setVisibility(z ? 8 : 0);
                pjaVar.J1 = null;
                if (!z && (arrayList2 = pjaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = pjaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    pjaVar.u0.E(false);
                }
                if (!z && (arrayList = pjaVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = pjaVar.n0;
                if (z && pjaVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                pjaVar.M1 = null;
                break;
        }
    }
}
