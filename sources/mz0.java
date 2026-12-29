// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mz0 extends ab4 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ oz0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz0(oz0 oz0Var, oz0 oz0Var2) {
        super(oz0Var2);
        this.q = oz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // ab4
    public final int g(float f, float f2) {
        lz0 c;
        oz0 oz0Var = this.q;
        if (!oz0Var.b) {
            return -1;
        }
        ArrayList<nz0> tabs = oz0Var.getTabs();
        if (tabs.isEmpty() || (c = oz0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        oz0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // ab4
    public final void h(ArrayList arrayList) {
        oz0 oz0Var = this.q;
        if (oz0Var.b) {
            ArrayList<nz0> tabs = oz0Var.getTabs();
            if (tabs.isEmpty() || oz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // ab4
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            oz0 oz0Var = this.q;
            ArrayList<nz0> tabs = oz0Var.getTabs();
            if (!tabs.isEmpty()) {
                nz0 nz0Var = tabs.get(0);
                if (i == 1) {
                    oz0Var.b();
                    return true;
                }
                byte b = 2;
                if (i == 2) {
                    oz0Var.g(nz0Var, new ao0(b));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ab4
    public final void l(int i, v4 v4Var) {
        oz0 oz0Var = this.q;
        ArrayList<nz0> tabs = oz0Var.getTabs();
        nz0 nz0Var = tabs.isEmpty() ? null : tabs.get(0);
        lz0 c = nz0Var == null ? null : oz0Var.c(nz0Var);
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
        oz0Var.d(rectF, c2);
        String b = nz0Var.b() != null ? nz0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? fj6.M0(2131747349, null) : h50.k(new StringBuilder(fj6.M0(2131747349, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? fj6.M0(2131751964, null) : h50.k(new StringBuilder(fj6.M0(2131751964, null)), ", ", b));
        }
    }
}
