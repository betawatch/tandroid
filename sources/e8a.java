// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m9a c;

    public /* synthetic */ e8a(m9a m9aVar, boolean z, byte b) {
        this.a = b;
        this.c = m9aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        m9a m9aVar = this.c;
        switch (b) {
            case 0:
                m9aVar.j0.setVisibility(z ? 0 : 8);
                m9aVar.i0.setVisibility(z ? 8 : 0);
                m9aVar.G1 = null;
                if (!z && (arrayList2 = m9aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = m9aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    m9aVar.r0.E(false);
                }
                if (!z && (arrayList = m9aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = m9aVar.k0;
                if (z && m9aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                m9aVar.J1 = null;
                break;
        }
    }
}
