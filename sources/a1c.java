// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a1c extends yd2 {
    public final GestureDetector je;
    public final fm ke;
    public final fm le;
    public final /* synthetic */ int me;
    public final /* synthetic */ d1c ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1c(d1c d1cVar, Context context, int i, ayb aybVar, Context context2, int i2) {
        super(context, i, false, null, aybVar);
        this.ne = d1cVar;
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
        bb7 messageObject = getMessageObject();
        fm fmVar = this.le;
        fm fmVar2 = this.ke;
        ad0 ad0Var = this.G7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            fmVar2.a(ad0Var.b(), false);
            boolean z = ad0Var.g;
            int i = ad0Var.e;
            if (z) {
                cyb i2 = eyb.I.i(false);
                i = eyb.y(eyb.I, i2 != null ? i2.c : 0, i);
            }
            fmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                cj7 cj7Var = mj7.s1(glc.t0).H3;
                bj7 d = cj7Var != null ? cj7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = eyb.u0(eyb.j8[ad0.e(f)], this.ic);
                    u02 = eyb.u0(eyb.k8[ad0.e(f)], this.ic);
                } else {
                    long j = i3;
                    u0 = eyb.u0(eyb.j8[ad0.d(j)], this.ic);
                    u02 = eyb.u0(eyb.k8[ad0.d(j)], this.ic);
                }
            } else {
                long j2 = i3;
                u0 = eyb.u0(eyb.j8[ad0.d(j2)], this.ic);
                u02 = eyb.u0(eyb.k8[ad0.d(j2)], this.ic);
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
