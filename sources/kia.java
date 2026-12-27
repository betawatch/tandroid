// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kia extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ jia b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jia e;
    public final /* synthetic */ lia f;

    public kia(lia liaVar, boolean z, jia jiaVar, boolean[] zArr, boolean z2, jia jiaVar2) {
        this.f = liaVar;
        this.a = z;
        this.b = jiaVar;
        this.c = zArr;
        this.d = z2;
        this.e = jiaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jia jiaVar;
        lia liaVar = this.f;
        ye6 ye6Var = liaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        liaVar.M = f;
        an.a2(liaVar.c, liaVar.d, f, liaVar.e);
        ye6Var.invalidate();
        if (!z) {
            liaVar.w.setAlpha(liaVar.M);
        }
        if (liaVar.M < 0.5f && !z && (jiaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                jiaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                liaVar.a.b = false;
                liaVar.T.l0.invalidate();
            }
            q28.e().k(q28.m1, 4);
        }
        liaVar.O = null;
        ye6Var.invalidate();
        jia jiaVar2 = this.e;
        if (jiaVar2 != null) {
            jiaVar2.run();
        }
    }
}
