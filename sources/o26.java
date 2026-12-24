// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o26 extends AnimatorListenerAdapter {
    public final /* synthetic */ wx8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ v31 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zr9 e;
    public final /* synthetic */ p26 f;

    public o26(p26 p26Var, wx8 wx8Var, float f, v31 v31Var, boolean z, zr9 zr9Var) {
        this.f = p26Var;
        this.a = wx8Var;
        this.b = f;
        this.c = v31Var;
        this.d = z;
        this.e = zr9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        es9 es9Var;
        p26 p26Var = this.f;
        p26Var.x = null;
        fi8 fi8Var = new fi8(new wx8[]{this.a});
        fs9 fs9Var = p26Var.a;
        int currentColor = fs9Var.getCurrentColor();
        float f = this.b * 1.0f;
        fi8Var.c = currentColor;
        fi8Var.d = f;
        v31 v31Var = this.c;
        fi8Var.e = v31Var;
        v31Var.getClass();
        int currentColor2 = v31Var instanceof r31 ? -1 : fs9Var.getCurrentColor();
        he8 painting = fs9Var.getPainting();
        boolean z = this.d;
        painting.c(fi8Var, currentColor2, z, null);
        if (z && (es9Var = fs9Var.a) != null) {
            es9Var.j0();
        }
        zr9 zr9Var = this.e;
        if (zr9Var != null) {
            zr9Var.run();
        }
    }
}
