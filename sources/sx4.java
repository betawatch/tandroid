// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sx4 extends if9 {
    public final /* synthetic */ yx4 c;

    public sx4(yx4 yx4Var) {
        this.c = yx4Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 2;
    }

    @Override // if9
    public final String F(int i) {
        qu6 qu6Var;
        int i2 = i - 2;
        yx4 yx4Var = this.c;
        ArrayList arrayList = yx4Var.c0;
        if (yx4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (yx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return fi6.e0(((whb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = yx4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (qu6Var = (qu6) yx4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = qu6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return fi6.e0(j, true);
    }

    @Override // if9
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int e = e();
        float width = (ag9Var.getWidth() - ag9Var.getPaddingLeft()) - ag9Var.getPaddingRight();
        yx4 yx4Var = this.c;
        js0 js0Var = yx4Var.e;
        float f2 = js0Var.J;
        int i = (int) (((int) (width / f2)) * yx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, r1 - ((bm.q.y - ag9Var.getPaddingTop()) - ag9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = ag9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // if9
    public final float H(ag9 ag9Var) {
        int e = e();
        float width = (ag9Var.getWidth() - ag9Var.getPaddingLeft()) - ag9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, ag9Var.computeVerticalScrollOffset() - r4.getPadding()) - ag9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (bm.q.y - ag9Var.getPaddingTop()));
    }

    @Override // fg9
    public final int b() {
        return e() + 3;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // fg9
    public final int e() {
        yx4 yx4Var = this.c;
        List list = yx4Var.g0;
        int size = list == null ? 0 : list.size();
        return yx4Var.d0 ? size + 1 : yx4Var.e0 ? yx4Var.c0.size() + size : size;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        yx4 yx4Var = this.c;
        ArrayList arrayList = yx4Var.k0;
        ArrayList arrayList2 = yx4Var.c0;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            ((vx4) view).a = i == 0 ? yx4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            ux4 ux4Var = (ux4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            ux4Var.V = z;
            ux4Var.W = z2;
            ux4Var.N = new qx4(this, ux4Var, b);
            ux4Var.O = new qx4(this, ux4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (yx4Var.d0) {
                if (i3 == 0) {
                    ux4Var.f(-1, false, false);
                    ux4Var.e(arrayList2.size(), (whb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (yx4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    ux4Var.f(-1, false, false);
                    ux4Var.e(0, (whb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = yx4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            qu6 qu6Var = (qu6) yx4Var.g0.get(i3);
            ux4Var.f(arrayList.indexOf(qu6Var), !arrayList.isEmpty() || yx4Var.R, ux4Var.T == qu6Var);
            ux4Var.T = qu6Var;
            ux4Var.g((qu6Var == null || !qu6Var.b || qu6Var.d()) ? null : bm.h0(qu6Var.E, false, false));
            ux4Var.G = null;
            if (qu6Var == null) {
                ux4Var.P = null;
            } else if (qu6Var.b) {
                ux4Var.P = fi6.M0(2131753918, null) + ", " + fi6.z(qu6Var.E);
            } else {
                ux4Var.P = fi6.M0(2131753933, null);
            }
            ux4Var.b(qu6Var);
            ux4Var.invalidate();
            if (yx4Var.N) {
                ux4Var.J.setOnClickListener(new rx4(this, qu6Var, ux4Var, b));
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View ux4Var;
        yx4 yx4Var = this.c;
        if (i == 0) {
            ux4Var = new vx4(yx4Var, yx4Var.getContext());
        } else if (i == 1) {
            Context context = yx4Var.getContext();
            boolean z = yx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(bm.M(z ? 14.0f : 16.0f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(yx4Var.getTitle());
            b6Var.addView(textView, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            yx4Var.l0 = b6Var;
            ux4Var = b6Var;
        } else {
            ux4Var = new ux4(yx4Var.getContext(), yx4Var.b, yx4Var.P, yx4Var.N);
        }
        return new kf9(ux4Var);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        yx4 yx4Var = this.c;
        ArrayList arrayList = yx4Var.k0;
        if (bh9Var.f == 2) {
            ux4 ux4Var = (ux4) bh9Var.a;
            Object obj = ux4Var.T;
            if (!(obj instanceof qu6)) {
                ux4Var.f(-1, false, false);
            } else {
                ux4Var.f(arrayList.indexOf((qu6) obj), !arrayList.isEmpty() || yx4Var.R, false);
            }
        }
    }
}
