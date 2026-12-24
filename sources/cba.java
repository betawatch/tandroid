// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cba extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jca c;

    public /* synthetic */ cba(jca jcaVar, boolean z, byte b) {
        this.a = b;
        this.c = jcaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        jca jcaVar = this.c;
        switch (b) {
            case 0:
                jcaVar.j0.setVisibility(z ? 0 : 8);
                jcaVar.i0.setVisibility(z ? 8 : 0);
                jcaVar.G1 = null;
                if (!z && (arrayList2 = jcaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = jcaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    jcaVar.r0.E(false);
                }
                if (!z && (arrayList = jcaVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = jcaVar.k0;
                if (z && jcaVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                jcaVar.J1 = null;
                break;
        }
    }
}
