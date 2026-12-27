// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ctd extends vf2 {
    public final GestureDetector Ke;
    public final en Le;
    public final en Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ ftd Oe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctd(ftd ftdVar, Context context, int i, bqd bqdVar, Context context2, int i2) {
        super(context, i, false, null, bqdVar);
        this.Oe = ftdVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new cs3(this, (byte) 2));
        c93 c93Var = c93.g;
        this.Le = new en(this, 180L, c93Var, 0);
        this.Me = new en(this, 180L, c93Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        hh7 messageObject = getMessageObject();
        en enVar = this.Me;
        en enVar2 = this.Le;
        je0 je0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            enVar2.a(je0Var.b(), false);
            boolean z = je0Var.g;
            int i = je0Var.e;
            if (z) {
                dqd i2 = fqd.I.i(false);
                i = fqd.y(fqd.I, i2 != null ? i2.c : 0, i);
            }
            enVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                np7 np7Var = wp7.w1(aee.w0).K3;
                mp7 d = np7Var != null ? np7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = fqd.u0(fqd.j8[je0.e(f)], this.pc);
                    u02 = fqd.u0(fqd.k8[je0.e(f)], this.pc);
                } else {
                    long j = i3;
                    u0 = fqd.u0(fqd.j8[je0.d(j)], this.pc);
                    u02 = fqd.u0(fqd.k8[je0.d(j)], this.pc);
                }
            } else {
                long j2 = i3;
                u0 = fqd.u0(fqd.j8[je0.d(j2)], this.pc);
                u02 = fqd.u0(fqd.k8[je0.d(j2)], this.pc);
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

    @Override // vf2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
