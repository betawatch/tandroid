// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uy0 extends n94 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ wy0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy0(wy0 wy0Var, wy0 wy0Var2) {
        super(wy0Var2);
        this.q = wy0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // n94
    public final int g(float f, float f2) {
        ty0 c;
        wy0 wy0Var = this.q;
        if (!wy0Var.b) {
            return -1;
        }
        ArrayList<vy0> tabs = wy0Var.getTabs();
        if (tabs.isEmpty() || (c = wy0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        wy0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // n94
    public final void h(ArrayList arrayList) {
        wy0 wy0Var = this.q;
        if (wy0Var.b) {
            ArrayList<vy0> tabs = wy0Var.getTabs();
            if (tabs.isEmpty() || wy0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // n94
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            wy0 wy0Var = this.q;
            ArrayList<vy0> tabs = wy0Var.getTabs();
            if (!tabs.isEmpty()) {
                vy0 vy0Var = tabs.get(0);
                if (i == 1) {
                    wy0Var.b();
                    return true;
                }
                if (i == 2) {
                    wy0Var.g(vy0Var, new ym0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // n94
    public final void l(int i, v4 v4Var) {
        wy0 wy0Var = this.q;
        ArrayList<vy0> tabs = wy0Var.getTabs();
        vy0 vy0Var = tabs.isEmpty() ? null : tabs.get(0);
        ty0 c = vy0Var == null ? null : wy0Var.c(vy0Var);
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
        wy0Var.d(rectF, c2);
        String b = vy0Var.b() != null ? vy0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? of6.M0(2131747531, null) : z00.k(new StringBuilder(of6.M0(2131747531, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? of6.M0(2131751998, null) : z00.k(new StringBuilder(of6.M0(2131751998, null)), ", ", b));
        }
    }
}
