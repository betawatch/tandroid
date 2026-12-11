// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ej1 implements ewb {
    public final /* synthetic */ fj1 a;

    public ej1(fj1 fj1Var) {
        this.a = fj1Var;
    }

    @Override // ewb
    public final boolean b() {
        return this.a.K;
    }

    @Override // ewb
    public final void c(float f, float f2, int i, int i2) {
        jwb.q(f, f2, i, i2);
    }

    @Override // ewb
    public final ColorFilter d() {
        return jwb.v3;
    }

    @Override // ewb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : jwb.U0(str);
    }

    @Override // ewb
    public final boolean f() {
        return uma.C0;
    }

    @Override // ewb
    public final int g(int i) {
        return j(i);
    }

    @Override // ewb
    public final Drawable getDrawable(String str) {
        fj1 fj1Var = this.a;
        Drawable drawable = fj1Var.y0;
        Drawable drawable2 = fj1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return fj1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return fj1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return fj1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return fj1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(j(jwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(j(jwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        ewb ewbVar = fj1Var.r0;
        return ewbVar != null ? ewbVar.getDrawable(str) : jwb.Q0(str);
    }

    @Override // ewb
    public final boolean h() {
        return false;
    }

    @Override // ewb
    public final int j(int i) {
        fj1 fj1Var = this.a;
        SparseIntArray sparseIntArray = fj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ewb ewbVar = fj1Var.r0;
        return ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false);
    }

    @Override // ewb
    public final int l(int i) {
        return j(i);
    }

    @Override // ewb
    public final ewb i() {
        return this;
    }

    @Override // ewb
    public final void k(int i, int i2) {
    }
}
