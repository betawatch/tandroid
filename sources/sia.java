// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sia extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ria b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ria e;
    public final /* synthetic */ tia f;

    public sia(tia tiaVar, boolean z, ria riaVar, boolean[] zArr, boolean z2, ria riaVar2) {
        this.f = tiaVar;
        this.a = z;
        this.b = riaVar;
        this.c = zArr;
        this.d = z2;
        this.e = riaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ria riaVar;
        tia tiaVar = this.f;
        ff6 ff6Var = tiaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        tiaVar.M = f;
        cn.a2(tiaVar.c, tiaVar.d, f, tiaVar.e);
        ff6Var.invalidate();
        if (!z) {
            tiaVar.w.setAlpha(tiaVar.M);
        }
        if (tiaVar.M < 0.5f && !z && (riaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                riaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                tiaVar.a.b = false;
                tiaVar.T.l0.invalidate();
            }
            v28.e().k(v28.m1, 4);
        }
        tiaVar.O = null;
        ff6Var.invalidate();
        ria riaVar2 = this.e;
        if (riaVar2 != null) {
            riaVar2.run();
        }
    }
}
