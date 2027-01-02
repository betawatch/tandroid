// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class nu4 extends i79 {
    public final /* synthetic */ tu4 c;

    public nu4(tu4 tu4Var) {
        this.c = tu4Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 2;
    }

    @Override // i79
    public final String F(int i) {
        vp6 vp6Var;
        int i2 = i - 2;
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.f0;
        if (tu4Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (tu4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return md6.e0(((s5b) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = tu4Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (vp6Var = (vp6) tu4Var.j0.get(i2)) == null) {
            return null;
        }
        long j = vp6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return md6.e0(j, true);
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        int e = e();
        float width = (a89Var.getWidth() - a89Var.getPaddingLeft()) - a89Var.getPaddingRight();
        tu4 tu4Var = this.c;
        b22 b22Var = tu4Var.e;
        float f2 = b22Var.J;
        int i = (int) (((int) (width / f2)) * tu4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (pm.Y1(f, 0, Math.max(0, r1 - ((pm.q.y - a89Var.getPaddingTop()) - a89Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, b22Var.J * round) + 2;
        iArr[1] = a89Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // i79
    public final float H(a89 a89Var) {
        int e = e();
        float width = (a89Var.getWidth() - a89Var.getPaddingLeft()) - a89Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, a89Var.computeVerticalScrollOffset() - r4.getPadding()) - a89Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (pm.q.y - a89Var.getPaddingTop()));
    }

    @Override // d89
    public final int b() {
        return e() + 3;
    }

    @Override // d89
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // d89
    public final int e() {
        tu4 tu4Var = this.c;
        List list = tu4Var.j0;
        int size = list == null ? 0 : list.size();
        return tu4Var.g0 ? size + 1 : tu4Var.h0 ? tu4Var.f0.size() + size : size;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.n0;
        ArrayList arrayList2 = tu4Var.f0;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            ((qu4) view).a = i == 0 ? tu4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            pu4 pu4Var = (pu4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            pu4Var.b0 = z;
            pu4Var.c0 = z2;
            pu4Var.Q = new mu4(this, pu4Var, b);
            pu4Var.R = new mu4(this, pu4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (tu4Var.g0) {
                if (i3 == 0) {
                    pu4Var.f(-1, false, false);
                    pu4Var.e(arrayList2.size(), (s5b) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (tu4Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    pu4Var.f(-1, false, false);
                    pu4Var.e(0, (s5b) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = tu4Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            vp6 vp6Var = (vp6) tu4Var.j0.get(i3);
            pu4Var.f(arrayList.indexOf(vp6Var), !arrayList.isEmpty() || tu4Var.U, pu4Var.W == vp6Var);
            pu4Var.W = vp6Var;
            pu4Var.g((vp6Var == null || !vp6Var.b || vp6Var.d()) ? null : pm.h0(vp6Var.E, false, false));
            pu4Var.J = null;
            if (vp6Var == null) {
                pu4Var.S = null;
            } else if (vp6Var.b) {
                pu4Var.S = md6.M0(2131753886, null) + ", " + md6.z(vp6Var.E);
            } else {
                pu4Var.S = md6.M0(2131753901, null);
            }
            pu4Var.b(vp6Var);
            pu4Var.invalidate();
            if (tu4Var.Q) {
                pu4Var.M.setOnClickListener(new b0(this, vp6Var, pu4Var, (byte) 29));
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View pu4Var;
        tu4 tu4Var = this.c;
        if (i == 0) {
            pu4Var = new qu4(tu4Var, tu4Var.getContext());
        } else if (i == 1) {
            Context context = tu4Var.getContext();
            boolean z = tu4Var.P;
            c6 c6Var = new c6(context, (byte) 17);
            c6Var.setPadding(pm.M(z ? 14.0f : 16.0f), pm.M(16.0f), pm.M(8.0f), pm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pm.o());
            textView.setText(tu4Var.getTitle());
            c6Var.addView(textView, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            tu4Var.o0 = c6Var;
            pu4Var = c6Var;
        } else {
            pu4Var = new pu4(tu4Var.getContext(), tu4Var.b, tu4Var.S, tu4Var.Q);
        }
        return new k79(pu4Var);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.n0;
        if (z89Var.f == 2) {
            pu4 pu4Var = (pu4) z89Var.a;
            Object obj = pu4Var.W;
            if (!(obj instanceof vp6)) {
                pu4Var.f(-1, false, false);
            } else {
                pu4Var.f(arrayList.indexOf((vp6) obj), !arrayList.isEmpty() || tu4Var.U, false);
            }
        }
    }
}
