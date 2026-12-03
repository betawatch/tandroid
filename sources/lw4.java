// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lw4 extends tb9 {
    public final /* synthetic */ rw4 c;

    public lw4(rw4 rw4Var) {
        this.c = rw4Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 2;
    }

    @Override // tb9
    public final String F(int i) {
        ks6 ks6Var;
        int i2 = i - 2;
        rw4 rw4Var = this.c;
        ArrayList arrayList = rw4Var.c0;
        if (rw4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (rw4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return of6.e0(((vdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = rw4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (ks6Var = (ks6) rw4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = ks6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return of6.e0(j, true);
    }

    @Override // tb9
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int e = e();
        float width = (lc9Var.getWidth() - lc9Var.getPaddingLeft()) - lc9Var.getPaddingRight();
        rw4 rw4Var = this.c;
        xr0 xr0Var = rw4Var.e;
        float f2 = xr0Var.J;
        int i = (int) (((int) (width / f2)) * rw4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (ol.V1(f, 0, Math.max(0, r1 - ((ol.q.y - lc9Var.getPaddingTop()) - lc9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, xr0Var.J * round) + 2;
        iArr[1] = lc9Var.getPaddingTop() + ((int) ((V1 - round) * i));
    }

    @Override // tb9
    public final float H(lc9 lc9Var) {
        int e = e();
        float width = (lc9Var.getWidth() - lc9Var.getPaddingLeft()) - lc9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, lc9Var.computeVerticalScrollOffset() - r4.getPadding()) - lc9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (ol.q.y - lc9Var.getPaddingTop()));
    }

    @Override // rc9
    public final int b() {
        return e() + 3;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // rc9
    public final int e() {
        rw4 rw4Var = this.c;
        List list = rw4Var.g0;
        int size = list == null ? 0 : list.size();
        return rw4Var.d0 ? size + 1 : rw4Var.e0 ? rw4Var.c0.size() + size : size;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        rw4 rw4Var = this.c;
        ArrayList arrayList = rw4Var.k0;
        ArrayList arrayList2 = rw4Var.c0;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            ((ow4) view).a = i == 0 ? rw4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            nw4 nw4Var = (nw4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            nw4Var.V = z;
            nw4Var.W = z2;
            nw4Var.N = new kw4(this, nw4Var, b);
            nw4Var.O = new kw4(this, nw4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (rw4Var.d0) {
                if (i3 == 0) {
                    nw4Var.f(-1, false, false);
                    nw4Var.e(arrayList2.size(), (vdb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (rw4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    nw4Var.f(-1, false, false);
                    nw4Var.e(0, (vdb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = rw4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            ks6 ks6Var = (ks6) rw4Var.g0.get(i3);
            nw4Var.f(arrayList.indexOf(ks6Var), !arrayList.isEmpty() || rw4Var.R, nw4Var.T == ks6Var);
            nw4Var.T = ks6Var;
            nw4Var.g((ks6Var == null || !ks6Var.b || ks6Var.d()) ? null : ol.h0(ks6Var.E, false, false));
            nw4Var.G = null;
            if (ks6Var == null) {
                nw4Var.P = null;
            } else if (ks6Var.b) {
                nw4Var.P = of6.M0(2131753918, null) + ", " + of6.z(ks6Var.E);
            } else {
                nw4Var.P = of6.M0(2131753933, null);
            }
            nw4Var.b(ks6Var);
            nw4Var.invalidate();
            if (rw4Var.N) {
                nw4Var.J.setOnClickListener(new c0(this, ks6Var, nw4Var, (byte) 29));
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View nw4Var;
        rw4 rw4Var = this.c;
        if (i == 0) {
            nw4Var = new ow4(rw4Var, rw4Var.getContext());
        } else if (i == 1) {
            Context context = rw4Var.getContext();
            boolean z = rw4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(ol.M(z ? 14.0f : 16.0f), ol.M(16.0f), ol.M(8.0f), ol.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(ol.o());
            textView.setText(rw4Var.getTitle());
            b6Var.addView(textView, sye.d(-1, -1.0f, ds7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            rw4Var.l0 = b6Var;
            nw4Var = b6Var;
        } else {
            nw4Var = new nw4(rw4Var.getContext(), rw4Var.b, rw4Var.P, rw4Var.N);
        }
        return new vb9(nw4Var);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        rw4 rw4Var = this.c;
        ArrayList arrayList = rw4Var.k0;
        if (od9Var.f == 2) {
            nw4 nw4Var = (nw4) od9Var.a;
            Object obj = nw4Var.T;
            if (!(obj instanceof ks6)) {
                nw4Var.f(-1, false, false);
            } else {
                nw4Var.f(arrayList.indexOf((ks6) obj), !arrayList.isEmpty() || rw4Var.R, false);
            }
        }
    }
}
