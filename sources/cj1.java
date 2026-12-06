// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cj1 implements nvb {
    public final /* synthetic */ dj1 a;

    public cj1(dj1 dj1Var) {
        this.a = dj1Var;
    }

    @Override // nvb
    public final boolean b() {
        return this.a.K;
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        svb.q(f, f2, i, i2);
    }

    @Override // nvb
    public final ColorFilter d() {
        return svb.v3;
    }

    @Override // nvb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : svb.U0(str);
    }

    @Override // nvb
    public final boolean f() {
        return fma.C0;
    }

    @Override // nvb
    public final int g(int i) {
        return j(i);
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        dj1 dj1Var = this.a;
        Drawable drawable = dj1Var.y0;
        Drawable drawable2 = dj1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return dj1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return dj1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return dj1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return dj1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(j(svb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(j(svb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        nvb nvbVar = dj1Var.r0;
        return nvbVar != null ? nvbVar.getDrawable(str) : svb.Q0(str);
    }

    @Override // nvb
    public final boolean h() {
        return false;
    }

    @Override // nvb
    public final int j(int i) {
        dj1 dj1Var = this.a;
        SparseIntArray sparseIntArray = dj1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        nvb nvbVar = dj1Var.r0;
        return nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
    }

    @Override // nvb
    public final int l(int i) {
        return j(i);
    }

    @Override // nvb
    public final nvb i() {
        return this;
    }

    @Override // nvb
    public final void k(int i, int i2) {
    }
}
