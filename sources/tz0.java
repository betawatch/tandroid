// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tz0 extends rd4 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ vz0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(vz0 vz0Var, vz0 vz0Var2) {
        super(vz0Var2);
        this.q = vz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // rd4
    public final int g(float f, float f2) {
        sz0 c;
        vz0 vz0Var = this.q;
        if (!vz0Var.b) {
            return -1;
        }
        ArrayList<uz0> tabs = vz0Var.getTabs();
        if (tabs.isEmpty() || (c = vz0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        vz0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // rd4
    public final void h(ArrayList arrayList) {
        vz0 vz0Var = this.q;
        if (vz0Var.b) {
            ArrayList<uz0> tabs = vz0Var.getTabs();
            if (tabs.isEmpty() || vz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // rd4
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            vz0 vz0Var = this.q;
            ArrayList<uz0> tabs = vz0Var.getTabs();
            if (!tabs.isEmpty()) {
                uz0 uz0Var = tabs.get(0);
                if (i == 1) {
                    vz0Var.b();
                    return true;
                }
                if (i == 2) {
                    vz0Var.g(uz0Var, new ao0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // rd4
    public final void l(int i, v4 v4Var) {
        vz0 vz0Var = this.q;
        ArrayList<uz0> tabs = vz0Var.getTabs();
        uz0 uz0Var = tabs.isEmpty() ? null : tabs.get(0);
        sz0 c = uz0Var == null ? null : vz0Var.c(uz0Var);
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
        vz0Var.d(rectF, c2);
        String b = uz0Var.b() != null ? uz0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? on6.M0(2131747423, null) : y40.k(new StringBuilder(on6.M0(2131747423, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? on6.M0(2131752000, null) : y40.k(new StringBuilder(on6.M0(2131752000, null)), ", ", b));
        }
    }
}
