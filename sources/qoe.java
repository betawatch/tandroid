// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qoe extends pd2 {
    public final GestureDetector Ye;
    public final rm Ze;
    public final rm af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ toe cf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qoe(toe toeVar, Context context, int i, ule uleVar, Context context2, int i2) {
        super(context, i, false, null, uleVar);
        this.cf = toeVar;
        this.bf = i2;
        this.Ye = new GestureDetector(context2, new dp3(this, (byte) 3));
        i63 i63Var = i63.g;
        this.Ze = new rm(this, 180L, i63Var, 0);
        this.af = new rm(this, 180L, i63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        dc7 messageObject = getMessageObject();
        rm rmVar = this.af;
        rm rmVar2 = this.Ze;
        sd0 sd0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            rmVar2.a(sd0Var.b(), false);
            boolean z = sd0Var.g;
            int i = sd0Var.e;
            if (z) {
                wle i2 = yle.I.i(false);
                i = yle.y(yle.I, i2 != null ? i2.c : 0, i);
            }
            rmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                l01 l01Var = mk7.w1(t9f.w0).K3;
                ck7 g = l01Var != null ? l01Var.g(i3) : null;
                if (g != null) {
                    int f = g.f();
                    u0 = yle.u0(yle.j8[sd0.e(f)], this.Dc);
                    u02 = yle.u0(yle.k8[sd0.e(f)], this.Dc);
                } else {
                    long j = i3;
                    u0 = yle.u0(yle.j8[sd0.d(j)], this.Dc);
                    u02 = yle.u0(yle.k8[sd0.d(j)], this.Dc);
                }
            } else {
                long j2 = i3;
                u0 = yle.u0(yle.j8[sd0.d(j2)], this.Dc);
                u02 = yle.u0(yle.k8[sd0.d(j2)], this.Dc);
            }
            sd0Var.h(rmVar2.a(u0, false), rmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - nm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().o0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.bf == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // pd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.cf.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ye.onTouchEvent(motionEvent);
        return true;
    }
}
