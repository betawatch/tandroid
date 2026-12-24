// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class by4 extends jh9 {
    public final /* synthetic */ hy4 c;

    public by4(hy4 hy4Var) {
        this.c = hy4Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 2;
    }

    @Override // jh9
    public final String F(int i) {
        xv6 xv6Var;
        int i2 = i - 2;
        hy4 hy4Var = this.c;
        ArrayList arrayList = hy4Var.c0;
        if (hy4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (hy4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return wi6.e0(((hkb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = hy4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (xv6Var = (xv6) hy4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = xv6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return wi6.e0(j, true);
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int e = e();
        float width = (bi9Var.getWidth() - bi9Var.getPaddingLeft()) - bi9Var.getPaddingRight();
        hy4 hy4Var = this.c;
        r32 r32Var = hy4Var.e;
        float f2 = r32Var.J;
        int i = (int) (((int) (width / f2)) * hy4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (bm.Y1(f, 0, Math.max(0, r1 - ((bm.q.y - bi9Var.getPaddingTop()) - bi9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, r32Var.J * round) + 2;
        iArr[1] = bi9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // jh9
    public final float H(bi9 bi9Var) {
        int e = e();
        float width = (bi9Var.getWidth() - bi9Var.getPaddingLeft()) - bi9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, bi9Var.computeVerticalScrollOffset() - r4.getPadding()) - bi9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (bm.q.y - bi9Var.getPaddingTop()));
    }

    @Override // gi9
    public final int b() {
        return e() + 3;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // gi9
    public final int e() {
        hy4 hy4Var = this.c;
        List list = hy4Var.g0;
        int size = list == null ? 0 : list.size();
        return hy4Var.d0 ? size + 1 : hy4Var.e0 ? hy4Var.c0.size() + size : size;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        hy4 hy4Var = this.c;
        ArrayList arrayList = hy4Var.k0;
        ArrayList arrayList2 = hy4Var.c0;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            ((ey4) view).a = i == 0 ? hy4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            dy4 dy4Var = (dy4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            dy4Var.V = z;
            dy4Var.W = z2;
            dy4Var.N = new ay4(this, dy4Var, b);
            dy4Var.O = new ay4(this, dy4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (hy4Var.d0) {
                if (i3 == 0) {
                    dy4Var.f(-1, false, false);
                    dy4Var.e(arrayList2.size(), (hkb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (hy4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    dy4Var.f(-1, false, false);
                    dy4Var.e(0, (hkb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = hy4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            xv6 xv6Var = (xv6) hy4Var.g0.get(i3);
            dy4Var.f(arrayList.indexOf(xv6Var), !arrayList.isEmpty() || hy4Var.R, dy4Var.T == xv6Var);
            dy4Var.T = xv6Var;
            dy4Var.g((xv6Var == null || !xv6Var.b || xv6Var.d()) ? null : bm.h0(xv6Var.E, false, false));
            dy4Var.G = null;
            if (xv6Var == null) {
                dy4Var.P = null;
            } else if (xv6Var.b) {
                dy4Var.P = wi6.M0(2131753918, null) + ", " + wi6.z(xv6Var.E);
            } else {
                dy4Var.P = wi6.M0(2131753933, null);
            }
            dy4Var.b(xv6Var);
            dy4Var.invalidate();
            if (hy4Var.N) {
                dy4Var.J.setOnClickListener(new c0(this, xv6Var, dy4Var, (byte) 29));
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View dy4Var;
        hy4 hy4Var = this.c;
        if (i == 0) {
            dy4Var = new ey4(hy4Var, hy4Var.getContext());
        } else if (i == 1) {
            Context context = hy4Var.getContext();
            boolean z = hy4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(bm.M(z ? 14.0f : 16.0f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(hy4Var.getTitle());
            b6Var.addView(textView, o6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            hy4Var.l0 = b6Var;
            dy4Var = b6Var;
        } else {
            dy4Var = new dy4(hy4Var.getContext(), hy4Var.b, hy4Var.P, hy4Var.N);
        }
        return new lh9(dy4Var);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        hy4 hy4Var = this.c;
        ArrayList arrayList = hy4Var.k0;
        if (cj9Var.f == 2) {
            dy4 dy4Var = (dy4) cj9Var.a;
            Object obj = dy4Var.T;
            if (!(obj instanceof xv6)) {
                dy4Var.f(-1, false, false);
            } else {
                dy4Var.f(arrayList.indexOf((xv6) obj), !arrayList.isEmpty() || hy4Var.R, false);
            }
        }
    }
}
