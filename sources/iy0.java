// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class iy0 extends s84 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ ky0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy0(ky0 ky0Var, ky0 ky0Var2) {
        super(ky0Var2);
        this.q = ky0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // s84
    public final int g(float f, float f2) {
        hy0 c;
        ky0 ky0Var = this.q;
        if (!ky0Var.b) {
            return -1;
        }
        ArrayList<jy0> tabs = ky0Var.getTabs();
        if (tabs.isEmpty() || (c = ky0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        ky0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // s84
    public final void h(ArrayList arrayList) {
        ky0 ky0Var = this.q;
        if (ky0Var.b) {
            ArrayList<jy0> tabs = ky0Var.getTabs();
            if (tabs.isEmpty() || ky0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // s84
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            ky0 ky0Var = this.q;
            ArrayList<jy0> tabs = ky0Var.getTabs();
            if (!tabs.isEmpty()) {
                jy0 jy0Var = tabs.get(0);
                if (i == 1) {
                    ky0Var.b();
                    return true;
                }
                if (i == 2) {
                    ky0Var.g(jy0Var, new mm0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // s84
    public final void l(int i, v4 v4Var) {
        ky0 ky0Var = this.q;
        ArrayList<jy0> tabs = ky0Var.getTabs();
        jy0 jy0Var = tabs.isEmpty() ? null : tabs.get(0);
        hy0 c = jy0Var == null ? null : ky0Var.c(jy0Var);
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
        ky0Var.d(rectF, c2);
        String b = jy0Var.b() != null ? jy0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? ue6.M0(2131747531, null) : m00.k(new StringBuilder(ue6.M0(2131747531, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? ue6.M0(2131751998, null) : m00.k(new StringBuilder(ue6.M0(2131751998, null)), ", ", b));
        }
    }
}
