// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r8a c;

    public /* synthetic */ k7a(r8a r8aVar, boolean z, byte b) {
        this.a = b;
        this.c = r8aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        r8a r8aVar = this.c;
        switch (b) {
            case 0:
                r8aVar.j0.setVisibility(z ? 0 : 8);
                r8aVar.i0.setVisibility(z ? 8 : 0);
                r8aVar.G1 = null;
                if (!z && (arrayList2 = r8aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = r8aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    r8aVar.r0.E(false);
                }
                if (!z && (arrayList = r8aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = r8aVar.k0;
                if (z && r8aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                r8aVar.J1 = null;
                break;
        }
    }
}
