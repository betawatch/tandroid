// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v25 extends xm9 {
    public final /* synthetic */ b35 c;

    public v25(b35 b35Var) {
        this.c = b35Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 2;
    }

    @Override // xm9
    public final String F(int i) {
        f17 f17Var;
        int i2 = i - 2;
        b35 b35Var = this.c;
        ArrayList arrayList = b35Var.f0;
        if (b35Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (b35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return oo6.e0(((vqb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = b35Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (f17Var = (f17) b35Var.j0.get(i2)) == null) {
            return null;
        }
        long j = f17Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return oo6.e0(j, true);
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        int e = e();
        float width = (pn9Var.getWidth() - pn9Var.getPaddingLeft()) - pn9Var.getPaddingRight();
        b35 b35Var = this.c;
        o52 o52Var = b35Var.e;
        float f2 = o52Var.J;
        int i = (int) (((int) (width / f2)) * b35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (an.Y1(f, 0, Math.max(0, r1 - ((an.q.y - pn9Var.getPaddingTop()) - pn9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, o52Var.J * round) + 2;
        iArr[1] = pn9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // xm9
    public final float H(pn9 pn9Var) {
        int e = e();
        float width = (pn9Var.getWidth() - pn9Var.getPaddingLeft()) - pn9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, pn9Var.computeVerticalScrollOffset() - r4.getPadding()) - pn9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (an.q.y - pn9Var.getPaddingTop()));
    }

    @Override // un9
    public final int b() {
        return e() + 3;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // un9
    public final int e() {
        b35 b35Var = this.c;
        List list = b35Var.j0;
        int size = list == null ? 0 : list.size();
        return b35Var.g0 ? size + 1 : b35Var.h0 ? b35Var.f0.size() + size : size;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        b35 b35Var = this.c;
        ArrayList arrayList = b35Var.n0;
        ArrayList arrayList2 = b35Var.f0;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            ((y25) view).a = i == 0 ? b35Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            x25 x25Var = (x25) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            x25Var.b0 = z;
            x25Var.c0 = z2;
            x25Var.Q = new u25(this, x25Var, b);
            x25Var.R = new u25(this, x25Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (b35Var.g0) {
                if (i3 == 0) {
                    x25Var.f(-1, false, false);
                    x25Var.e(arrayList2.size(), (vqb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (b35Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    x25Var.f(-1, false, false);
                    x25Var.e(0, (vqb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = b35Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            f17 f17Var = (f17) b35Var.j0.get(i3);
            x25Var.f(arrayList.indexOf(f17Var), !arrayList.isEmpty() || b35Var.U, x25Var.W == f17Var);
            x25Var.W = f17Var;
            x25Var.g((f17Var == null || !f17Var.b || f17Var.d()) ? null : an.h0(f17Var.E, false, false));
            x25Var.J = null;
            if (f17Var == null) {
                x25Var.S = null;
            } else if (f17Var.b) {
                x25Var.S = oo6.M0(2131753886, null) + ", " + oo6.z(f17Var.E);
            } else {
                x25Var.S = oo6.M0(2131753901, null);
            }
            x25Var.b(f17Var);
            x25Var.invalidate();
            if (b35Var.Q) {
                x25Var.M.setOnClickListener(new b0(this, f17Var, x25Var, (byte) 29));
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View x25Var;
        b35 b35Var = this.c;
        if (i == 0) {
            x25Var = new y25(b35Var, b35Var.getContext());
        } else if (i == 1) {
            Context context = b35Var.getContext();
            boolean z = b35Var.P;
            b6 b6Var = new b6(context, (byte) 16);
            b6Var.setPadding(an.M(z ? 14.0f : 16.0f), an.M(16.0f), an.M(8.0f), an.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(an.o());
            textView.setText(b35Var.getTitle());
            b6Var.addView(textView, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            b35Var.o0 = b6Var;
            x25Var = b6Var;
        } else {
            x25Var = new x25(b35Var.getContext(), b35Var.b, b35Var.S, b35Var.Q);
        }
        return new zm9(x25Var);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        b35 b35Var = this.c;
        ArrayList arrayList = b35Var.n0;
        if (qo9Var.f == 2) {
            x25 x25Var = (x25) qo9Var.a;
            Object obj = x25Var.W;
            if (!(obj instanceof f17)) {
                x25Var.f(-1, false, false);
            } else {
                x25Var.f(arrayList.indexOf((f17) obj), !arrayList.isEmpty() || b35Var.U, false);
            }
        }
    }
}
