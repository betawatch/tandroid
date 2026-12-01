// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ji1 implements atb {
    public final /* synthetic */ ki1 a;

    public ji1(ki1 ki1Var) {
        this.a = ki1Var;
    }

    @Override // atb
    public final boolean b() {
        return this.a.K;
    }

    @Override // atb
    public final void c(float f, float f2, int i, int i2) {
        etb.q(f, f2, i, i2);
    }

    @Override // atb
    public final ColorFilter d() {
        return etb.v3;
    }

    @Override // atb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : etb.T0(str);
    }

    @Override // atb
    public final boolean f() {
        return wja.D0;
    }

    @Override // atb
    public final int g(int i) {
        return i(i);
    }

    @Override // atb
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
            drawable2.setColorFilter(i(etb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(etb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        atb atbVar = ki1Var.r0;
        return atbVar != null ? atbVar.getDrawable(str) : etb.P0(str);
    }

    @Override // atb
    public final boolean h() {
        return false;
    }

    @Override // atb
    public final int i(int i) {
        ki1 ki1Var = this.a;
        SparseIntArray sparseIntArray = ki1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        atb atbVar = ki1Var.r0;
        return atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
    }

    @Override // atb
    public final int k(int i) {
        return i(i);
    }

    @Override // atb
    public final void j(int i, int i2) {
    }
}
