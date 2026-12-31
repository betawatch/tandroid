// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bz0 extends z84 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ dz0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz0(dz0 dz0Var, dz0 dz0Var2) {
        super(dz0Var2);
        this.q = dz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // z84
    public final int g(float f, float f2) {
        az0 c;
        dz0 dz0Var = this.q;
        if (!dz0Var.b) {
            return -1;
        }
        ArrayList<cz0> tabs = dz0Var.getTabs();
        if (tabs.isEmpty() || (c = dz0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        dz0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // z84
    public final void h(ArrayList arrayList) {
        dz0 dz0Var = this.q;
        if (dz0Var.b) {
            ArrayList<cz0> tabs = dz0Var.getTabs();
            if (tabs.isEmpty() || dz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // z84
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            dz0 dz0Var = this.q;
            ArrayList<cz0> tabs = dz0Var.getTabs();
            if (!tabs.isEmpty()) {
                cz0 cz0Var = tabs.get(0);
                if (i == 1) {
                    dz0Var.b();
                    return true;
                }
                if (i == 2) {
                    dz0Var.g(cz0Var, new un0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // z84
    public final void l(int i, x4 x4Var) {
        dz0 dz0Var = this.q;
        ArrayList<cz0> tabs = dz0Var.getTabs();
        cz0 cz0Var = tabs.isEmpty() ? null : tabs.get(0);
        az0 c = cz0Var == null ? null : dz0Var.c(cz0Var);
        x4Var.i("android.widget.Button");
        x4Var.b(u4.e);
        Rect rect = this.p;
        if (c == null) {
            rect.set(0, 0, 1, 1);
            x4Var.h(rect);
            x4Var.j("");
            x4Var.p(false);
            return;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        dz0Var.d(rectF, c2);
        String b = cz0Var.b() != null ? cz0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            x4Var.h(rect);
            x4Var.j(TextUtils.isEmpty(b) ? rf6.M0(2131747349, null) : c50.k(new StringBuilder(rf6.M0(2131747349, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            x4Var.h(rect);
            x4Var.j(TextUtils.isEmpty(b) ? rf6.M0(2131751964, null) : c50.k(new StringBuilder(rf6.M0(2131751964, null)), ", ", b));
        }
    }
}
