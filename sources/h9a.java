// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ paa c;

    public /* synthetic */ h9a(paa paaVar, boolean z, byte b) {
        this.a = b;
        this.c = paaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        paa paaVar = this.c;
        switch (b) {
            case 0:
                paaVar.j0.setVisibility(z ? 0 : 8);
                paaVar.i0.setVisibility(z ? 8 : 0);
                paaVar.G1 = null;
                if (!z && (arrayList2 = paaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = paaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    paaVar.r0.E(false);
                }
                if (!z && (arrayList = paaVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = paaVar.k0;
                if (z && paaVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                paaVar.J1 = null;
                break;
        }
    }
}
