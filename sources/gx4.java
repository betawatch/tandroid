// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gx4 extends pe9 {
    public final /* synthetic */ mx4 c;

    public gx4(mx4 mx4Var) {
        this.c = mx4Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 2;
    }

    @Override // pe9
    public final String F(int i) {
        hu6 hu6Var;
        int i2 = i - 2;
        mx4 mx4Var = this.c;
        ArrayList arrayList = mx4Var.c0;
        if (mx4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (mx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return kh6.e0(((pgb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = mx4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (hu6Var = (hu6) mx4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = hu6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return kh6.e0(j, true);
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int e = e();
        float width = (hf9Var.getWidth() - hf9Var.getPaddingLeft()) - hf9Var.getPaddingRight();
        mx4 mx4Var = this.c;
        is0 is0Var = mx4Var.e;
        float f2 = is0Var.J;
        int i = (int) (((int) (width / f2)) * mx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, r1 - ((bm.q.y - hf9Var.getPaddingTop()) - hf9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, is0Var.J * round) + 2;
        iArr[1] = hf9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // pe9
    public final float H(hf9 hf9Var) {
        int e = e();
        float width = (hf9Var.getWidth() - hf9Var.getPaddingLeft()) - hf9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, hf9Var.computeVerticalScrollOffset() - r4.getPadding()) - hf9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (bm.q.y - hf9Var.getPaddingTop()));
    }

    @Override // mf9
    public final int b() {
        return e() + 3;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // mf9
    public final int e() {
        mx4 mx4Var = this.c;
        List list = mx4Var.g0;
        int size = list == null ? 0 : list.size();
        return mx4Var.d0 ? size + 1 : mx4Var.e0 ? mx4Var.c0.size() + size : size;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        mx4 mx4Var = this.c;
        ArrayList arrayList = mx4Var.k0;
        ArrayList arrayList2 = mx4Var.c0;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            ((jx4) view).a = i == 0 ? mx4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            ix4 ix4Var = (ix4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            ix4Var.V = z;
            ix4Var.W = z2;
            ix4Var.N = new fx4(this, ix4Var, b);
            ix4Var.O = new fx4(this, ix4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (mx4Var.d0) {
                if (i3 == 0) {
                    ix4Var.f(-1, false, false);
                    ix4Var.e(arrayList2.size(), (pgb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (mx4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    ix4Var.f(-1, false, false);
                    ix4Var.e(0, (pgb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = mx4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            hu6 hu6Var = (hu6) mx4Var.g0.get(i3);
            ix4Var.f(arrayList.indexOf(hu6Var), !arrayList.isEmpty() || mx4Var.R, ix4Var.T == hu6Var);
            ix4Var.T = hu6Var;
            ix4Var.g((hu6Var == null || !hu6Var.b || hu6Var.d()) ? null : bm.h0(hu6Var.E, false, false));
            ix4Var.G = null;
            if (hu6Var == null) {
                ix4Var.P = null;
            } else if (hu6Var.b) {
                ix4Var.P = kh6.M0(2131753918, null) + ", " + kh6.z(hu6Var.E);
            } else {
                ix4Var.P = kh6.M0(2131753933, null);
            }
            ix4Var.b(hu6Var);
            ix4Var.invalidate();
            if (mx4Var.N) {
                ix4Var.J.setOnClickListener(new c0(this, hu6Var, ix4Var, (byte) 29));
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View ix4Var;
        mx4 mx4Var = this.c;
        if (i == 0) {
            ix4Var = new jx4(mx4Var, mx4Var.getContext());
        } else if (i == 1) {
            Context context = mx4Var.getContext();
            boolean z = mx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(bm.M(z ? 14.0f : 16.0f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(mx4Var.getTitle());
            b6Var.addView(textView, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            mx4Var.l0 = b6Var;
            ix4Var = b6Var;
        } else {
            ix4Var = new ix4(mx4Var.getContext(), mx4Var.b, mx4Var.P, mx4Var.N);
        }
        return new re9(ix4Var);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        mx4 mx4Var = this.c;
        ArrayList arrayList = mx4Var.k0;
        if (ig9Var.f == 2) {
            ix4 ix4Var = (ix4) ig9Var.a;
            Object obj = ix4Var.T;
            if (!(obj instanceof hu6)) {
                ix4Var.f(-1, false, false);
            } else {
                ix4Var.f(arrayList.indexOf((hu6) obj), !arrayList.isEmpty() || mx4Var.R, false);
            }
        }
    }
}
