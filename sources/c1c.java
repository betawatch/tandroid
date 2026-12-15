// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c1c extends yd2 {
    public final GestureDetector je;
    public final fm ke;
    public final fm le;
    public final /* synthetic */ int me;
    public final /* synthetic */ f1c ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1c(f1c f1cVar, Context context, int i, cyb cybVar, Context context2, int i2) {
        super(context, i, false, null, cybVar);
        this.ne = f1cVar;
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
        db7 messageObject = getMessageObject();
        fm fmVar = this.le;
        fm fmVar2 = this.ke;
        ad0 ad0Var = this.G7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            fmVar2.a(ad0Var.b(), false);
            boolean z = ad0Var.g;
            int i = ad0Var.e;
            if (z) {
                eyb i2 = gyb.I.i(false);
                i = gyb.y(gyb.I, i2 != null ? i2.c : 0, i);
            }
            fmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                ej7 ej7Var = oj7.s1(ilc.t0).H3;
                dj7 d = ej7Var != null ? ej7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = gyb.u0(gyb.j8[ad0.e(f)], this.ic);
                    u02 = gyb.u0(gyb.k8[ad0.e(f)], this.ic);
                } else {
                    long j = i3;
                    u0 = gyb.u0(gyb.j8[ad0.d(j)], this.ic);
                    u02 = gyb.u0(gyb.k8[ad0.d(j)], this.ic);
                }
            } else {
                long j2 = i3;
                u0 = gyb.u0(gyb.j8[ad0.d(j2)], this.ic);
                u02 = gyb.u0(gyb.k8[ad0.d(j2)], this.ic);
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
