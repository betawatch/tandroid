// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ h6a c;

    public /* synthetic */ a5a(h6a h6aVar, boolean z, byte b) {
        this.a = b;
        this.c = h6aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        h6a h6aVar = this.c;
        switch (b) {
            case 0:
                h6aVar.j0.setVisibility(z ? 0 : 8);
                h6aVar.i0.setVisibility(z ? 8 : 0);
                h6aVar.G1 = null;
                if (!z && (arrayList2 = h6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = h6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    h6aVar.r0.E(false);
                }
                if (!z && (arrayList = h6aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = h6aVar.k0;
                if (z && h6aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                h6aVar.J1 = null;
                break;
        }
    }
}
