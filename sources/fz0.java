// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fz0 extends ia4 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ hz0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz0(hz0 hz0Var, hz0 hz0Var2) {
        super(hz0Var2);
        this.q = hz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // ia4
    public final int g(float f, float f2) {
        ez0 c;
        hz0 hz0Var = this.q;
        if (!hz0Var.b) {
            return -1;
        }
        ArrayList<gz0> tabs = hz0Var.getTabs();
        if (tabs.isEmpty() || (c = hz0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        hz0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // ia4
    public final void h(ArrayList arrayList) {
        hz0 hz0Var = this.q;
        if (hz0Var.b) {
            ArrayList<gz0> tabs = hz0Var.getTabs();
            if (tabs.isEmpty() || hz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // ia4
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            hz0 hz0Var = this.q;
            ArrayList<gz0> tabs = hz0Var.getTabs();
            if (!tabs.isEmpty()) {
                gz0 gz0Var = tabs.get(0);
                if (i == 1) {
                    hz0Var.b();
                    return true;
                }
                if (i == 2) {
                    hz0Var.g(gz0Var, new jn0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ia4
    public final void l(int i, v4 v4Var) {
        hz0 hz0Var = this.q;
        ArrayList<gz0> tabs = hz0Var.getTabs();
        gz0 gz0Var = tabs.isEmpty() ? null : tabs.get(0);
        ez0 c = gz0Var == null ? null : hz0Var.c(gz0Var);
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
        hz0Var.d(rectF, c2);
        String b = gz0Var.b() != null ? gz0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? fi6.M0(2131747459, null) : o40.l(new StringBuilder(fi6.M0(2131747459, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? fi6.M0(2131752000, null) : o40.l(new StringBuilder(fi6.M0(2131752000, null)), ", ", b));
        }
    }
}
