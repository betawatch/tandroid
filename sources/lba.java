// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lba extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ kba e;
    public final /* synthetic */ mba f;

    public lba(mba mbaVar, boolean z, kba kbaVar, boolean[] zArr, boolean z2, kba kbaVar2) {
        this.f = mbaVar;
        this.a = z;
        this.b = kbaVar;
        this.c = zArr;
        this.d = z2;
        this.e = kbaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kba kbaVar;
        mba mbaVar = this.f;
        tx5 tx5Var = mbaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        mbaVar.M = f;
        nm.a2(mbaVar.c, mbaVar.d, f, mbaVar.e);
        tx5Var.invalidate();
        if (!z) {
            mbaVar.w.setAlpha(mbaVar.M);
        }
        if (mbaVar.M < 0.5f && !z && (kbaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                kbaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                mbaVar.a.b = false;
                mbaVar.T.l0.invalidate();
            }
            ex7.e().k(ex7.m1, 4);
        }
        mbaVar.O = null;
        tx5Var.invalidate();
        kba kbaVar2 = this.e;
        if (kbaVar2 != null) {
            kbaVar2.run();
        }
    }
}
