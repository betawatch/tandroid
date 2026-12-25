// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a35 extends cn9 {
    public final /* synthetic */ g35 c;

    public a35(g35 g35Var) {
        this.c = g35Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 2;
    }

    @Override // cn9
    public final String F(int i) {
        l17 l17Var;
        int i2 = i - 2;
        g35 g35Var = this.c;
        ArrayList arrayList = g35Var.f0;
        if (g35Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (g35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return uo6.e0(((crb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = g35Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (l17Var = (l17) g35Var.j0.get(i2)) == null) {
            return null;
        }
        long j = l17Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return uo6.e0(j, true);
    }

    @Override // cn9
    public final void G(un9 un9Var, float f, int[] iArr) {
        int e = e();
        float width = (un9Var.getWidth() - un9Var.getPaddingLeft()) - un9Var.getPaddingRight();
        g35 g35Var = this.c;
        u52 u52Var = g35Var.e;
        float f2 = u52Var.J;
        int i = (int) (((int) (width / f2)) * g35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (cn.Y1(f, 0, Math.max(0, r1 - ((cn.q.y - un9Var.getPaddingTop()) - un9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, u52Var.J * round) + 2;
        iArr[1] = un9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // cn9
    public final float H(un9 un9Var) {
        int e = e();
        float width = (un9Var.getWidth() - un9Var.getPaddingLeft()) - un9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, un9Var.computeVerticalScrollOffset() - r4.getPadding()) - un9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (cn.q.y - un9Var.getPaddingTop()));
    }

    @Override // zn9
    public final int b() {
        return e() + 3;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // zn9
    public final int e() {
        g35 g35Var = this.c;
        List list = g35Var.j0;
        int size = list == null ? 0 : list.size();
        return g35Var.g0 ? size + 1 : g35Var.h0 ? g35Var.f0.size() + size : size;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        g35 g35Var = this.c;
        ArrayList arrayList = g35Var.n0;
        ArrayList arrayList2 = g35Var.f0;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            ((d35) view).a = i == 0 ? g35Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            c35 c35Var = (c35) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            c35Var.b0 = z;
            c35Var.c0 = z2;
            c35Var.Q = new z25(this, c35Var, b);
            c35Var.R = new z25(this, c35Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (g35Var.g0) {
                if (i3 == 0) {
                    c35Var.f(-1, false, false);
                    c35Var.e(arrayList2.size(), (crb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (g35Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    c35Var.f(-1, false, false);
                    c35Var.e(0, (crb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = g35Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            l17 l17Var = (l17) g35Var.j0.get(i3);
            c35Var.f(arrayList.indexOf(l17Var), !arrayList.isEmpty() || g35Var.U, c35Var.W == l17Var);
            c35Var.W = l17Var;
            c35Var.g((l17Var == null || !l17Var.b || l17Var.d()) ? null : cn.h0(l17Var.E, false, false));
            c35Var.J = null;
            if (l17Var == null) {
                c35Var.S = null;
            } else if (l17Var.b) {
                c35Var.S = uo6.M0(2131753886, null) + ", " + uo6.z(l17Var.E);
            } else {
                c35Var.S = uo6.M0(2131753901, null);
            }
            c35Var.b(l17Var);
            c35Var.invalidate();
            if (g35Var.Q) {
                c35Var.M.setOnClickListener(new b0(this, l17Var, c35Var, (byte) 29));
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View c35Var;
        g35 g35Var = this.c;
        if (i == 0) {
            c35Var = new d35(g35Var, g35Var.getContext());
        } else if (i == 1) {
            Context context = g35Var.getContext();
            boolean z = g35Var.P;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(cn.M(z ? 14.0f : 16.0f), cn.M(16.0f), cn.M(8.0f), cn.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(cn.o());
            textView.setText(g35Var.getTitle());
            b6Var.addView(textView, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            g35Var.o0 = b6Var;
            c35Var = b6Var;
        } else {
            c35Var = new c35(g35Var.getContext(), g35Var.b, g35Var.S, g35Var.Q);
        }
        return new en9(c35Var);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        g35 g35Var = this.c;
        ArrayList arrayList = g35Var.n0;
        if (vo9Var.f == 2) {
            c35 c35Var = (c35) vo9Var.a;
            Object obj = c35Var.W;
            if (!(obj instanceof l17)) {
                c35Var.f(-1, false, false);
            } else {
                c35Var.f(arrayList.indexOf((l17) obj), !arrayList.isEmpty() || g35Var.U, false);
            }
        }
    }
}
