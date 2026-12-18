// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bha extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ iia c;

    public /* synthetic */ bha(iia iiaVar, boolean z, byte b) {
        this.a = b;
        this.c = iiaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        iia iiaVar = this.c;
        switch (b) {
            case 0:
                iiaVar.m0.setVisibility(z ? 0 : 8);
                iiaVar.l0.setVisibility(z ? 8 : 0);
                iiaVar.J1 = null;
                if (!z && (arrayList2 = iiaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = iiaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    iiaVar.u0.E(false);
                }
                if (!z && (arrayList = iiaVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = iiaVar.n0;
                if (z && iiaVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                iiaVar.M1 = null;
                break;
        }
    }
}
