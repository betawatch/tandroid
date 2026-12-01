// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sv4 extends cb9 {
    public final /* synthetic */ yv4 c;

    public sv4(yv4 yv4Var) {
        this.c = yv4Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 2;
    }

    @Override // cb9
    public final String F(int i) {
        rr6 rr6Var;
        int i2 = i - 2;
        yv4 yv4Var = this.c;
        ArrayList arrayList = yv4Var.c0;
        if (yv4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (yv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ue6.e0(((ddb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = yv4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (rr6Var = (rr6) yv4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = rr6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return ue6.e0(j, true);
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int e = e();
        float width = (ub9Var.getWidth() - ub9Var.getPaddingLeft()) - ub9Var.getPaddingRight();
        yv4 yv4Var = this.c;
        lr0 lr0Var = yv4Var.e;
        float f2 = lr0Var.J;
        int i = (int) (((int) (width / f2)) * yv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (gl.V1(f, 0, Math.max(0, r1 - ((gl.q.y - ub9Var.getPaddingTop()) - ub9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, lr0Var.J * round) + 2;
        iArr[1] = ub9Var.getPaddingTop() + ((int) ((V1 - round) * i));
    }

    @Override // cb9
    public final float H(ub9 ub9Var) {
        int e = e();
        float width = (ub9Var.getWidth() - ub9Var.getPaddingLeft()) - ub9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, ub9Var.computeVerticalScrollOffset() - r4.getPadding()) - ub9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (gl.q.y - ub9Var.getPaddingTop()));
    }

    @Override // cc9
    public final int b() {
        return e() + 3;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // cc9
    public final int e() {
        yv4 yv4Var = this.c;
        List list = yv4Var.g0;
        int size = list == null ? 0 : list.size();
        return yv4Var.d0 ? size + 1 : yv4Var.e0 ? yv4Var.c0.size() + size : size;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        yv4 yv4Var = this.c;
        ArrayList arrayList = yv4Var.k0;
        ArrayList arrayList2 = yv4Var.c0;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            ((vv4) view).a = i == 0 ? yv4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            uv4 uv4Var = (uv4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            uv4Var.V = z;
            uv4Var.W = z2;
            uv4Var.N = new rv4(this, uv4Var, b);
            uv4Var.O = new rv4(this, uv4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (yv4Var.d0) {
                if (i3 == 0) {
                    uv4Var.f(-1, false, false);
                    uv4Var.e(arrayList2.size(), (ddb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (yv4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    uv4Var.f(-1, false, false);
                    uv4Var.e(0, (ddb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = yv4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            rr6 rr6Var = (rr6) yv4Var.g0.get(i3);
            uv4Var.f(arrayList.indexOf(rr6Var), !arrayList.isEmpty() || yv4Var.R, uv4Var.T == rr6Var);
            uv4Var.T = rr6Var;
            uv4Var.g((rr6Var == null || !rr6Var.b || rr6Var.d()) ? null : gl.h0(rr6Var.E, false, false));
            uv4Var.G = null;
            if (rr6Var == null) {
                uv4Var.P = null;
            } else if (rr6Var.b) {
                uv4Var.P = ue6.M0(2131753918, null) + ", " + ue6.z(rr6Var.E);
            } else {
                uv4Var.P = ue6.M0(2131753933, null);
            }
            uv4Var.b(rr6Var);
            uv4Var.invalidate();
            if (yv4Var.N) {
                uv4Var.J.setOnClickListener(new c0(this, rr6Var, uv4Var, (byte) 29));
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View uv4Var;
        yv4 yv4Var = this.c;
        if (i == 0) {
            uv4Var = new vv4(yv4Var, yv4Var.getContext());
        } else if (i == 1) {
            Context context = yv4Var.getContext();
            boolean z = yv4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(gl.M(z ? 14.0f : 16.0f), gl.M(16.0f), gl.M(8.0f), gl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(gl.o());
            textView.setText(yv4Var.getTitle());
            b6Var.addView(textView, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            yv4Var.l0 = b6Var;
            uv4Var = b6Var;
        } else {
            uv4Var = new uv4(yv4Var.getContext(), yv4Var.b, yv4Var.P, yv4Var.N);
        }
        return new eb9(uv4Var);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        yv4 yv4Var = this.c;
        ArrayList arrayList = yv4Var.k0;
        if (zc9Var.f == 2) {
            uv4 uv4Var = (uv4) zc9Var.a;
            Object obj = uv4Var.T;
            if (!(obj instanceof rr6)) {
                uv4Var.f(-1, false, false);
            } else {
                uv4Var.f(arrayList.indexOf((rr6) obj), !arrayList.isEmpty() || yv4Var.R, false);
            }
        }
    }
}
