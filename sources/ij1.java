// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ij1 implements wie {
    public final /* synthetic */ jj1 a;

    public ij1(jj1 jj1Var) {
        this.a = jj1Var;
    }

    @Override // wie
    public final boolean a() {
        return this.a.N;
    }

    @Override // wie
    public final ColorFilter b() {
        return aje.p3;
    }

    @Override // wie
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : aje.W0(str);
    }

    @Override // wie
    public final bha d() {
        return aje.X;
    }

    @Override // wie
    public final boolean e() {
        return fna.B0;
    }

    @Override // wie
    public final int f(int i) {
        return h(i);
    }

    @Override // wie
    public final boolean g() {
        return false;
    }

    @Override // wie
    public final Drawable getDrawable(String str) {
        jj1 jj1Var = this.a;
        Drawable drawable = jj1Var.B0;
        Drawable drawable2 = jj1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return jj1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return jj1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return jj1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return jj1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(aje.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(aje.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        wie wieVar = jj1Var.u0;
        return wieVar != null ? wieVar.getDrawable(str) : aje.R0(str);
    }

    @Override // wie
    public final int h(int i) {
        jj1 jj1Var = this.a;
        SparseIntArray sparseIntArray = jj1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        wie wieVar = jj1Var.u0;
        return wieVar != null ? wieVar.h(i) : aje.v0(null, i, false);
    }

    @Override // wie
    public final int j(int i) {
        return h(i);
    }

    @Override // wie
    public final void i(int i, int i2) {
    }
}
