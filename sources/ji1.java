// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ji1 implements ysb {
    public final /* synthetic */ ki1 a;

    public ji1(ki1 ki1Var) {
        this.a = ki1Var;
    }

    @Override // ysb
    public final boolean b() {
        return this.a.K;
    }

    @Override // ysb
    public final void c(float f, float f2, int i, int i2) {
        ctb.q(f, f2, i, i2);
    }

    @Override // ysb
    public final ColorFilter d() {
        return ctb.v3;
    }

    @Override // ysb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : ctb.T0(str);
    }

    @Override // ysb
    public final boolean f() {
        return vja.D0;
    }

    @Override // ysb
    public final int g(int i) {
        return i(i);
    }

    @Override // ysb
    public final Drawable getDrawable(String str) {
        ki1 ki1Var = this.a;
        Drawable drawable = ki1Var.y0;
        Drawable drawable2 = ki1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return ki1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ki1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return ki1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ki1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(ctb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(ctb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        ysb ysbVar = ki1Var.r0;
        return ysbVar != null ? ysbVar.getDrawable(str) : ctb.P0(str);
    }

    @Override // ysb
    public final boolean h() {
        return false;
    }

    @Override // ysb
    public final int i(int i) {
        ki1 ki1Var = this.a;
        SparseIntArray sparseIntArray = ki1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ysb ysbVar = ki1Var.r0;
        return ysbVar != null ? ysbVar.i(i) : ctb.w0(null, i, false);
    }

    @Override // ysb
    public final int k(int i) {
        return i(i);
    }

    @Override // ysb
    public final void j(int i, int i2) {
    }
}
