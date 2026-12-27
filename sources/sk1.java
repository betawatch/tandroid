// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sk1 implements bqd {
    public final /* synthetic */ tk1 a;

    public sk1(tk1 tk1Var) {
        this.a = tk1Var;
    }

    @Override // bqd
    public final boolean a() {
        return this.a.N;
    }

    @Override // bqd
    public final ColorFilter b() {
        return fqd.p3;
    }

    @Override // bqd
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : fqd.W0(str);
    }

    @Override // bqd
    public final fqa d() {
        return fqd.X;
    }

    @Override // bqd
    public final boolean e() {
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        return h(i);
    }

    @Override // bqd
    public final boolean g() {
        return false;
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        tk1 tk1Var = this.a;
        Drawable drawable = tk1Var.B0;
        Drawable drawable2 = tk1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return tk1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return tk1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return tk1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return tk1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(fqd.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(fqd.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        bqd bqdVar = tk1Var.u0;
        return bqdVar != null ? bqdVar.getDrawable(str) : fqd.R0(str);
    }

    @Override // bqd
    public final int h(int i) {
        tk1 tk1Var = this.a;
        SparseIntArray sparseIntArray = tk1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        bqd bqdVar = tk1Var.u0;
        return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
    }

    @Override // bqd
    public final int j(int i) {
        return h(i);
    }

    @Override // bqd
    public final void i(int i, int i2) {
    }
}
