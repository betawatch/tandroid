// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ex4 extends ge9 {
    public final /* synthetic */ kx4 c;

    public ex4(kx4 kx4Var) {
        this.c = kx4Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 2;
    }

    @Override // ge9
    public final String F(int i) {
        vt6 vt6Var;
        int i2 = i - 2;
        kx4 kx4Var = this.c;
        ArrayList arrayList = kx4Var.c0;
        if (kx4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (kx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return jh6.e0(((kgb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = kx4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (vt6Var = (vt6) kx4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = vt6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return jh6.e0(j, true);
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int e = e();
        float width = (ye9Var.getWidth() - ye9Var.getPaddingLeft()) - ye9Var.getPaddingRight();
        kx4 kx4Var = this.c;
        js0 js0Var = kx4Var.e;
        float f2 = js0Var.J;
        int i = (int) (((int) (width / f2)) * kx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (am.X1(f, 0, Math.max(0, r1 - ((am.q.y - ye9Var.getPaddingTop()) - ye9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = ye9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // ge9
    public final float H(ye9 ye9Var) {
        int e = e();
        float width = (ye9Var.getWidth() - ye9Var.getPaddingLeft()) - ye9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, ye9Var.computeVerticalScrollOffset() - r4.getPadding()) - ye9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (am.q.y - ye9Var.getPaddingTop()));
    }

    @Override // df9
    public final int b() {
        return e() + 3;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // df9
    public final int e() {
        kx4 kx4Var = this.c;
        List list = kx4Var.g0;
        int size = list == null ? 0 : list.size();
        return kx4Var.d0 ? size + 1 : kx4Var.e0 ? kx4Var.c0.size() + size : size;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        kx4 kx4Var = this.c;
        ArrayList arrayList = kx4Var.k0;
        ArrayList arrayList2 = kx4Var.c0;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            ((hx4) view).a = i == 0 ? kx4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            gx4 gx4Var = (gx4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            gx4Var.V = z;
            gx4Var.W = z2;
            gx4Var.N = new dx4(this, gx4Var, b);
            gx4Var.O = new dx4(this, gx4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (kx4Var.d0) {
                if (i3 == 0) {
                    gx4Var.f(-1, false, false);
                    gx4Var.e(arrayList2.size(), (kgb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (kx4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    gx4Var.f(-1, false, false);
                    gx4Var.e(0, (kgb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = kx4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            vt6 vt6Var = (vt6) kx4Var.g0.get(i3);
            gx4Var.f(arrayList.indexOf(vt6Var), !arrayList.isEmpty() || kx4Var.R, gx4Var.T == vt6Var);
            gx4Var.T = vt6Var;
            gx4Var.g((vt6Var == null || !vt6Var.b || vt6Var.d()) ? null : am.h0(vt6Var.E, false, false));
            gx4Var.G = null;
            if (vt6Var == null) {
                gx4Var.P = null;
            } else if (vt6Var.b) {
                gx4Var.P = jh6.M0(2131753918, null) + ", " + jh6.z(vt6Var.E);
            } else {
                gx4Var.P = jh6.M0(2131753933, null);
            }
            gx4Var.b(vt6Var);
            gx4Var.invalidate();
            if (kx4Var.N) {
                gx4Var.J.setOnClickListener(new c0(this, vt6Var, gx4Var, (byte) 29));
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View gx4Var;
        kx4 kx4Var = this.c;
        if (i == 0) {
            gx4Var = new hx4(kx4Var, kx4Var.getContext());
        } else if (i == 1) {
            Context context = kx4Var.getContext();
            boolean z = kx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(am.M(z ? 14.0f : 16.0f), am.M(16.0f), am.M(8.0f), am.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(am.o());
            textView.setText(kx4Var.getTitle());
            b6Var.addView(textView, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            kx4Var.l0 = b6Var;
            gx4Var = b6Var;
        } else {
            gx4Var = new gx4(kx4Var.getContext(), kx4Var.b, kx4Var.P, kx4Var.N);
        }
        return new ie9(gx4Var);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        kx4 kx4Var = this.c;
        ArrayList arrayList = kx4Var.k0;
        if (zf9Var.f == 2) {
            gx4 gx4Var = (gx4) zf9Var.a;
            Object obj = gx4Var.T;
            if (!(obj instanceof vt6)) {
                gx4Var.f(-1, false, false);
            } else {
                gx4Var.f(arrayList.indexOf((vt6) obj), !arrayList.isEmpty() || kx4Var.R, false);
            }
        }
    }
}
