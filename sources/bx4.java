// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bx4 extends kd9 {
    public final /* synthetic */ hx4 c;

    public bx4(hx4 hx4Var) {
        this.c = hx4Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 2;
    }

    @Override // kd9
    public final String F(int i) {
        ct6 ct6Var;
        int i2 = i - 2;
        hx4 hx4Var = this.c;
        ArrayList arrayList = hx4Var.c0;
        if (hx4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (hx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return fg6.e0(((ufb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = hx4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (ct6Var = (ct6) hx4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = ct6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return fg6.e0(j, true);
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int e = e();
        float width = (ce9Var.getWidth() - ce9Var.getPaddingLeft()) - ce9Var.getPaddingRight();
        hx4 hx4Var = this.c;
        ds0 ds0Var = hx4Var.e;
        float f2 = ds0Var.J;
        int i = (int) (((int) (width / f2)) * hx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float W1 = (ul.W1(f, 0, Math.max(0, r1 - ((ul.q.y - ce9Var.getPaddingTop()) - ce9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(W1);
        iArr[0] = Math.max(0, ds0Var.J * round) + 2;
        iArr[1] = ce9Var.getPaddingTop() + ((int) ((W1 - round) * i));
    }

    @Override // kd9
    public final float H(ce9 ce9Var) {
        int e = e();
        float width = (ce9Var.getWidth() - ce9Var.getPaddingLeft()) - ce9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, ce9Var.computeVerticalScrollOffset() - r4.getPadding()) - ce9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (ul.q.y - ce9Var.getPaddingTop()));
    }

    @Override // ie9
    public final int b() {
        return e() + 3;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // ie9
    public final int e() {
        hx4 hx4Var = this.c;
        List list = hx4Var.g0;
        int size = list == null ? 0 : list.size();
        return hx4Var.d0 ? size + 1 : hx4Var.e0 ? hx4Var.c0.size() + size : size;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        hx4 hx4Var = this.c;
        ArrayList arrayList = hx4Var.k0;
        ArrayList arrayList2 = hx4Var.c0;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            ((ex4) view).a = i == 0 ? hx4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            dx4 dx4Var = (dx4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            dx4Var.V = z;
            dx4Var.W = z2;
            dx4Var.N = new ax4(this, dx4Var, b);
            dx4Var.O = new ax4(this, dx4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (hx4Var.d0) {
                if (i3 == 0) {
                    dx4Var.f(-1, false, false);
                    dx4Var.e(arrayList2.size(), (ufb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (hx4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    dx4Var.f(-1, false, false);
                    dx4Var.e(0, (ufb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = hx4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            ct6 ct6Var = (ct6) hx4Var.g0.get(i3);
            dx4Var.f(arrayList.indexOf(ct6Var), !arrayList.isEmpty() || hx4Var.R, dx4Var.T == ct6Var);
            dx4Var.T = ct6Var;
            dx4Var.g((ct6Var == null || !ct6Var.b || ct6Var.d()) ? null : ul.h0(ct6Var.E, false, false));
            dx4Var.G = null;
            if (ct6Var == null) {
                dx4Var.P = null;
            } else if (ct6Var.b) {
                dx4Var.P = fg6.M0(2131753918, null) + ", " + fg6.z(ct6Var.E);
            } else {
                dx4Var.P = fg6.M0(2131753933, null);
            }
            dx4Var.b(ct6Var);
            dx4Var.invalidate();
            if (hx4Var.N) {
                dx4Var.J.setOnClickListener(new c0(this, ct6Var, dx4Var, (byte) 29));
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View dx4Var;
        hx4 hx4Var = this.c;
        if (i == 0) {
            dx4Var = new ex4(hx4Var, hx4Var.getContext());
        } else if (i == 1) {
            Context context = hx4Var.getContext();
            boolean z = hx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(ul.M(z ? 14.0f : 16.0f), ul.M(16.0f), ul.M(8.0f), ul.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(ul.o());
            textView.setText(hx4Var.getTitle());
            b6Var.addView(textView, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            hx4Var.l0 = b6Var;
            dx4Var = b6Var;
        } else {
            dx4Var = new dx4(hx4Var.getContext(), hx4Var.b, hx4Var.P, hx4Var.N);
        }
        return new md9(dx4Var);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        hx4 hx4Var = this.c;
        ArrayList arrayList = hx4Var.k0;
        if (ef9Var.f == 2) {
            dx4 dx4Var = (dx4) ef9Var.a;
            Object obj = dx4Var.T;
            if (!(obj instanceof ct6)) {
                dx4Var.f(-1, false, false);
            } else {
                dx4Var.f(arrayList.indexOf((ct6) obj), !arrayList.isEmpty() || hx4Var.R, false);
            }
        }
    }
}
