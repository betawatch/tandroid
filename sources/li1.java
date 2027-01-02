// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class li1 implements ave {
    public final /* synthetic */ mi1 a;

    public li1(mi1 mi1Var) {
        this.a = mi1Var;
    }

    @Override // ave
    public final boolean a() {
        return this.a.N;
    }

    @Override // ave
    public final ColorFilter b() {
        return eve.p3;
    }

    @Override // ave
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : eve.W0(str);
    }

    @Override // ave
    public final b8a d() {
        return eve.X;
    }

    @Override // ave
    public final boolean e() {
        return yda.B0;
    }

    @Override // ave
    public final int f(int i) {
        return h(i);
    }

    @Override // ave
    public final boolean g() {
        return false;
    }

    @Override // ave
    public final Drawable getDrawable(String str) {
        mi1 mi1Var = this.a;
        Drawable drawable = mi1Var.B0;
        Drawable drawable2 = mi1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return mi1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return mi1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return mi1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return mi1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(eve.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(eve.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        ave aveVar = mi1Var.u0;
        return aveVar != null ? aveVar.getDrawable(str) : eve.R0(str);
    }

    @Override // ave
    public final int h(int i) {
        mi1 mi1Var = this.a;
        SparseIntArray sparseIntArray = mi1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        ave aveVar = mi1Var.u0;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    @Override // ave
    public final int j(int i) {
        return h(i);
    }

    @Override // ave
    public final void i(int i, int i2) {
    }
}
