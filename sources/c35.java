// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class c35 extends co9 {
    public final /* synthetic */ i35 c;

    public c35(i35 i35Var) {
        this.c = i35Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 2;
    }

    @Override // co9
    public final String F(int i) {
        a27 a27Var;
        int i2 = i - 2;
        i35 i35Var = this.c;
        ArrayList arrayList = i35Var.f0;
        if (i35Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (i35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return xo6.e0(((bsb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = i35Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (a27Var = (a27) i35Var.j0.get(i2)) == null) {
            return null;
        }
        long j = a27Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return xo6.e0(j, true);
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int e = e();
        float width = (uo9Var.getWidth() - uo9Var.getPaddingLeft()) - uo9Var.getPaddingRight();
        i35 i35Var = this.c;
        w52 w52Var = i35Var.e;
        float f2 = w52Var.J;
        int i = (int) (((int) (width / f2)) * i35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (cn.Y1(f, 0, Math.max(0, r1 - ((cn.q.y - uo9Var.getPaddingTop()) - uo9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, w52Var.J * round) + 2;
        iArr[1] = uo9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // co9
    public final float H(uo9 uo9Var) {
        int e = e();
        float width = (uo9Var.getWidth() - uo9Var.getPaddingLeft()) - uo9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, uo9Var.computeVerticalScrollOffset() - r4.getPadding()) - uo9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (cn.q.y - uo9Var.getPaddingTop()));
    }

    @Override // zo9
    public final int b() {
        return e() + 3;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // zo9
    public final int e() {
        i35 i35Var = this.c;
        List list = i35Var.j0;
        int size = list == null ? 0 : list.size();
        return i35Var.g0 ? size + 1 : i35Var.h0 ? i35Var.f0.size() + size : size;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        i35 i35Var = this.c;
        ArrayList arrayList = i35Var.n0;
        ArrayList arrayList2 = i35Var.f0;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            ((f35) view).a = i == 0 ? i35Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            e35 e35Var = (e35) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            e35Var.b0 = z;
            e35Var.c0 = z2;
            e35Var.Q = new b35(this, e35Var, b);
            e35Var.R = new b35(this, e35Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (i35Var.g0) {
                if (i3 == 0) {
                    e35Var.f(-1, false, false);
                    e35Var.e(arrayList2.size(), (bsb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (i35Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    e35Var.f(-1, false, false);
                    e35Var.e(0, (bsb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = i35Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            a27 a27Var = (a27) i35Var.j0.get(i3);
            e35Var.f(arrayList.indexOf(a27Var), !arrayList.isEmpty() || i35Var.U, e35Var.W == a27Var);
            e35Var.W = a27Var;
            e35Var.g((a27Var == null || !a27Var.b || a27Var.d()) ? null : cn.h0(a27Var.E, false, false));
            e35Var.J = null;
            if (a27Var == null) {
                e35Var.S = null;
            } else if (a27Var.b) {
                e35Var.S = xo6.M0(2131753886, null) + ", " + xo6.z(a27Var.E);
            } else {
                e35Var.S = xo6.M0(2131753901, null);
            }
            e35Var.b(a27Var);
            e35Var.invalidate();
            if (i35Var.Q) {
                e35Var.M.setOnClickListener(new b0(this, a27Var, e35Var, (byte) 29));
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View e35Var;
        i35 i35Var = this.c;
        if (i == 0) {
            e35Var = new f35(i35Var, i35Var.getContext());
        } else if (i == 1) {
            Context context = i35Var.getContext();
            boolean z = i35Var.P;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(cn.M(z ? 14.0f : 16.0f), cn.M(16.0f), cn.M(8.0f), cn.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(cn.o());
            textView.setText(i35Var.getTitle());
            b6Var.addView(textView, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            i35Var.o0 = b6Var;
            e35Var = b6Var;
        } else {
            e35Var = new e35(i35Var.getContext(), i35Var.b, i35Var.S, i35Var.Q);
        }
        return new eo9(e35Var);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        i35 i35Var = this.c;
        ArrayList arrayList = i35Var.n0;
        if (vp9Var.f == 2) {
            e35 e35Var = (e35) vp9Var.a;
            Object obj = e35Var.W;
            if (!(obj instanceof a27)) {
                e35Var.f(-1, false, false);
            } else {
                e35Var.f(arrayList.indexOf((a27) obj), !arrayList.isEmpty() || i35Var.U, false);
            }
        }
    }
}
