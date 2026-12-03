// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x6a c;

    public /* synthetic */ q5a(x6a x6aVar, boolean z, byte b) {
        this.a = b;
        this.c = x6aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        x6a x6aVar = this.c;
        switch (b) {
            case 0:
                x6aVar.j0.setVisibility(z ? 0 : 8);
                x6aVar.i0.setVisibility(z ? 8 : 0);
                x6aVar.G1 = null;
                if (!z && (arrayList2 = x6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = x6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    x6aVar.r0.E(false);
                }
                if (!z && (arrayList = x6aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = x6aVar.k0;
                if (z && x6aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                x6aVar.J1 = null;
                break;
        }
    }
}
