// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ria extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xja c;

    public /* synthetic */ ria(xja xjaVar, boolean z, byte b) {
        this.a = b;
        this.c = xjaVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        xja xjaVar = this.c;
        switch (b) {
            case 0:
                xjaVar.m0.setVisibility(z ? 0 : 8);
                xjaVar.l0.setVisibility(z ? 8 : 0);
                xjaVar.J1 = null;
                if (!z && (arrayList2 = xjaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = xjaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    xjaVar.u0.E(false);
                }
                if (!z && (arrayList = xjaVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = xjaVar.n0;
                if (z && xjaVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                xjaVar.M1 = null;
                break;
        }
    }
}
