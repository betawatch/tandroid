// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz2 implements ur4, st7 {
    public final /* synthetic */ xz2 a;

    public /* synthetic */ sz2(xz2 xz2Var) {
        this.a = xz2Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        WindowInsets g = t5dVar.g();
        xz2 xz2Var = this.a;
        xz2Var.r0(g);
        xz2Var.T1.a(t5dVar.a.f(8).d > 0, true);
        return t5d.b;
    }

    @Override // ur4
    public final void a(int i) {
        int min = Math.min(i, hm.L(144.0f));
        if (i > 0) {
            min -= hm.L(8.0f);
        }
        xz2 xz2Var = this.a;
        if (xz2Var.g2 != min) {
            xz2Var.g2 = min;
            xz2Var.S1.a(min);
            xz2Var.c2.postOnAnimation(new rd2(xz2Var, (byte) 20));
        }
    }
}
