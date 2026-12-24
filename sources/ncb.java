// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ncb extends owc {
    public boolean W;
    public final /* synthetic */ pdb a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ncb(pdb pdbVar, Activity activity) {
        super(activity, null);
        this.a0 = pdbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            pdb pdbVar = this.a0;
            if (pdbVar.k0 != null) {
                View currentView = getCurrentView();
                sk1 sk1Var = pdbVar.k0;
                if (currentView == sk1Var) {
                    boolean H = sk1Var.H(motionEvent.getX() - pdbVar.k0.getX(), motionEvent.getY() - pdbVar.k0.getY());
                    sk1Var.Q0 = H;
                    if (H && sk1Var.a1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.W = z;
                    }
                }
            }
            z = false;
            this.W = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.W = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.W = false;
            }
            throw th;
        }
    }

    @Override // owc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // owc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // owc
    public final void u() {
        pdb pdbVar = this.a0;
        pdbVar.q0(pdbVar.i0.getCurrentPosition(), true);
        pdbVar.r0(false, 0.0f);
    }

    @Override // owc
    public final void w(boolean z) {
        pdb pdbVar = this.a0;
        float positionAnimated = pdbVar.i0.getPositionAnimated();
        pdbVar.r0(!z, positionAnimated);
        if (z) {
            return;
        }
        pdbVar.q0(Math.round(positionAnimated), true);
    }
}
