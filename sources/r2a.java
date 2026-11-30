// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ y3a c;

    public /* synthetic */ r2a(y3a y3aVar, boolean z, byte b) {
        this.a = b;
        this.c = y3aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        y3a y3aVar = this.c;
        switch (b) {
            case 0:
                y3aVar.j0.setVisibility(z ? 0 : 8);
                y3aVar.i0.setVisibility(z ? 8 : 0);
                y3aVar.G1 = null;
                if (!z && (arrayList2 = y3aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = y3aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    y3aVar.r0.E(false);
                }
                if (!z && (arrayList = y3aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = y3aVar.k0;
                if (z && y3aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                y3aVar.J1 = null;
                break;
        }
    }
}
