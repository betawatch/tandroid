// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hj1 implements yxb {
    public final /* synthetic */ ij1 a;

    public hj1(ij1 ij1Var) {
        this.a = ij1Var;
    }

    @Override // yxb
    public final boolean a() {
        return this.a.K;
    }

    @Override // yxb
    public final ColorFilter b() {
        return cyb.p3;
    }

    @Override // yxb
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.z0 : cyb.U0(str);
    }

    @Override // yxb
    public final vha d() {
        return cyb.X;
    }

    @Override // yxb
    public final boolean e() {
        return goa.C0;
    }

    @Override // yxb
    public final int f(int i) {
        return i(i);
    }

    @Override // yxb
    public final boolean g() {
        return false;
    }

    @Override // yxb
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
            drawable2.setColorFilter(i(cyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(cyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        yxb yxbVar = ij1Var.r0;
        return yxbVar != null ? yxbVar.getDrawable(str) : cyb.P0(str);
    }

    @Override // yxb
    public final int i(int i) {
        ij1 ij1Var = this.a;
        SparseIntArray sparseIntArray = ij1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        yxb yxbVar = ij1Var.r0;
        return yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false);
    }

    @Override // yxb
    public final int k(int i) {
        return i(i);
    }

    @Override // yxb
    public final yxb h() {
        return this;
    }

    @Override // yxb
    public final void j(int i, int i2) {
    }
}
