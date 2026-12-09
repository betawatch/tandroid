// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gj1 implements iwb {
    public final /* synthetic */ hj1 a;

    public gj1(hj1 hj1Var) {
        this.a = hj1Var;
    }

    @Override // iwb
    public final boolean b() {
        return this.a.K;
    }

    @Override // iwb
    public final void c(float f, float f2, int i, int i2) {
        nwb.q(f, f2, i, i2);
    }

    @Override // iwb
    public final ColorFilter d() {
        return nwb.v3;
    }

    @Override // iwb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : nwb.U0(str);
    }

    @Override // iwb
    public final boolean f() {
        return bna.C0;
    }

    @Override // iwb
    public final int g(int i) {
        return j(i);
    }

    @Override // iwb
    public final Drawable getDrawable(String str) {
        hj1 hj1Var = this.a;
        Drawable drawable = hj1Var.y0;
        Drawable drawable2 = hj1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return hj1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return hj1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return hj1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return hj1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(j(nwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(j(nwb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        iwb iwbVar = hj1Var.r0;
        return iwbVar != null ? iwbVar.getDrawable(str) : nwb.Q0(str);
    }

    @Override // iwb
    public final boolean h() {
        return false;
    }

    @Override // iwb
    public final int j(int i) {
        hj1 hj1Var = this.a;
        SparseIntArray sparseIntArray = hj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        iwb iwbVar = hj1Var.r0;
        return iwbVar != null ? iwbVar.j(i) : nwb.x0(null, i, false);
    }

    @Override // iwb
    public final int l(int i) {
        return j(i);
    }

    @Override // iwb
    public final iwb i() {
        return this;
    }

    @Override // iwb
    public final void k(int i, int i2) {
    }
}
