// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class hw4 extends za9 {
    public final /* synthetic */ nw4 c;

    public hw4(nw4 nw4Var) {
        this.c = nw4Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f == 2;
    }

    @Override // za9
    public final String F(int i) {
        ds6 ds6Var;
        int i2 = i - 2;
        nw4 nw4Var = this.c;
        ArrayList arrayList = nw4Var.f0;
        if (nw4Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (nw4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return rf6.e0(((bbb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = nw4Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (ds6Var = (ds6) nw4Var.j0.get(i2)) == null) {
            return null;
        }
        long j = ds6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return rf6.e0(j, true);
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int e = e();
        float width = (rb9Var.getWidth() - rb9Var.getPaddingLeft()) - rb9Var.getPaddingRight();
        nw4 nw4Var = this.c;
        o22 o22Var = nw4Var.e;
        float f2 = o22Var.J;
        int i = (int) (((int) (width / f2)) * nw4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (pm.Y1(f, 0, Math.max(0, r1 - ((pm.q.y - rb9Var.getPaddingTop()) - rb9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, o22Var.J * round) + 2;
        iArr[1] = rb9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // za9
    public final float H(rb9 rb9Var) {
        int e = e();
        float width = (rb9Var.getWidth() - rb9Var.getPaddingLeft()) - rb9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, rb9Var.computeVerticalScrollOffset() - r4.getPadding()) - rb9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (pm.q.y - rb9Var.getPaddingTop()));
    }

    @Override // vb9
    public final int b() {
        return e() + 3;
    }

    @Override // vb9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // vb9
    public final int e() {
        nw4 nw4Var = this.c;
        List list = nw4Var.j0;
        int size = list == null ? 0 : list.size();
        return nw4Var.g0 ? size + 1 : nw4Var.h0 ? nw4Var.f0.size() + size : size;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        nw4 nw4Var = this.c;
        ArrayList arrayList = nw4Var.n0;
        ArrayList arrayList2 = nw4Var.f0;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            ((kw4) view).a = i == 0 ? nw4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            jw4 jw4Var = (jw4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            jw4Var.b0 = z;
            jw4Var.c0 = z2;
            jw4Var.Q = new gw4(this, jw4Var, b);
            jw4Var.R = new gw4(this, jw4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (nw4Var.g0) {
                if (i3 == 0) {
                    jw4Var.f(-1, false, false);
                    jw4Var.e(arrayList2.size(), (bbb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (nw4Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    jw4Var.f(-1, false, false);
                    jw4Var.e(0, (bbb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = nw4Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            ds6 ds6Var = (ds6) nw4Var.j0.get(i3);
            jw4Var.f(arrayList.indexOf(ds6Var), !arrayList.isEmpty() || nw4Var.U, jw4Var.W == ds6Var);
            jw4Var.W = ds6Var;
            jw4Var.g((ds6Var == null || !ds6Var.b || ds6Var.d()) ? null : pm.h0(ds6Var.E, false, false));
            jw4Var.J = null;
            if (ds6Var == null) {
                jw4Var.S = null;
            } else if (ds6Var.b) {
                jw4Var.S = rf6.M0(2131753886, null) + ", " + rf6.z(ds6Var.E);
            } else {
                jw4Var.S = rf6.M0(2131753901, null);
            }
            jw4Var.b(ds6Var);
            jw4Var.invalidate();
            if (nw4Var.Q) {
                jw4Var.M.setOnClickListener(new b0(this, ds6Var, jw4Var, (byte) 29));
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View jw4Var;
        nw4 nw4Var = this.c;
        if (i == 0) {
            jw4Var = new kw4(nw4Var, nw4Var.getContext());
        } else if (i == 1) {
            Context context = nw4Var.getContext();
            boolean z = nw4Var.P;
            c6 c6Var = new c6(context, (byte) 17);
            c6Var.setPadding(pm.M(z ? 14.0f : 16.0f), pm.M(16.0f), pm.M(8.0f), pm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pm.o());
            textView.setText(nw4Var.getTitle());
            c6Var.addView(textView, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            nw4Var.o0 = c6Var;
            jw4Var = c6Var;
        } else {
            jw4Var = new jw4(nw4Var.getContext(), nw4Var.b, nw4Var.S, nw4Var.Q);
        }
        return new bb9(jw4Var);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        nw4 nw4Var = this.c;
        ArrayList arrayList = nw4Var.n0;
        if (rc9Var.f == 2) {
            jw4 jw4Var = (jw4) rc9Var.a;
            Object obj = jw4Var.W;
            if (!(obj instanceof ds6)) {
                jw4Var.f(-1, false, false);
            } else {
                jw4Var.f(arrayList.indexOf((ds6) obj), !arrayList.isEmpty() || nw4Var.U, false);
            }
        }
    }
}
