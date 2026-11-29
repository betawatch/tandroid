// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class utc extends la9 {
    public wa a;
    public wa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final /* synthetic */ ytc j;
    public final p62 b = new p62(this);
    public final boc i = new boc(this, (byte) 10);

    public utc(ytc ytcVar) {
        this.j = ytcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    @Override // la9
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
            ia9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof v66))) {
                pqa pqaVar = new pqa(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= hm.L(600.0f)) {
                    ytc ytcVar = this.j;
                    if (ytcVar.t0()) {
                        int i4 = i2 > 0 ? 1 : -1;
                        scc r0 = ytcVar.r0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || r0 == null || !r0.canScrollVertically(-1))) {
                            i3 = i4 > 0 ? layoutManager.A() - 1 : 0;
                            if (i3 != -1) {
                                pqaVar.a = i3;
                                layoutManager.v0(pqaVar);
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

    public final void b(wa waVar) {
        wa waVar2 = this.c;
        if (waVar2 != null) {
            waVar2.removeCallbacks(this.i);
        }
        this.c = waVar;
        wa waVar3 = this.a;
        if (waVar3 != waVar) {
            p62 p62Var = this.b;
            if (waVar3 != null) {
                ArrayList arrayList = waVar3.x0;
                if (arrayList != null) {
                    arrayList.remove(p62Var);
                }
                this.a.setOnFlingListener(null);
            }
            this.a = waVar;
            if (waVar != null) {
                if (waVar.getOnFlingListener() != null) {
                    okb.g("An instance of OnFlingListener already set.");
                    return;
                }
                this.a.j(p62Var);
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
        wa waVar = this.c;
        if (waVar != null) {
            waVar.removeCallbacks(this.i);
        }
    }

    public final View d(ia9 ia9Var) {
        wa waVar;
        if (this.e || (waVar = this.c) == null || waVar.getScrollState() != 0) {
            return null;
        }
        ytc ytcVar = this.j;
        scc r0 = ytcVar.r0();
        if ((r0 != null && r0.getScrollState() != 0) || !this.d) {
            return null;
        }
        this.d = false;
        if (!ytcVar.t0()) {
            return null;
        }
        View m = ia9Var.m(0);
        View m2 = ia9Var.m(ia9Var.A() - 1);
        return m == null ? m2 : (m2 == null || Math.abs(new int[]{0, ia9.y(m) - ia9Var.E()}[1]) < Math.abs(new int[]{0, ia9.y(m2) - ia9Var.E()}[1])) ? m : m2;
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
        ia9 layoutManager;
        View d;
        wa waVar = this.a;
        if (waVar == null || (layoutManager = waVar.getLayoutManager()) == null || (d = d(layoutManager)) == null) {
            return;
        }
        int[] iArr = {0, ia9.y(d) - layoutManager.E()};
        int i = iArr[0];
        if (i == 0 && iArr[1] == 0) {
            return;
        }
        this.a.y0(i, iArr[1], null);
    }
}
