// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lyc extends ie9 {
    public wa a;
    public wa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final /* synthetic */ pyc j;
    public final y62 b = new y62(this);
    public final nnc i = new nnc(this, (byte) 19);

    public lyc(pyc pycVar) {
        this.j = pycVar;
    }

    public static int d(g96 g96Var, int i) {
        View m = g96Var.m(i);
        return m != null ? new int[]{0, fe9.y(m) - g96Var.E()}[1] : i < g96Var.K0() ? -1073741824 : 1073741823;
    }

    @Override // ie9
    public final boolean a(int i, int i2) {
        int minFlingVelocity;
        int i3;
        boolean z = this.f;
        if (z) {
            if (z) {
                this.d = true;
            }
            fe9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof g96))) {
                zua zuaVar = new zua(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= pl.M(600.0f)) {
                    pyc pycVar = this.j;
                    if (pycVar.t0()) {
                        int i4 = i2 > 0 ? 1 : -1;
                        fhc r0 = pycVar.r0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || r0 == null || !r0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((g96) layoutManager, i3) > pl.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((g96) layoutManager, h[length2]) < (-pl.M(2.0f))) {
                                        i3 = h[length2];
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                i3 = -1;
                if (i3 != -1) {
                    zuaVar.a = i3;
                    layoutManager.v0(zuaVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(wa waVar) {
        wa waVar2 = this.c;
        if (waVar2 != null) {
            waVar2.removeCallbacks(this.i);
        }
        this.c = waVar;
        wa waVar3 = this.a;
        if (waVar3 != waVar) {
            y62 y62Var = this.b;
            if (waVar3 != null) {
                waVar3.u0(y62Var);
                this.a.setOnFlingListener(null);
            }
            this.a = waVar;
            if (waVar != null) {
                if (waVar.getOnFlingListener() != null) {
                    xob.c("An instance of OnFlingListener already set.");
                    return;
                }
                this.a.j(y62Var);
                this.a.setOnFlingListener(this);
                new Scroller(this.a.getContext(), new DecelerateInterpolator());
                g();
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        wa waVar = this.c;
        if (waVar != null) {
            waVar.removeCallbacks(this.i);
        }
    }

    public final View e(fe9 fe9Var) {
        wa waVar;
        pyc pycVar;
        fhc r0;
        int abs;
        View view = null;
        if (!this.e && (waVar = this.c) != null && waVar.getScrollState() == 0 && (((r0 = (pycVar = this.j).r0()) == null || r0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (pycVar.t0()) {
                int[] h = h(fe9Var);
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i2 : h) {
                    View m = fe9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, fe9.y(m) - fe9Var.E()}[1])) < i) {
                        view = m;
                        i = abs;
                    }
                }
            }
        }
        return view;
    }

    public final void f(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            c();
            this.e = true;
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            return;
        }
        if (actionMasked == 3) {
            c();
            return;
        }
        if (actionMasked == 2 || actionMasked == 1) {
            float abs = Math.abs(motionEvent.getX() - this.g);
            float abs2 = Math.abs(motionEvent.getY() - this.h);
            boolean z = abs2 > ((float) ViewConfiguration.get(this.c.getContext()).getScaledTouchSlop()) && abs2 > abs * 1.5f;
            this.f = z;
            if (!z) {
                this.d = false;
            }
            if (actionMasked == 1) {
                this.e = false;
            }
        }
    }

    public final void g() {
        fe9 layoutManager;
        View e;
        wa waVar = this.a;
        if (waVar == null || (layoutManager = waVar.getLayoutManager()) == null || (e = e(layoutManager)) == null) {
            return;
        }
        int[] iArr = {0, fe9.y(e) - layoutManager.E()};
        int i = iArr[0];
        if (i == 0 && iArr[1] == 0) {
            return;
        }
        this.a.A0(i, iArr[1], null);
    }

    public final int[] h(fe9 fe9Var) {
        wa waVar;
        int A = fe9Var.A() - 1;
        pyc pycVar = this.j;
        int i = -1;
        if (pycVar.d0 && pycVar.c0 != null && (waVar = this.c) != null && waVar.g3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.g3.E.size()) {
                    rfc G = this.c.g3.G(i2);
                    if (G != null && G.c == pycVar.c0) {
                        i = i2;
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        return (i <= 0 || i >= A) ? new int[]{0, A} : new int[]{0, i, A};
    }
}
