// default package

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b91 implements ve, ca6, h2b, en9, zf4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;

    public /* synthetic */ b91(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        byte b = this.a;
        w91 w91Var = this.b;
        switch (b) {
            case 4:
                w91Var.A0(f);
                break;
            default:
                w91Var.H0();
                w91Var.fragmentView.invalidate();
                break;
        }
    }

    @Override // ca6
    public final void a(int i) {
        an.a4(this.b.b);
    }

    @Override // h2b
    public final int b() {
        return this.b.V;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        bf0 bf0Var;
        w91 w91Var = this.b;
        ArrayList arrayList = w91Var.j0;
        if (w91Var.getParentActivity() == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        r91 r91Var = (r91) arrayList.get(i);
        int i2 = 0;
        byte b = 1;
        if (r91Var.a == 11 && (view instanceof zk2)) {
            int i3 = r91Var.f;
            if (i3 < 0) {
                w91Var.P = !w91Var.P;
                w91Var.I0(true);
                w91Var.G0();
                return;
            }
            boolean[] zArr = w91Var.d;
            if (i3 < 0) {
                w91Var.E0(view);
                return;
            }
            if (zArr[i3]) {
                int i4 = 0;
                for (int i5 = 0; i5 < 10; i5++) {
                    if (zArr[i5] && w91Var.D0(i5) > 0) {
                        i4++;
                    }
                }
                if (i4 <= 1) {
                    oz0.H.a();
                    an.F3(-3.0f, view, null);
                    return;
                }
            }
            int i6 = r91Var.f;
            boolean z = !zArr[i6];
            zArr[i6] = z;
            ((zk2) view).c(z, true);
            if (r91Var.i) {
                while (true) {
                    if (i2 >= w91Var.b.getChildCount()) {
                        break;
                    }
                    View childAt = w91Var.b.getChildAt(i2);
                    if (childAt instanceof zk2) {
                        w91Var.b.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && U < arrayList.size() && ((r91) arrayList.get(U)).f < 0) {
                            ((zk2) childAt).c(w91Var.w0(), true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            w91Var.G0();
            return;
        }
        if (r91Var.c >= 0) {
            fa6 fa6Var = new fa6(w91Var, view.getContext());
            o8 N = dl.N(w91Var, fa6Var, view, f, f2);
            int i7 = ((r91) arrayList.get(i)).c;
            fa6Var.g0 = i7;
            FrameLayout frameLayout = fa6Var.l0;
            c8 c8Var = fa6Var.c0;
            nj6 nj6Var = fa6Var.a0;
            ea6 ea6Var = fa6Var.f0;
            c8 c8Var2 = fa6Var.d0;
            if (i7 == 3) {
                c8Var2.setVisibility(0);
                c8Var.setVisibility(8);
                frameLayout.setVisibility(8);
                ea6Var.setVisibility(8);
                nj6Var.setVisibility(8);
            } else {
                c8Var2.setVisibility(8);
                c8Var.setVisibility(0);
                frameLayout.setVisibility(0);
                ea6Var.setVisibility(0);
                nj6Var.setVisibility(0);
            }
            ArrayList d = fa6Var.h0.d(i7);
            fa6Var.j0 = d;
            boolean isEmpty = d.isEmpty();
            e eVar = fa6Var.k0;
            if (isEmpty) {
                j4b j4bVar = ea6Var.a;
                bf0 bf0Var2 = ea6Var.b;
                j4bVar.l(oo6.M0(2131754468, null), false);
                ea6Var.a.setRightPadding(an.M(8.0f));
                bf0Var2.b(0, eVar.getCurrentAccount(), null);
                bf0Var2.b(1, eVar.getCurrentAccount(), null);
                bf0Var2.b(2, eVar.getCurrentAccount(), null);
                bf0Var2.a(false);
            } else {
                int min = Math.min(3, fa6Var.j0.size());
                ea6Var.a.setRightPadding(an.M((Math.max(0, min - 1) * 12) + 64));
                ea6Var.a.l(oo6.G(fa6Var.j0.size(), "ExceptionShort", Integer.valueOf(fa6Var.j0.size())), false);
                int i8 = 0;
                while (true) {
                    bf0Var = ea6Var.b;
                    if (i8 >= min) {
                        break;
                    }
                    bf0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((q81) fa6Var.j0.get(i8)).a));
                    i8++;
                }
                bf0Var.a(false);
            }
            fa6Var.b0.setVisibility(8);
            nj6Var.setVisibility(8);
            fa6Var.g();
            fa6Var.setParentWindow(N);
            fa6Var.setCallback(new b91(w91Var, b));
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        w91 w91Var = this.b;
        aa1 aa1Var = w91Var.h0;
        LongSparseArray longSparseArray = aa1Var.c;
        p91 p91Var = new p91(0L);
        Iterator it = aa1Var.j.iterator();
        while (it.hasNext()) {
            z91 z91Var = (z91) it.next();
            p91Var.a(z91Var, z91Var.d);
            p91 p91Var2 = (p91) longSparseArray.get(z91Var.b);
            if (p91Var2 != null) {
                p91Var2.b(z91Var);
                if (p91Var2.c <= 0) {
                    longSparseArray.remove(z91Var.b);
                    aa1Var.b.remove(p91Var2);
                }
                ArrayList e = aa1Var.e(z91Var.d);
                if (e != null) {
                    e.remove(z91Var);
                }
            }
        }
        if (p91Var.c > 0) {
            w91Var.n0(p91Var, null, null);
        }
        w91Var.h0.d();
        h91 h91Var = w91Var.Q;
        if (h91Var != null) {
            h91Var.d();
            w91Var.Q.f(false);
        }
        w91Var.I0(true);
        w91Var.G0();
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    private final void c(float f, int i) {
    }

    private final void e(float f, int i) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
