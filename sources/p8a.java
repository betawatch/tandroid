// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ v9a c;

    public /* synthetic */ p8a(v9a v9aVar, boolean z, byte b) {
        this.a = b;
        this.c = v9aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        v9a v9aVar = this.c;
        switch (b) {
            case 0:
                v9aVar.m0.setVisibility(z ? 0 : 8);
                v9aVar.l0.setVisibility(z ? 8 : 0);
                v9aVar.J1 = null;
                if (!z && (arrayList2 = v9aVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = v9aVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    v9aVar.u0.E(false);
                }
                if (!z && (arrayList = v9aVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = v9aVar.n0;
                if (z && v9aVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                v9aVar.M1 = null;
                break;
        }
    }
}
