// default package

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g71 implements te, vy5, mia, p79, s84 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b81 b;

    public /* synthetic */ g71(b81 b81Var, byte b) {
        this.a = b;
        this.b = b81Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        byte b = this.a;
        b81 b81Var = this.b;
        switch (b) {
            case 4:
                b81Var.A0(f);
                break;
            default:
                b81Var.H0();
                b81Var.fragmentView.invalidate();
                break;
        }
    }

    @Override // vy5
    public final void a(int i) {
        pm.a4(this.b.b);
    }

    @Override // mia
    public final int b() {
        return this.b.V;
    }

    @Override // s84
    public final void f0(float f, int i) {
        byte b = this.a;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        ce0 ce0Var;
        b81 b81Var = this.b;
        ArrayList arrayList = b81Var.j0;
        if (b81Var.getParentActivity() == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        w71 w71Var = (w71) arrayList.get(i);
        int i2 = 0;
        byte b = 1;
        if (w71Var.a == 11 && (view instanceof gg2)) {
            int i3 = w71Var.f;
            if (i3 < 0) {
                b81Var.P = !b81Var.P;
                b81Var.I0(true);
                b81Var.G0();
                return;
            }
            boolean[] zArr = b81Var.d;
            if (i3 < 0) {
                b81Var.E0(view);
                return;
            }
            if (zArr[i3]) {
                int i4 = 0;
                for (int i5 = 0; i5 < 10; i5++) {
                    if (zArr[i5] && b81Var.D0(i5) > 0) {
                        i4++;
                    }
                }
                if (i4 <= 1) {
                    yx0.H.a();
                    pm.F3(-3.0f, view, null);
                    return;
                }
            }
            int i6 = w71Var.f;
            boolean z = !zArr[i6];
            zArr[i6] = z;
            ((gg2) view).c(z, true);
            if (w71Var.i) {
                while (true) {
                    if (i2 >= b81Var.b.getChildCount()) {
                        break;
                    }
                    View childAt = b81Var.b.getChildAt(i2);
                    if (childAt instanceof gg2) {
                        b81Var.b.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && U < arrayList.size() && ((w71) arrayList.get(U)).f < 0) {
                            ((gg2) childAt).c(b81Var.w0(), true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            b81Var.G0();
            return;
        }
        if (w71Var.c >= 0) {
            yy5 yy5Var = new yy5(b81Var, view.getContext());
            o8 N = sk.N(b81Var, yy5Var, view, f, f2);
            int i7 = ((w71) arrayList.get(i)).c;
            yy5Var.g0 = i7;
            FrameLayout frameLayout = yy5Var.l0;
            c8 c8Var = yy5Var.c0;
            x76 x76Var = yy5Var.a0;
            xy5 xy5Var = yy5Var.f0;
            c8 c8Var2 = yy5Var.d0;
            if (i7 == 3) {
                c8Var2.setVisibility(0);
                c8Var.setVisibility(8);
                frameLayout.setVisibility(8);
                xy5Var.setVisibility(8);
                x76Var.setVisibility(8);
            } else {
                c8Var2.setVisibility(8);
                c8Var.setVisibility(0);
                frameLayout.setVisibility(0);
                xy5Var.setVisibility(0);
                x76Var.setVisibility(0);
            }
            ArrayList d = yy5Var.h0.d(i7);
            yy5Var.j0 = d;
            boolean isEmpty = d.isEmpty();
            e eVar = yy5Var.k0;
            if (isEmpty) {
                nka nkaVar = xy5Var.a;
                ce0 ce0Var2 = xy5Var.b;
                nkaVar.l(md6.M0(2131754468, null), false);
                xy5Var.a.setRightPadding(pm.M(8.0f));
                ce0Var2.b(0, eVar.getCurrentAccount(), null);
                ce0Var2.b(1, eVar.getCurrentAccount(), null);
                ce0Var2.b(2, eVar.getCurrentAccount(), null);
                ce0Var2.a(false);
            } else {
                int min = Math.min(3, yy5Var.j0.size());
                xy5Var.a.setRightPadding(pm.M((Math.max(0, min - 1) * 12) + 64));
                xy5Var.a.l(md6.G(yy5Var.j0.size(), "ExceptionShort", Integer.valueOf(yy5Var.j0.size())), false);
                int i8 = 0;
                while (true) {
                    ce0Var = xy5Var.b;
                    if (i8 >= min) {
                        break;
                    }
                    ce0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((w61) yy5Var.j0.get(i8)).a));
                    i8++;
                }
                ce0Var.a(false);
            }
            yy5Var.b0.setVisibility(8);
            x76Var.setVisibility(8);
            yy5Var.g();
            yy5Var.setParentWindow(N);
            yy5Var.setCallback(new g71(b81Var, b));
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        b81 b81Var = this.b;
        f81 f81Var = b81Var.h0;
        LongSparseArray longSparseArray = f81Var.c;
        u71 u71Var = new u71(0L);
        Iterator it = f81Var.j.iterator();
        while (it.hasNext()) {
            e81 e81Var = (e81) it.next();
            u71Var.a(e81Var, e81Var.d);
            u71 u71Var2 = (u71) longSparseArray.get(e81Var.b);
            if (u71Var2 != null) {
                u71Var2.b(e81Var);
                if (u71Var2.c <= 0) {
                    longSparseArray.remove(e81Var.b);
                    f81Var.b.remove(u71Var2);
                }
                ArrayList e = f81Var.e(e81Var.d);
                if (e != null) {
                    e.remove(e81Var);
                }
            }
        }
        if (u71Var.c > 0) {
            b81Var.l0(u71Var, null, null);
        }
        b81Var.h0.d();
        m71 m71Var = b81Var.Q;
        if (m71Var != null) {
            m71Var.d();
            b81Var.Q.f(false);
        }
        b81Var.I0(true);
        b81Var.G0();
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
