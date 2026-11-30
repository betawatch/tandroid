// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nu4 extends t89 {
    public final /* synthetic */ tu4 c;

    public nu4(tu4 tu4Var) {
        this.c = tu4Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 2;
    }

    @Override // t89
    public final String F(int i) {
        rp6 rp6Var;
        int i2 = i - 2;
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.c0;
        if (tu4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (tu4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return sc6.e0(((rab) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        ArrayList arrayList2 = tu4Var.g0;
        if (arrayList2 == null || i2 < 0 || i2 >= arrayList2.size() || (rp6Var = (rp6) tu4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = rp6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return sc6.e0(j, true);
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        int e = e();
        float width = (l99Var.getWidth() - l99Var.getPaddingLeft()) - l99Var.getPaddingRight();
        tu4 tu4Var = this.c;
        ar0 ar0Var = tu4Var.e;
        float f2 = ar0Var.J;
        int i = (int) (((int) (width / f2)) * tu4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (gl.V1(f, 0, Math.max(0, r1 - ((gl.q.y - l99Var.getPaddingTop()) - l99Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, ar0Var.J * round) + 2;
        iArr[1] = l99Var.getPaddingTop() + ((int) ((V1 - round) * i));
    }

    @Override // t89
    public final float H(l99 l99Var) {
        int e = e();
        float width = (l99Var.getWidth() - l99Var.getPaddingLeft()) - l99Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, l99Var.computeVerticalScrollOffset() - r4.getPadding()) - l99Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (gl.q.y - l99Var.getPaddingTop()));
    }

    @Override // r99
    public final int b() {
        return e() + 3;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // r99
    public final int e() {
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.g0;
        int size = arrayList == null ? 0 : arrayList.size();
        return tu4Var.d0 ? size + 1 : tu4Var.e0 ? tu4Var.c0.size() + size : size;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.i0;
        ArrayList arrayList2 = tu4Var.c0;
        int i2 = na9Var.f;
        View view = na9Var.a;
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
            pu4Var.V = z;
            pu4Var.W = z2;
            pu4Var.N = new mu4(this, pu4Var, b);
            pu4Var.O = new mu4(this, pu4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (tu4Var.d0) {
                if (i3 == 0) {
                    pu4Var.f(-1, false, false);
                    pu4Var.e(arrayList2.size(), (rab) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (tu4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    pu4Var.f(-1, false, false);
                    pu4Var.e(0, (rab) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            ArrayList arrayList3 = tu4Var.g0;
            if (arrayList3 == null || i3 < 0 || i3 >= arrayList3.size()) {
                return;
            }
            rp6 rp6Var = (rp6) tu4Var.g0.get(i3);
            pu4Var.f(arrayList.indexOf(rp6Var), !arrayList.isEmpty() || tu4Var.R, pu4Var.T == rp6Var);
            pu4Var.T = rp6Var;
            pu4Var.g((rp6Var == null || !rp6Var.b || rp6Var.d()) ? null : gl.h0(rp6Var.E, false, false));
            pu4Var.G = null;
            if (rp6Var == null) {
                pu4Var.P = null;
            } else if (rp6Var.b) {
                pu4Var.P = sc6.M0(2131753918, null) + ", " + sc6.z(rp6Var.E);
            } else {
                pu4Var.P = sc6.M0(2131753933, null);
            }
            pu4Var.b(rp6Var);
            pu4Var.invalidate();
            if (tu4Var.N) {
                pu4Var.J.setOnClickListener(new c0(this, rp6Var, pu4Var, (byte) 29));
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View pu4Var;
        tu4 tu4Var = this.c;
        if (i == 0) {
            pu4Var = new qu4(tu4Var, tu4Var.getContext());
        } else if (i == 1) {
            Context context = tu4Var.getContext();
            boolean z = tu4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(gl.M(z ? 14.0f : 16.0f), gl.M(16.0f), gl.M(8.0f), gl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(gl.o());
            textView.setText(tu4Var.getTitle());
            b6Var.addView(textView, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            tu4Var.j0 = b6Var;
            pu4Var = b6Var;
        } else {
            pu4Var = new pu4(tu4Var.getContext(), tu4Var.b, tu4Var.P, tu4Var.N);
        }
        return new v89(pu4Var);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.i0;
        if (na9Var.f == 2) {
            pu4 pu4Var = (pu4) na9Var.a;
            Object obj = pu4Var.T;
            if (!(obj instanceof rp6)) {
                pu4Var.f(-1, false, false);
            } else {
                pu4Var.f(arrayList.indexOf((rp6) obj), !arrayList.isEmpty() || tu4Var.R, false);
            }
        }
    }
}
