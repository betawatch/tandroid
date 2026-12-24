// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ej1 implements k0c {
    public final /* synthetic */ fj1 a;

    public ej1(fj1 fj1Var) {
        this.a = fj1Var;
    }

    @Override // k0c
    public final boolean a() {
        return this.a.K;
    }

    @Override // k0c
    public final ColorFilter b() {
        return p0c.p3;
    }

    @Override // k0c
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.z0 : p0c.V0(str);
    }

    @Override // k0c
    public final uja d() {
        return p0c.X;
    }

    @Override // k0c
    public final boolean e() {
        return hqa.B0;
    }

    @Override // k0c
    public final int f(int i) {
        return h(i);
    }

    @Override // k0c
    public final boolean g() {
        return false;
    }

    @Override // k0c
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
            drawable2.setColorFilter(h(p0c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(p0c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        k0c k0cVar = fj1Var.r0;
        return k0cVar != null ? k0cVar.getDrawable(str) : p0c.Q0(str);
    }

    @Override // k0c
    public final int h(int i) {
        fj1 fj1Var = this.a;
        SparseIntArray sparseIntArray = fj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        k0c k0cVar = fj1Var.r0;
        return k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false);
    }

    @Override // k0c
    public final int j(int i) {
        return h(i);
    }

    @Override // k0c
    public final void i(int i, int i2) {
    }
}
