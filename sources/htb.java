// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class htb extends ec2 {
    public final GestureDetector Md;
    public final kl Nd;
    public final kl Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ itb Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public htb(itb itbVar, Context context, int i, kqb kqbVar, Context context2, int i2) {
        super(context, i, false, null, kqbVar);
        this.Qd = itbVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new im3(this, (byte) 2));
        t43 t43Var = t43.g;
        this.Nd = new kl(this, 180L, t43Var, 0);
        this.Od = new kl(this, 180L, t43Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        y57 messageObject = getMessageObject();
        kl klVar = this.Od;
        kl klVar2 = this.Nd;
        rb0 rb0Var = this.B7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            klVar2.a(rb0Var.b(), false);
            boolean z = rb0Var.g;
            int i = rb0Var.e;
            if (z) {
                nqb i2 = pqb.I.i(false);
                i = pqb.B(pqb.I, i2 != null ? i2.c : 0, i);
            }
            klVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                td7 td7Var = ce7.s1(pdc.t0).F3;
                sd7 d = td7Var != null ? td7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = pqb.v0(pqb.p8[rb0.e(f)], this.dc);
                    v02 = pqb.v0(pqb.q8[rb0.e(f)], this.dc);
                } else {
                    long j = i3;
                    v0 = pqb.v0(pqb.p8[rb0.d(j)], this.dc);
                    v02 = pqb.v0(pqb.q8[rb0.d(j)], this.dc);
                }
            } else {
                long j2 = i3;
                v0 = pqb.v0(pqb.p8[rb0.d(j2)], this.dc);
                v02 = pqb.v0(pqb.q8[rb0.d(j2)], this.dc);
            }
            rb0Var.h(klVar2.a(v0, false), klVar.a(v02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - gl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Pd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // ec2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Qd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Md.onTouchEvent(motionEvent);
        return true;
    }
}
