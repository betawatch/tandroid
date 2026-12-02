// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i6a c;

    public /* synthetic */ b5a(i6a i6aVar, boolean z, byte b) {
        this.a = b;
        this.c = i6aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        i6a i6aVar = this.c;
        switch (b) {
            case 0:
                i6aVar.j0.setVisibility(z ? 0 : 8);
                i6aVar.i0.setVisibility(z ? 8 : 0);
                i6aVar.G1 = null;
                if (!z && (arrayList2 = i6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = i6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    i6aVar.r0.E(false);
                }
                if (!z && (arrayList = i6aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = i6aVar.k0;
                if (z && i6aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                i6aVar.J1 = null;
                break;
        }
    }
}
