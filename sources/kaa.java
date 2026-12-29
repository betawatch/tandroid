// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qba c;

    public /* synthetic */ kaa(qba qbaVar, boolean z, byte b) {
        this.a = b;
        this.c = qbaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        qba qbaVar = this.c;
        switch (b) {
            case 0:
                qbaVar.m0.setVisibility(z ? 0 : 8);
                qbaVar.l0.setVisibility(z ? 8 : 0);
                qbaVar.J1 = null;
                if (!z && (arrayList2 = qbaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = qbaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    qbaVar.u0.E(false);
                }
                if (!z && (arrayList = qbaVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = qbaVar.n0;
                if (z && qbaVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                qbaVar.M1 = null;
                break;
        }
    }
}
