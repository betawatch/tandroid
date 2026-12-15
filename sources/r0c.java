// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r0c extends yd2 {
    public final GestureDetector je;
    public final fm ke;
    public final fm le;
    public final /* synthetic */ int me;
    public final /* synthetic */ u0c ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0c(u0c u0cVar, Context context, int i, rxb rxbVar, Context context2, int i2) {
        super(context, i, false, null, rxbVar);
        this.ne = u0cVar;
        this.me = i2;
        this.je = new GestureDetector(context2, new qo3(this, (byte) 2));
        f73 f73Var = f73.g;
        this.ke = new fm(this, 180L, f73Var, 0);
        this.le = new fm(this, 180L, f73Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        xa7 messageObject = getMessageObject();
        fm fmVar = this.le;
        fm fmVar2 = this.ke;
        ad0 ad0Var = this.G7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            fmVar2.a(ad0Var.b(), false);
            boolean z = ad0Var.g;
            int i = ad0Var.e;
            if (z) {
                txb i2 = vxb.I.i(false);
                i = vxb.y(vxb.I, i2 != null ? i2.c : 0, i);
            }
            fmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                yi7 yi7Var = ij7.s1(wkc.t0).H3;
                xi7 d = yi7Var != null ? yi7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = vxb.u0(vxb.j8[ad0.e(f)], this.ic);
                    u02 = vxb.u0(vxb.k8[ad0.e(f)], this.ic);
                } else {
                    long j = i3;
                    u0 = vxb.u0(vxb.j8[ad0.d(j)], this.ic);
                    u02 = vxb.u0(vxb.k8[ad0.d(j)], this.ic);
                }
            } else {
                long j2 = i3;
                u0 = vxb.u0(vxb.j8[ad0.d(j2)], this.ic);
                u02 = vxb.u0(vxb.k8[ad0.d(j2)], this.ic);
            }
            ad0Var.h(fmVar2.a(u0, false), fmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - bm.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.me == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // yd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ne.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.je.onTouchEvent(motionEvent);
        return true;
    }
}
