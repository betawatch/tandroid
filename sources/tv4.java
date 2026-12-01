// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tv4 extends bb9 {
    public final /* synthetic */ zv4 c;

    public tv4(zv4 zv4Var) {
        this.c = zv4Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 2;
    }

    @Override // bb9
    public final String F(int i) {
        sr6 sr6Var;
        int i2 = i - 2;
        zv4 zv4Var = this.c;
        ArrayList arrayList = zv4Var.c0;
        if (zv4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (zv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ve6.e0(((cdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = zv4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (sr6Var = (sr6) zv4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = sr6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return ve6.e0(j, true);
    }

    @Override // bb9
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int e = e();
        float width = (tb9Var.getWidth() - tb9Var.getPaddingLeft()) - tb9Var.getPaddingRight();
        zv4 zv4Var = this.c;
        lr0 lr0Var = zv4Var.e;
        float f2 = lr0Var.J;
        int i = (int) (((int) (width / f2)) * zv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (gl.V1(f, 0, Math.max(0, r1 - ((gl.q.y - tb9Var.getPaddingTop()) - tb9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, lr0Var.J * round) + 2;
        iArr[1] = tb9Var.getPaddingTop() + ((int) ((V1 - round) * i));
    }

    @Override // bb9
    public final float H(tb9 tb9Var) {
        int e = e();
        float width = (tb9Var.getWidth() - tb9Var.getPaddingLeft()) - tb9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, tb9Var.computeVerticalScrollOffset() - r4.getPadding()) - tb9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (gl.q.y - tb9Var.getPaddingTop()));
    }

    @Override // bc9
    public final int b() {
        return e() + 3;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // bc9
    public final int e() {
        zv4 zv4Var = this.c;
        List list = zv4Var.g0;
        int size = list == null ? 0 : list.size();
        return zv4Var.d0 ? size + 1 : zv4Var.e0 ? zv4Var.c0.size() + size : size;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        zv4 zv4Var = this.c;
        ArrayList arrayList = zv4Var.k0;
        ArrayList arrayList2 = zv4Var.c0;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            ((wv4) view).a = i == 0 ? zv4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            vv4 vv4Var = (vv4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            vv4Var.V = z;
            vv4Var.W = z2;
            vv4Var.N = new sv4(this, vv4Var, b);
            vv4Var.O = new sv4(this, vv4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (zv4Var.d0) {
                if (i3 == 0) {
                    vv4Var.f(-1, false, false);
                    vv4Var.e(arrayList2.size(), (cdb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (zv4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    vv4Var.f(-1, false, false);
                    vv4Var.e(0, (cdb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = zv4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            sr6 sr6Var = (sr6) zv4Var.g0.get(i3);
            vv4Var.f(arrayList.indexOf(sr6Var), !arrayList.isEmpty() || zv4Var.R, vv4Var.T == sr6Var);
            vv4Var.T = sr6Var;
            vv4Var.g((sr6Var == null || !sr6Var.b || sr6Var.d()) ? null : gl.h0(sr6Var.E, false, false));
            vv4Var.G = null;
            if (sr6Var == null) {
                vv4Var.P = null;
            } else if (sr6Var.b) {
                vv4Var.P = ve6.M0(2131753918, null) + ", " + ve6.z(sr6Var.E);
            } else {
                vv4Var.P = ve6.M0(2131753933, null);
            }
            vv4Var.b(sr6Var);
            vv4Var.invalidate();
            if (zv4Var.N) {
                vv4Var.J.setOnClickListener(new c0(this, sr6Var, vv4Var, (byte) 29));
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View vv4Var;
        zv4 zv4Var = this.c;
        if (i == 0) {
            vv4Var = new wv4(zv4Var, zv4Var.getContext());
        } else if (i == 1) {
            Context context = zv4Var.getContext();
            boolean z = zv4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(gl.M(z ? 14.0f : 16.0f), gl.M(16.0f), gl.M(8.0f), gl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(gl.o());
            textView.setText(zv4Var.getTitle());
            b6Var.addView(textView, uxe.d(-1, -1.0f, nr7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            zv4Var.l0 = b6Var;
            vv4Var = b6Var;
        } else {
            vv4Var = new vv4(zv4Var.getContext(), zv4Var.b, zv4Var.P, zv4Var.N);
        }
        return new db9(vv4Var);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        zv4 zv4Var = this.c;
        ArrayList arrayList = zv4Var.k0;
        if (yc9Var.f == 2) {
            vv4 vv4Var = (vv4) yc9Var.a;
            Object obj = vv4Var.T;
            if (!(obj instanceof sr6)) {
                vv4Var.f(-1, false, false);
            } else {
                vv4Var.f(arrayList.indexOf((sr6) obj), !arrayList.isEmpty() || zv4Var.R, false);
            }
        }
    }
}
