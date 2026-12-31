// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j4a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q5a c;

    public /* synthetic */ j4a(q5a q5aVar, boolean z, byte b) {
        this.a = b;
        this.c = q5aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        q5a q5aVar = this.c;
        switch (b) {
            case 0:
                q5aVar.m0.setVisibility(z ? 0 : 8);
                q5aVar.l0.setVisibility(z ? 8 : 0);
                q5aVar.J1 = null;
                if (!z && (arrayList2 = q5aVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = q5aVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    q5aVar.u0.E(false);
                }
                if (!z && (arrayList = q5aVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = q5aVar.n0;
                if (z && q5aVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                q5aVar.M1 = null;
                break;
        }
    }
}
