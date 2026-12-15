// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hj1 implements ayb {
    public final /* synthetic */ ij1 a;

    public hj1(ij1 ij1Var) {
        this.a = ij1Var;
    }

    @Override // ayb
    public final boolean a() {
        return this.a.K;
    }

    @Override // ayb
    public final ColorFilter b() {
        return eyb.p3;
    }

    @Override // ayb
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.z0 : eyb.U0(str);
    }

    @Override // ayb
    public final wha d() {
        return eyb.X;
    }

    @Override // ayb
    public final boolean e() {
        return hoa.C0;
    }

    @Override // ayb
    public final int f(int i) {
        return i(i);
    }

    @Override // ayb
    public final boolean g() {
        return false;
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        ij1 ij1Var = this.a;
        Drawable drawable = ij1Var.y0;
        Drawable drawable2 = ij1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return ij1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ij1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return ij1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ij1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(eyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(eyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        ayb aybVar = ij1Var.r0;
        return aybVar != null ? aybVar.getDrawable(str) : eyb.P0(str);
    }

    @Override // ayb
    public final int i(int i) {
        ij1 ij1Var = this.a;
        SparseIntArray sparseIntArray = ij1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ayb aybVar = ij1Var.r0;
        return aybVar != null ? aybVar.i(i) : eyb.v0(null, i, false);
    }

    @Override // ayb
    public final int k(int i) {
        return i(i);
    }

    @Override // ayb
    public final ayb h() {
        return this;
    }

    @Override // ayb
    public final void j(int i, int i2) {
    }
}
