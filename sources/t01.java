// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t01 extends ve4 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ v01 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t01(v01 v01Var, v01 v01Var2) {
        super(v01Var2);
        this.q = v01Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // ve4
    public final int g(float f, float f2) {
        s01 c;
        v01 v01Var = this.q;
        if (!v01Var.b) {
            return -1;
        }
        ArrayList<u01> tabs = v01Var.getTabs();
        if (tabs.isEmpty() || (c = v01Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        v01Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // ve4
    public final void h(ArrayList arrayList) {
        v01 v01Var = this.q;
        if (v01Var.b) {
            ArrayList<u01> tabs = v01Var.getTabs();
            if (tabs.isEmpty() || v01Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // ve4
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            v01 v01Var = this.q;
            ArrayList<u01> tabs = v01Var.getTabs();
            if (!tabs.isEmpty()) {
                u01 u01Var = tabs.get(0);
                if (i == 1) {
                    v01Var.b();
                    return true;
                }
                if (i == 2) {
                    v01Var.g(u01Var, new ap0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ve4
    public final void l(int i, v4 v4Var) {
        v01 v01Var = this.q;
        ArrayList<u01> tabs = v01Var.getTabs();
        u01 u01Var = tabs.isEmpty() ? null : tabs.get(0);
        s01 c = u01Var == null ? null : v01Var.c(u01Var);
        v4Var.i("android.widget.Button");
        v4Var.b(s4.e);
        Rect rect = this.p;
        if (c == null) {
            rect.set(0, 0, 1, 1);
            v4Var.h(rect);
            v4Var.j("");
            v4Var.p(false);
            return;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        v01Var.d(rectF, c2);
        String b = u01Var.b() != null ? u01Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? xo6.M0(2131747379, null) : y50.k(new StringBuilder(xo6.M0(2131747379, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? xo6.M0(2131751964, null) : y50.k(new StringBuilder(xo6.M0(2131751964, null)), ", ", b));
        }
    }
}
