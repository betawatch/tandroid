// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lud extends wf2 {
    public final GestureDetector Ke;
    public final en Le;
    public final en Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ oud Oe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lud(oud oudVar, Context context, int i, krd krdVar, Context context2, int i2) {
        super(context, i, false, null, krdVar);
        this.Oe = oudVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new ds3(this, (byte) 3));
        d93 d93Var = d93.g;
        this.Le = new en(this, 180L, d93Var, 0);
        this.Me = new en(this, 180L, d93Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        vh7 messageObject = getMessageObject();
        en enVar = this.Me;
        en enVar2 = this.Le;
        je0 je0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            enVar2.a(je0Var.b(), false);
            boolean z = je0Var.g;
            int i = je0Var.e;
            if (z) {
                mrd i2 = ord.I.i(false);
                i = ord.y(ord.I, i2 != null ? i2.c : 0, i);
            }
            enVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                bq7 bq7Var = kq7.w1(mfe.w0).K3;
                aq7 d = bq7Var != null ? bq7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = ord.u0(ord.j8[je0.e(f)], this.pc);
                    u02 = ord.u0(ord.k8[je0.e(f)], this.pc);
                } else {
                    long j = i3;
                    u0 = ord.u0(ord.j8[je0.d(j)], this.pc);
                    u02 = ord.u0(ord.k8[je0.d(j)], this.pc);
                }
            } else {
                long j2 = i3;
                u0 = ord.u0(ord.j8[je0.d(j2)], this.pc);
                u02 = ord.u0(ord.k8[je0.d(j2)], this.pc);
            }
            je0Var.h(enVar2.a(u0, false), enVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - an.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().p0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ne == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // wf2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
