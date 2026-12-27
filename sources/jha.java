// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jha extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ pia c;

    public /* synthetic */ jha(pia piaVar, boolean z, byte b) {
        this.a = b;
        this.c = piaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        pia piaVar = this.c;
        switch (b) {
            case 0:
                piaVar.m0.setVisibility(z ? 0 : 8);
                piaVar.l0.setVisibility(z ? 8 : 0);
                piaVar.J1 = null;
                if (!z && (arrayList2 = piaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = piaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    piaVar.u0.E(false);
                }
                if (!z && (arrayList = piaVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = piaVar.n0;
                if (z && piaVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                piaVar.M1 = null;
                break;
        }
    }
}
