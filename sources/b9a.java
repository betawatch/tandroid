// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jaa c;

    public /* synthetic */ b9a(jaa jaaVar, boolean z, byte b) {
        this.a = b;
        this.c = jaaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        jaa jaaVar = this.c;
        switch (b) {
            case 0:
                jaaVar.j0.setVisibility(z ? 0 : 8);
                jaaVar.i0.setVisibility(z ? 8 : 0);
                jaaVar.G1 = null;
                if (!z && (arrayList2 = jaaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = jaaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    jaaVar.r0.E(false);
                }
                if (!z && (arrayList = jaaVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = jaaVar.k0;
                if (z && jaaVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                jaaVar.J1 = null;
                break;
        }
    }
}
