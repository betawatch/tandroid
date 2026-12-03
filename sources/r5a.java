// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ y6a c;

    public /* synthetic */ r5a(y6a y6aVar, boolean z, byte b) {
        this.a = b;
        this.c = y6aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        y6a y6aVar = this.c;
        switch (b) {
            case 0:
                y6aVar.j0.setVisibility(z ? 0 : 8);
                y6aVar.i0.setVisibility(z ? 8 : 0);
                y6aVar.G1 = null;
                if (!z && (arrayList2 = y6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = y6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    y6aVar.r0.E(false);
                }
                if (!z && (arrayList = y6aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = y6aVar.k0;
                if (z && y6aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                y6aVar.J1 = null;
                break;
        }
    }
}
