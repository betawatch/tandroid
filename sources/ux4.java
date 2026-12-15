// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ux4 extends lf9 {
    public final /* synthetic */ ay4 c;

    public ux4(ay4 ay4Var) {
        this.c = ay4Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 2;
    }

    @Override // lf9
    public final String F(int i) {
        tu6 tu6Var;
        int i2 = i - 2;
        ay4 ay4Var = this.c;
        ArrayList arrayList = ay4Var.c0;
        if (ay4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (ay4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return hi6.e0(((dib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = ay4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (tu6Var = (tu6) ay4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = tu6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return hi6.e0(j, true);
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int e = e();
        float width = (dg9Var.getWidth() - dg9Var.getPaddingLeft()) - dg9Var.getPaddingRight();
        ay4 ay4Var = this.c;
        js0 js0Var = ay4Var.e;
        float f2 = js0Var.J;
        int i = (int) (((int) (width / f2)) * ay4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, r1 - ((bm.q.y - dg9Var.getPaddingTop()) - dg9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = dg9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // lf9
    public final float H(dg9 dg9Var) {
        int e = e();
        float width = (dg9Var.getWidth() - dg9Var.getPaddingLeft()) - dg9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, dg9Var.computeVerticalScrollOffset() - r4.getPadding()) - dg9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (bm.q.y - dg9Var.getPaddingTop()));
    }

    @Override // ig9
    public final int b() {
        return e() + 3;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // ig9
    public final int e() {
        ay4 ay4Var = this.c;
        List list = ay4Var.g0;
        int size = list == null ? 0 : list.size();
        return ay4Var.d0 ? size + 1 : ay4Var.e0 ? ay4Var.c0.size() + size : size;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        ay4 ay4Var = this.c;
        ArrayList arrayList = ay4Var.k0;
        ArrayList arrayList2 = ay4Var.c0;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            ((xx4) view).a = i == 0 ? ay4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            wx4 wx4Var = (wx4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            wx4Var.V = z;
            wx4Var.W = z2;
            wx4Var.N = new sx4(this, wx4Var, b);
            wx4Var.O = new sx4(this, wx4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (ay4Var.d0) {
                if (i3 == 0) {
                    wx4Var.f(-1, false, false);
                    wx4Var.e(arrayList2.size(), (dib) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (ay4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    wx4Var.f(-1, false, false);
                    wx4Var.e(0, (dib) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = ay4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            tu6 tu6Var = (tu6) ay4Var.g0.get(i3);
            wx4Var.f(arrayList.indexOf(tu6Var), !arrayList.isEmpty() || ay4Var.R, wx4Var.T == tu6Var);
            wx4Var.T = tu6Var;
            wx4Var.g((tu6Var == null || !tu6Var.b || tu6Var.d()) ? null : bm.h0(tu6Var.E, false, false));
            wx4Var.G = null;
            if (tu6Var == null) {
                wx4Var.P = null;
            } else if (tu6Var.b) {
                wx4Var.P = hi6.M0(2131753918, null) + ", " + hi6.z(tu6Var.E);
            } else {
                wx4Var.P = hi6.M0(2131753933, null);
            }
            wx4Var.b(tu6Var);
            wx4Var.invalidate();
            if (ay4Var.N) {
                wx4Var.J.setOnClickListener(new tx4(this, tu6Var, wx4Var, b));
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wx4Var;
        ay4 ay4Var = this.c;
        if (i == 0) {
            wx4Var = new xx4(ay4Var, ay4Var.getContext());
        } else if (i == 1) {
            Context context = ay4Var.getContext();
            boolean z = ay4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(bm.M(z ? 14.0f : 16.0f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(ay4Var.getTitle());
            b6Var.addView(textView, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            ay4Var.l0 = b6Var;
            wx4Var = b6Var;
        } else {
            wx4Var = new wx4(ay4Var.getContext(), ay4Var.b, ay4Var.P, ay4Var.N);
        }
        return new nf9(wx4Var);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        ay4 ay4Var = this.c;
        ArrayList arrayList = ay4Var.k0;
        if (eh9Var.f == 2) {
            wx4 wx4Var = (wx4) eh9Var.a;
            Object obj = wx4Var.T;
            if (!(obj instanceof tu6)) {
                wx4Var.f(-1, false, false);
            } else {
                wx4Var.f(arrayList.indexOf((tu6) obj), !arrayList.isEmpty() || ay4Var.R, false);
            }
        }
    }
}
