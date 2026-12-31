// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class si1 implements wue {
    public final /* synthetic */ ti1 a;

    public si1(ti1 ti1Var) {
        this.a = ti1Var;
    }

    @Override // wue
    public final boolean a() {
        return this.a.N;
    }

    @Override // wue
    public final ColorFilter b() {
        return ave.p3;
    }

    @Override // wue
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : ave.W0(str);
    }

    @Override // wue
    public final oca d() {
        return ave.X;
    }

    @Override // wue
    public final boolean e() {
        return oia.B0;
    }

    @Override // wue
    public final int f(int i) {
        return h(i);
    }

    @Override // wue
    public final boolean g() {
        return false;
    }

    @Override // wue
    public final Drawable getDrawable(String str) {
        ti1 ti1Var = this.a;
        Drawable drawable = ti1Var.B0;
        Drawable drawable2 = ti1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return ti1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ti1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return ti1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ti1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(ave.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(ave.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        wue wueVar = ti1Var.u0;
        return wueVar != null ? wueVar.getDrawable(str) : ave.R0(str);
    }

    @Override // wue
    public final int h(int i) {
        ti1 ti1Var = this.a;
        SparseIntArray sparseIntArray = ti1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        wue wueVar = ti1Var.u0;
        return wueVar != null ? wueVar.h(i) : ave.v0(null, i, false);
    }

    @Override // wue
    public final int j(int i) {
        return h(i);
    }

    @Override // wue
    public final void i(int i, int i2) {
    }
}
