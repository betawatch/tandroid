// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dia extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cia b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ cia e;
    public final /* synthetic */ eia f;

    public dia(eia eiaVar, boolean z, cia ciaVar, boolean[] zArr, boolean z2, cia ciaVar2) {
        this.f = eiaVar;
        this.a = z;
        this.b = ciaVar;
        this.c = zArr;
        this.d = z2;
        this.e = ciaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cia ciaVar;
        eia eiaVar = this.f;
        la6 la6Var = eiaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        eiaVar.M = f;
        cm.Z1(eiaVar.c, eiaVar.d, f, eiaVar.e);
        la6Var.invalidate();
        if (!z) {
            eiaVar.w.setAlpha(eiaVar.M);
        }
        if (eiaVar.M < 0.5f && !z && (ciaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                ciaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                eiaVar.a.b = false;
                eiaVar.T.l0.invalidate();
            }
            v18.e().k(v18.m1, 4);
        }
        eiaVar.O = null;
        la6Var.invalidate();
        cia ciaVar2 = this.e;
        if (ciaVar2 != null) {
            ciaVar2.run();
        }
    }
}
