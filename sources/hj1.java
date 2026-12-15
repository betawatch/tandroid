// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hj1 implements cyb {
    public final /* synthetic */ ij1 a;

    public hj1(ij1 ij1Var) {
        this.a = ij1Var;
    }

    @Override // cyb
    public final boolean a() {
        return this.a.K;
    }

    @Override // cyb
    public final ColorFilter b() {
        return gyb.p3;
    }

    @Override // cyb
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.z0 : gyb.U0(str);
    }

    @Override // cyb
    public final yha d() {
        return gyb.X;
    }

    @Override // cyb
    public final boolean e() {
        return joa.C0;
    }

    @Override // cyb
    public final int f(int i) {
        return i(i);
    }

    @Override // cyb
    public final boolean g() {
        return false;
    }

    @Override // cyb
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
            drawable2.setColorFilter(i(gyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(gyb.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        cyb cybVar = ij1Var.r0;
        return cybVar != null ? cybVar.getDrawable(str) : gyb.P0(str);
    }

    @Override // cyb
    public final int i(int i) {
        ij1 ij1Var = this.a;
        SparseIntArray sparseIntArray = ij1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        cyb cybVar = ij1Var.r0;
        return cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false);
    }

    @Override // cyb
    public final int k(int i) {
        return i(i);
    }

    @Override // cyb
    public final cyb h() {
        return this;
    }

    @Override // cyb
    public final void j(int i, int i2) {
    }
}
