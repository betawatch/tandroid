// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class az0 extends r94 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ cz0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az0(cz0 cz0Var, cz0 cz0Var2) {
        super(cz0Var2);
        this.q = cz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // r94
    public final int g(float f, float f2) {
        zy0 c;
        cz0 cz0Var = this.q;
        if (!cz0Var.b) {
            return -1;
        }
        ArrayList<bz0> tabs = cz0Var.getTabs();
        if (tabs.isEmpty() || (c = cz0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        cz0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // r94
    public final void h(ArrayList arrayList) {
        cz0 cz0Var = this.q;
        if (cz0Var.b) {
            ArrayList<bz0> tabs = cz0Var.getTabs();
            if (tabs.isEmpty() || cz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // r94
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            cz0 cz0Var = this.q;
            ArrayList<bz0> tabs = cz0Var.getTabs();
            if (!tabs.isEmpty()) {
                bz0 bz0Var = tabs.get(0);
                if (i == 1) {
                    cz0Var.b();
                    return true;
                }
                if (i == 2) {
                    cz0Var.g(bz0Var, new en0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // r94
    public final void l(int i, v4 v4Var) {
        cz0 cz0Var = this.q;
        ArrayList<bz0> tabs = cz0Var.getTabs();
        bz0 bz0Var = tabs.isEmpty() ? null : tabs.get(0);
        zy0 c = bz0Var == null ? null : cz0Var.c(bz0Var);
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
        cz0Var.d(rectF, c2);
        String b = bz0Var.b() != null ? bz0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? fg6.M0(2131747492, null) : f10.k(new StringBuilder(fg6.M0(2131747492, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? fg6.M0(2131751999, null) : f10.k(new StringBuilder(fg6.M0(2131751999, null)), ", ", b));
        }
    }
}
