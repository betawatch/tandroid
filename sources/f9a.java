// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ naa c;

    public /* synthetic */ f9a(naa naaVar, boolean z, byte b) {
        this.a = b;
        this.c = naaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        naa naaVar = this.c;
        switch (b) {
            case 0:
                naaVar.j0.setVisibility(z ? 0 : 8);
                naaVar.i0.setVisibility(z ? 8 : 0);
                naaVar.G1 = null;
                if (!z && (arrayList2 = naaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = naaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    naaVar.r0.E(false);
                }
                if (!z && (arrayList = naaVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = naaVar.k0;
                if (z && naaVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                naaVar.J1 = null;
                break;
        }
    }
}
