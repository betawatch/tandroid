// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jj1 implements ule {
    public final /* synthetic */ kj1 a;

    public jj1(kj1 kj1Var) {
        this.a = kj1Var;
    }

    @Override // ule
    public final boolean a() {
        return this.a.N;
    }

    @Override // ule
    public final ColorFilter b() {
        return yle.p3;
    }

    @Override // ule
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : yle.W0(str);
    }

    @Override // ule
    public final via d() {
        return yle.X;
    }

    @Override // ule
    public final boolean e() {
        return apa.B0;
    }

    @Override // ule
    public final int f(int i) {
        return h(i);
    }

    @Override // ule
    public final boolean g() {
        return false;
    }

    @Override // ule
    public final Drawable getDrawable(String str) {
        kj1 kj1Var = this.a;
        Drawable drawable = kj1Var.B0;
        Drawable drawable2 = kj1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return kj1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return kj1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return kj1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return kj1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(yle.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(yle.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        ule uleVar = kj1Var.u0;
        return uleVar != null ? uleVar.getDrawable(str) : yle.R0(str);
    }

    @Override // ule
    public final int h(int i) {
        kj1 kj1Var = this.a;
        SparseIntArray sparseIntArray = kj1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ule uleVar = kj1Var.u0;
        return uleVar != null ? uleVar.h(i) : yle.v0(null, i, false);
    }

    @Override // ule
    public final int j(int i) {
        return h(i);
    }

    @Override // ule
    public final void i(int i, int i2) {
    }
}
