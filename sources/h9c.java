// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h9c extends bf2 {
    public final GestureDetector qe;
    public final gm re;
    public final gm se;
    public final /* synthetic */ int te;
    public final /* synthetic */ k9c ue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9c(k9c k9cVar, Context context, int i, f6c f6cVar, Context context2, int i2) {
        super(context, i, false, null, f6cVar);
        this.ue = k9cVar;
        this.te = i2;
        this.qe = new GestureDetector(context2, new fr3(this, (byte) 3));
        i83 i83Var = i83.g;
        this.re = new gm(this, 180L, i83Var, 0);
        this.se = new gm(this, 180L, i83Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        ug7 messageObject = getMessageObject();
        gm gmVar = this.se;
        gm gmVar2 = this.re;
        ld0 ld0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            gmVar2.a(ld0Var.b(), false);
            boolean z = ld0Var.g;
            int i = ld0Var.e;
            if (z) {
                h6c i2 = j6c.I.i(false);
                i = j6c.y(j6c.I, i2 != null ? i2.c : 0, i);
            }
            gmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                vo7 vo7Var = ep7.s1(ztc.w0).K3;
                uo7 d = vo7Var != null ? vo7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = j6c.u0(j6c.j8[ld0.e(f)], this.pc);
                    u02 = j6c.u0(j6c.k8[ld0.e(f)], this.pc);
                } else {
                    long j = i3;
                    u0 = j6c.u0(j6c.j8[ld0.d(j)], this.pc);
                    u02 = j6c.u0(j6c.k8[ld0.d(j)], this.pc);
                }
            } else {
                long j2 = i3;
                u0 = j6c.u0(j6c.j8[ld0.d(j2)], this.pc);
                u02 = j6c.u0(j6c.k8[ld0.d(j2)], this.pc);
            }
            ld0Var.h(gmVar2.a(u0, false), gmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - cm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().p0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.te == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // bf2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ue.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.qe.onTouchEvent(motionEvent);
        return true;
    }
}
