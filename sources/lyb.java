// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lyb extends qd2 {
    public final GestureDetector Nd;
    public final yl Od;
    public final yl Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ myb Rd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lyb(myb mybVar, Context context, int i, nvb nvbVar, Context context2, int i2) {
        super(context, i, false, null, nvbVar);
        this.Rd = mybVar;
        this.Qd = i2;
        this.Nd = new GestureDetector(context2, new bo3(this, (byte) 2));
        n63 n63Var = n63.g;
        this.Od = new yl(this, 180L, n63Var, 0);
        this.Pd = new yl(this, 180L, n63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0;
        int w02;
        k97 messageObject = getMessageObject();
        yl ylVar = this.Pd;
        yl ylVar2 = this.Od;
        uc0 uc0Var = this.D7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            ylVar2.a(uc0Var.b(), false);
            boolean z = uc0Var.g;
            int i = uc0Var.e;
            if (z) {
                qvb i2 = svb.I.i(false);
                i = svb.B(svb.I, i2 != null ? i2.c : 0, i);
            }
            ylVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                hh7 hh7Var = qh7.s1(uic.t0).H3;
                gh7 d = hh7Var != null ? hh7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    w0 = svb.w0(svb.p8[uc0.e(f)], this.fc);
                    w02 = svb.w0(svb.q8[uc0.e(f)], this.fc);
                } else {
                    long j = i3;
                    w0 = svb.w0(svb.p8[uc0.d(j)], this.fc);
                    w02 = svb.w0(svb.q8[uc0.d(j)], this.fc);
                }
            } else {
                long j2 = i3;
                w0 = svb.w0(svb.p8[uc0.d(j2)], this.fc);
                w02 = svb.w0(svb.q8[uc0.d(j2)], this.fc);
            }
            uc0Var.h(ylVar2.a(w0, false), ylVar.a(w02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - ul.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Qd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // qd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Rd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Nd.onTouchEvent(motionEvent);
        return true;
    }
}
