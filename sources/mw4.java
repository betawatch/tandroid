// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mw4 extends ub9 {
    public final /* synthetic */ sw4 c;

    public mw4(sw4 sw4Var) {
        this.c = sw4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 2;
    }

    @Override // ub9
    public final String F(int i) {
        ls6 ls6Var;
        int i2 = i - 2;
        sw4 sw4Var = this.c;
        ArrayList arrayList = sw4Var.c0;
        if (sw4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (sw4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return pf6.e0(((wdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = sw4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (ls6Var = (ls6) sw4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = ls6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return pf6.e0(j, true);
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int e = e();
        float width = (mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight();
        sw4 sw4Var = this.c;
        xr0 xr0Var = sw4Var.e;
        float f2 = xr0Var.J;
        int i = (int) (((int) (width / f2)) * sw4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (ol.V1(f, 0, Math.max(0, r1 - ((ol.q.y - mc9Var.getPaddingTop()) - mc9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, xr0Var.J * round) + 2;
        iArr[1] = mc9Var.getPaddingTop() + ((int) ((V1 - round) * i));
    }

    @Override // ub9
    public final float H(mc9 mc9Var) {
        int e = e();
        float width = (mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, mc9Var.computeVerticalScrollOffset() - r4.getPadding()) - mc9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (ol.q.y - mc9Var.getPaddingTop()));
    }

    @Override // sc9
    public final int b() {
        return e() + 3;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // sc9
    public final int e() {
        sw4 sw4Var = this.c;
        List list = sw4Var.g0;
        int size = list == null ? 0 : list.size();
        return sw4Var.d0 ? size + 1 : sw4Var.e0 ? sw4Var.c0.size() + size : size;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        sw4 sw4Var = this.c;
        ArrayList arrayList = sw4Var.k0;
        ArrayList arrayList2 = sw4Var.c0;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            ((pw4) view).a = i == 0 ? sw4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            ow4 ow4Var = (ow4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            ow4Var.V = z;
            ow4Var.W = z2;
            ow4Var.N = new lw4(this, ow4Var, b);
            ow4Var.O = new lw4(this, ow4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (sw4Var.d0) {
                if (i3 == 0) {
                    ow4Var.f(-1, false, false);
                    ow4Var.e(arrayList2.size(), (wdb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (sw4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    ow4Var.f(-1, false, false);
                    ow4Var.e(0, (wdb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = sw4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            ls6 ls6Var = (ls6) sw4Var.g0.get(i3);
            ow4Var.f(arrayList.indexOf(ls6Var), !arrayList.isEmpty() || sw4Var.R, ow4Var.T == ls6Var);
            ow4Var.T = ls6Var;
            ow4Var.g((ls6Var == null || !ls6Var.b || ls6Var.d()) ? null : ol.h0(ls6Var.E, false, false));
            ow4Var.G = null;
            if (ls6Var == null) {
                ow4Var.P = null;
            } else if (ls6Var.b) {
                ow4Var.P = pf6.M0(2131753918, null) + ", " + pf6.z(ls6Var.E);
            } else {
                ow4Var.P = pf6.M0(2131753933, null);
            }
            ow4Var.b(ls6Var);
            ow4Var.invalidate();
            if (sw4Var.N) {
                ow4Var.J.setOnClickListener(new c0(this, ls6Var, ow4Var, (byte) 29));
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View ow4Var;
        sw4 sw4Var = this.c;
        if (i == 0) {
            ow4Var = new pw4(sw4Var, sw4Var.getContext());
        } else if (i == 1) {
            Context context = sw4Var.getContext();
            boolean z = sw4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(ol.M(z ? 14.0f : 16.0f), ol.M(16.0f), ol.M(8.0f), ol.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(ol.o());
            textView.setText(sw4Var.getTitle());
            b6Var.addView(textView, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            sw4Var.l0 = b6Var;
            ow4Var = b6Var;
        } else {
            ow4Var = new ow4(sw4Var.getContext(), sw4Var.b, sw4Var.P, sw4Var.N);
        }
        return new wb9(ow4Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        sw4 sw4Var = this.c;
        ArrayList arrayList = sw4Var.k0;
        if (pd9Var.f == 2) {
            ow4 ow4Var = (ow4) pd9Var.a;
            Object obj = ow4Var.T;
            if (!(obj instanceof ls6)) {
                ow4Var.f(-1, false, false);
            } else {
                ow4Var.f(arrayList.indexOf((ls6) obj), !arrayList.isEmpty() || sw4Var.R, false);
            }
        }
    }
}
