// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bk1 implements f6c {
    public final /* synthetic */ ck1 a;

    public bk1(ck1 ck1Var) {
        this.a = ck1Var;
    }

    @Override // f6c
    public final boolean a() {
        return this.a.N;
    }

    @Override // f6c
    public final ColorFilter b() {
        return j6c.p3;
    }

    @Override // f6c
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : j6c.U0(str);
    }

    @Override // f6c
    public final vpa d() {
        return j6c.X;
    }

    @Override // f6c
    public final boolean e() {
        return hwa.C0;
    }

    @Override // f6c
    public final int f(int i) {
        return i(i);
    }

    @Override // f6c
    public final boolean g() {
        return false;
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        ck1 ck1Var = this.a;
        Drawable drawable = ck1Var.B0;
        Drawable drawable2 = ck1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return ck1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return ck1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return ck1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return ck1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(j6c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(j6c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        f6c f6cVar = ck1Var.u0;
        return f6cVar != null ? f6cVar.getDrawable(str) : j6c.P0(str);
    }

    @Override // f6c
    public final int i(int i) {
        ck1 ck1Var = this.a;
        SparseIntArray sparseIntArray = ck1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        f6c f6cVar = ck1Var.u0;
        return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
    }

    @Override // f6c
    public final int k(int i) {
        return i(i);
    }

    @Override // f6c
    public final f6c h() {
        return this;
    }

    @Override // f6c
    public final void j(int i, int i2) {
    }
}
