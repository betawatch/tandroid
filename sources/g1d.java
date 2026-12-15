// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class g1d extends tg9 {
    public za a;
    public za c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final /* synthetic */ k1d j;
    public final e72 b = new e72(this);
    public final toc i = new toc(this, (byte) 26);

    public g1d(k1d k1dVar) {
        this.j = k1dVar;
    }

    public static int d(ob6 ob6Var, int i) {
        View m = ob6Var.m(i);
        return m != null ? new int[]{0, qg9.y(m) - ob6Var.E()}[1] : i < ob6Var.K0() ? -1073741824 : 1073741823;
    }

    @Override // tg9
    public final boolean a(int i, int i2) {
        int minFlingVelocity;
        int i3;
        boolean z = this.f;
        if (z) {
            if (z) {
                this.d = true;
            }
            qg9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof ob6))) {
                kxa kxaVar = new kxa(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= bm.M(600.0f)) {
                    k1d k1dVar = this.j;
                    if (k1dVar.u0()) {
                        int i4 = i2 > 0 ? 1 : -1;
                        yjc s0 = k1dVar.s0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || s0 == null || !s0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((ob6) layoutManager, i3) > bm.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((ob6) layoutManager, h[length2]) < (-bm.M(2.0f))) {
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
                    kxaVar.a = i3;
                    layoutManager.v0(kxaVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(za zaVar) {
        za zaVar2 = this.c;
        if (zaVar2 != null) {
            zaVar2.removeCallbacks(this.i);
        }
        this.c = zaVar;
        za zaVar3 = this.a;
        if (zaVar3 != zaVar) {
            e72 e72Var = this.b;
            if (zaVar3 != null) {
                zaVar3.v0(e72Var);
                this.a.setOnFlingListener(null);
            }
            this.a = zaVar;
            if (zaVar != null) {
                if (zaVar.getOnFlingListener() != null) {
                    trb.b("An instance of OnFlingListener already set.");
                    return;
                }
                this.a.k(e72Var);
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
        za zaVar = this.c;
        if (zaVar != null) {
            zaVar.removeCallbacks(this.i);
        }
    }

    public final View e(qg9 qg9Var) {
        za zaVar;
        k1d k1dVar;
        yjc s0;
        int abs;
        View view = null;
        if (!this.e && (zaVar = this.c) != null && zaVar.getScrollState() == 0 && (((s0 = (k1dVar = this.j).s0()) == null || s0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (k1dVar.u0()) {
                int[] h = h(qg9Var);
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i2 : h) {
                    View m = qg9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, qg9.y(m) - qg9Var.E()}[1])) < i) {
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
        qg9 layoutManager;
        View e;
        za zaVar = this.a;
        if (zaVar == null || (layoutManager = zaVar.getLayoutManager()) == null || (e = e(layoutManager)) == null) {
            return;
        }
        int[] iArr = {0, qg9.y(e) - layoutManager.E()};
        int i = iArr[0];
        if (i == 0 && iArr[1] == 0) {
            return;
        }
        this.a.B0(i, iArr[1], null);
    }

    public final int[] h(qg9 qg9Var) {
        za zaVar;
        int A = qg9Var.A() - 1;
        k1d k1dVar = this.j;
        int i = -1;
        if (k1dVar.d0 && k1dVar.c0 != null && (zaVar = this.c) != null && zaVar.h3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.h3.E.size()) {
                    iic G = this.c.h3.G(i2);
                    if (G != null && G.c == k1dVar.c0) {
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
