// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hj1 implements rxb {
    public final /* synthetic */ ij1 a;

    public hj1(ij1 ij1Var) {
        this.a = ij1Var;
    }

    @Override // rxb
    public final boolean a() {
        return this.a.K;
    }

    @Override // rxb
    public final ColorFilter b() {
        return vxb.p3;
    }

    @Override // rxb
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.z0 : vxb.U0(str);
    }

    @Override // rxb
    public final sha d() {
        return vxb.X;
    }

    @Override // rxb
    public final boolean e() {
        return doa.C0;
    }

    @Override // rxb
    public final int f(int i) {
        return i(i);
    }

    @Override // rxb
    public final boolean g() {
        return false;
    }

    @Override // rxb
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
            drawable2.setColorFilter(i(vxb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(vxb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        rxb rxbVar = ij1Var.r0;
        return rxbVar != null ? rxbVar.getDrawable(str) : vxb.P0(str);
    }

    @Override // rxb
    public final int i(int i) {
        ij1 ij1Var = this.a;
        SparseIntArray sparseIntArray = ij1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        rxb rxbVar = ij1Var.r0;
        return rxbVar != null ? rxbVar.i(i) : vxb.v0(null, i, false);
    }

    @Override // rxb
    public final int k(int i) {
        return i(i);
    }

    @Override // rxb
    public final rxb h() {
        return this;
    }

    @Override // rxb
    public final void j(int i, int i2) {
    }
}
