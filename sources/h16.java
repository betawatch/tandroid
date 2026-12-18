// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h16 extends AnimatorListenerAdapter {
    public final /* synthetic */ jw8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ v21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hq9 e;
    public final /* synthetic */ i16 f;

    public h16(i16 i16Var, jw8 jw8Var, float f, v21 v21Var, boolean z, hq9 hq9Var) {
        this.f = i16Var;
        this.a = jw8Var;
        this.b = f;
        this.c = v21Var;
        this.d = z;
        this.e = hq9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        mq9 mq9Var;
        i16 i16Var = this.f;
        i16Var.x = null;
        tg8 tg8Var = new tg8(new jw8[]{this.a});
        nq9 nq9Var = i16Var.a;
        int currentColor = nq9Var.getCurrentColor();
        float f = this.b * 1.0f;
        tg8Var.c = currentColor;
        tg8Var.d = f;
        v21 v21Var = this.c;
        tg8Var.e = v21Var;
        v21Var.getClass();
        int currentColor2 = v21Var instanceof r21 ? -1 : nq9Var.getCurrentColor();
        sc8 painting = nq9Var.getPainting();
        boolean z = this.d;
        painting.c(tg8Var, currentColor2, z, null);
        if (z && (mq9Var = nq9Var.a) != null) {
            mq9Var.p0();
        }
        hq9 hq9Var = this.e;
        if (hq9Var != null) {
            hq9Var.run();
        }
    }
}
