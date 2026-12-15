// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ maa c;

    public /* synthetic */ e9a(maa maaVar, boolean z, byte b) {
        this.a = b;
        this.c = maaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        maa maaVar = this.c;
        switch (b) {
            case 0:
                maaVar.j0.setVisibility(z ? 0 : 8);
                maaVar.i0.setVisibility(z ? 8 : 0);
                maaVar.G1 = null;
                if (!z && (arrayList2 = maaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = maaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    maaVar.r0.E(false);
                }
                if (!z && (arrayList = maaVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = maaVar.k0;
                if (z && maaVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                maaVar.J1 = null;
                break;
        }
    }
}
