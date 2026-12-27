// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tk1 implements krd {
    public final /* synthetic */ uk1 a;

    public tk1(uk1 uk1Var) {
        this.a = uk1Var;
    }

    @Override // krd
    public final boolean a() {
        return this.a.N;
    }

    @Override // krd
    public final ColorFilter b() {
        return ord.p3;
    }

    @Override // krd
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : ord.W0(str);
    }

    @Override // krd
    public final era d() {
        return ord.X;
    }

    @Override // krd
    public final boolean e() {
        return pxa.B0;
    }

    @Override // krd
    public final int f(int i) {
        return h(i);
    }

    @Override // krd
    public final boolean g() {
        return false;
    }

    @Override // krd
    public final Drawable getDrawable(String str) {
        uk1 uk1Var = this.a;
        Drawable drawable = uk1Var.B0;
        Drawable drawable2 = uk1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return uk1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return uk1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return uk1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return uk1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(ord.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(ord.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        krd krdVar = uk1Var.u0;
        return krdVar != null ? krdVar.getDrawable(str) : ord.R0(str);
    }

    @Override // krd
    public final int h(int i) {
        uk1 uk1Var = this.a;
        SparseIntArray sparseIntArray = uk1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        krd krdVar = uk1Var.u0;
        return krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
    }

    @Override // krd
    public final int j(int i) {
        return h(i);
    }

    @Override // krd
    public final void i(int i, int i2) {
    }
}
