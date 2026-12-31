// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mxe extends hc2 {
    public final GestureDetector Ye;
    public final tm Ze;
    public final tm af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ pxe cf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxe(pxe pxeVar, Context context, int i, wue wueVar, Context context2, int i2) {
        super(context, i, false, null, wueVar);
        this.cf = pxeVar;
        this.bf = i2;
        this.Ye = new GestureDetector(context2, new nn3(this, (byte) 3));
        t43 t43Var = t43.g;
        this.Ze = new tm(this, 180L, t43Var, 0);
        this.af = new tm(this, 180L, t43Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        z77 messageObject = getMessageObject();
        tm tmVar = this.af;
        tm tmVar2 = this.Ze;
        nd0 nd0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            tmVar2.a(nd0Var.b(), false);
            boolean z = nd0Var.g;
            int i = nd0Var.e;
            if (z) {
                yue i2 = ave.I.i(false);
                i = ave.y(ave.I, i2 != null ? i2.c : 0, i);
            }
            tmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                a01 a01Var = gg7.w1(zhf.w0).K3;
                wf7 g = a01Var != null ? a01Var.g(i3) : null;
                if (g != null) {
                    int f = g.f();
                    u0 = ave.u0(ave.j8[nd0.e(f)], this.Dc);
                    u02 = ave.u0(ave.k8[nd0.e(f)], this.Dc);
                } else {
                    long j = i3;
                    u0 = ave.u0(ave.j8[nd0.d(j)], this.Dc);
                    u02 = ave.u0(ave.k8[nd0.d(j)], this.Dc);
                }
            } else {
                long j2 = i3;
                u0 = ave.u0(ave.j8[nd0.d(j2)], this.Dc);
                u02 = ave.u0(ave.k8[nd0.d(j2)], this.Dc);
            }
            nd0Var.h(tmVar2.a(u0, false), tmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - pm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().o0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.bf == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // hc2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.cf.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ye.onTouchEvent(motionEvent);
        return true;
    }
}
