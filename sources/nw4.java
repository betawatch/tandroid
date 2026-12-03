// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nw4 extends ub9 {
    public final /* synthetic */ tw4 c;

    public nw4(tw4 tw4Var) {
        this.c = tw4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 2;
    }

    @Override // ub9
    public final String F(int i) {
        ms6 ms6Var;
        int i2 = i - 2;
        tw4 tw4Var = this.c;
        ArrayList arrayList = tw4Var.c0;
        if (tw4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (tw4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return qf6.e0(((wdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = tw4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (ms6Var = (ms6) tw4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = ms6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return qf6.e0(j, true);
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int e = e();
        float width = (mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight();
        tw4 tw4Var = this.c;
        yr0 yr0Var = tw4Var.e;
        float f2 = yr0Var.J;
        int i = (int) (((int) (width / f2)) * tw4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float W1 = (pl.W1(f, 0, Math.max(0, r1 - ((pl.q.y - mc9Var.getPaddingTop()) - mc9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(W1);
        iArr[0] = Math.max(0, yr0Var.J * round) + 2;
        iArr[1] = mc9Var.getPaddingTop() + ((int) ((W1 - round) * i));
    }

    @Override // ub9
    public final float H(mc9 mc9Var) {
        int e = e();
        float width = (mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, mc9Var.computeVerticalScrollOffset() - r4.getPadding()) - mc9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (pl.q.y - mc9Var.getPaddingTop()));
    }

    @Override // sc9
    public final int b() {
        return e() + 3;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // sc9
    public final int e() {
        tw4 tw4Var = this.c;
        List list = tw4Var.g0;
        int size = list == null ? 0 : list.size();
        return tw4Var.d0 ? size + 1 : tw4Var.e0 ? tw4Var.c0.size() + size : size;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        tw4 tw4Var = this.c;
        ArrayList arrayList = tw4Var.k0;
        ArrayList arrayList2 = tw4Var.c0;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            ((qw4) view).a = i == 0 ? tw4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            pw4 pw4Var = (pw4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            pw4Var.V = z;
            pw4Var.W = z2;
            pw4Var.N = new mw4(this, pw4Var, b);
            pw4Var.O = new mw4(this, pw4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (tw4Var.d0) {
                if (i3 == 0) {
                    pw4Var.f(-1, false, false);
                    pw4Var.e(arrayList2.size(), (wdb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (tw4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    pw4Var.f(-1, false, false);
                    pw4Var.e(0, (wdb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = tw4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            ms6 ms6Var = (ms6) tw4Var.g0.get(i3);
            pw4Var.f(arrayList.indexOf(ms6Var), !arrayList.isEmpty() || tw4Var.R, pw4Var.T == ms6Var);
            pw4Var.T = ms6Var;
            pw4Var.g((ms6Var == null || !ms6Var.b || ms6Var.d()) ? null : pl.h0(ms6Var.E, false, false));
            pw4Var.G = null;
            if (ms6Var == null) {
                pw4Var.P = null;
            } else if (ms6Var.b) {
                pw4Var.P = qf6.M0(2131753918, null) + ", " + qf6.z(ms6Var.E);
            } else {
                pw4Var.P = qf6.M0(2131753933, null);
            }
            pw4Var.b(ms6Var);
            pw4Var.invalidate();
            if (tw4Var.N) {
                pw4Var.J.setOnClickListener(new c0(this, ms6Var, pw4Var, (byte) 29));
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View pw4Var;
        tw4 tw4Var = this.c;
        if (i == 0) {
            pw4Var = new qw4(tw4Var, tw4Var.getContext());
        } else if (i == 1) {
            Context context = tw4Var.getContext();
            boolean z = tw4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(pl.M(z ? 14.0f : 16.0f), pl.M(16.0f), pl.M(8.0f), pl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pl.o());
            textView.setText(tw4Var.getTitle());
            b6Var.addView(textView, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            tw4Var.l0 = b6Var;
            pw4Var = b6Var;
        } else {
            pw4Var = new pw4(tw4Var.getContext(), tw4Var.b, tw4Var.P, tw4Var.N);
        }
        return new wb9(pw4Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        tw4 tw4Var = this.c;
        ArrayList arrayList = tw4Var.k0;
        if (pd9Var.f == 2) {
            pw4 pw4Var = (pw4) pd9Var.a;
            Object obj = pw4Var.T;
            if (!(obj instanceof ms6)) {
                pw4Var.f(-1, false, false);
            } else {
                pw4Var.f(arrayList.indexOf((ms6) obj), !arrayList.isEmpty() || tw4Var.R, false);
            }
        }
    }
}
