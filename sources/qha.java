// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qha extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xia c;

    public /* synthetic */ qha(xia xiaVar, boolean z, byte b) {
        this.a = b;
        this.c = xiaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        xia xiaVar = this.c;
        switch (b) {
            case 0:
                xiaVar.m0.setVisibility(z ? 0 : 8);
                xiaVar.l0.setVisibility(z ? 8 : 0);
                xiaVar.J1 = null;
                if (!z && (arrayList2 = xiaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = xiaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    xiaVar.u0.E(false);
                }
                if (!z && (arrayList = xiaVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = xiaVar.n0;
                if (z && xiaVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                xiaVar.M1 = null;
                break;
        }
    }
}
