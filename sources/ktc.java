// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ktc extends ba9 {
    public va a;
    public va c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final /* synthetic */ otc j;
    public final t52 b = new t52(this);
    public final snc i = new snc(this, (byte) 8);

    public ktc(otc otcVar) {
        this.j = otcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    @Override // ba9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(int i, int i2) {
        int minFlingVelocity;
        int i3;
        boolean z = this.f;
        if (z) {
            if (z) {
                this.d = true;
            }
            y99 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof a66))) {
                gqa gqaVar = new gqa(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= gl.M(600.0f)) {
                    otc otcVar = this.j;
                    if (otcVar.r0()) {
                        int i4 = i2 > 0 ? 1 : -1;
                        hcc p0 = otcVar.p0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || p0 == null || !p0.canScrollVertically(-1))) {
                            i3 = i4 > 0 ? layoutManager.A() - 1 : 0;
                            if (i3 != -1) {
                                gqaVar.a = i3;
                                layoutManager.v0(gqaVar);
                                return true;
                            }
                        }
                    }
                }
                i3 = -1;
                if (i3 != -1) {
                }
            }
        }
        return false;
    }

    public final void b(va vaVar) {
        va vaVar2 = this.c;
        if (vaVar2 != null) {
            vaVar2.removeCallbacks(this.i);
        }
        this.c = vaVar;
        va vaVar3 = this.a;
        if (vaVar3 != vaVar) {
            t52 t52Var = this.b;
            if (vaVar3 != null) {
                ArrayList arrayList = vaVar3.x0;
                if (arrayList != null) {
                    arrayList.remove(t52Var);
                }
                this.a.setOnFlingListener(null);
            }
            this.a = vaVar;
            if (vaVar != null) {
                if (vaVar.getOnFlingListener() != null) {
                    wtb.i("An instance of OnFlingListener already set.");
                    return;
                }
                this.a.j(t52Var);
                this.a.setOnFlingListener(this);
                new Scroller(this.a.getContext(), new DecelerateInterpolator());
                f();
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        va vaVar = this.c;
        if (vaVar != null) {
            vaVar.removeCallbacks(this.i);
        }
    }

    public final View d(y99 y99Var) {
        va vaVar;
        if (this.e || (vaVar = this.c) == null || vaVar.getScrollState() != 0) {
            return null;
        }
        otc otcVar = this.j;
        hcc p0 = otcVar.p0();
        if ((p0 != null && p0.getScrollState() != 0) || !this.d) {
            return null;
        }
        this.d = false;
        if (!otcVar.r0()) {
            return null;
        }
        View m = y99Var.m(0);
        View m2 = y99Var.m(y99Var.A() - 1);
        return m == null ? m2 : (m2 == null || Math.abs(new int[]{0, y99.y(m) - y99Var.E()}[1]) < Math.abs(new int[]{0, y99.y(m2) - y99Var.E()}[1])) ? m : m2;
    }

    public final void e(MotionEvent motionEvent) {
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

    public final void f() {
        y99 layoutManager;
        View d;
        va vaVar = this.a;
        if (vaVar == null || (layoutManager = vaVar.getLayoutManager()) == null || (d = d(layoutManager)) == null) {
            return;
        }
        int[] iArr = {0, y99.y(d) - layoutManager.E()};
        int i = iArr[0];
        if (i == 0 && iArr[1] == 0) {
            return;
        }
        this.a.z0(i, iArr[1], null);
    }
}
