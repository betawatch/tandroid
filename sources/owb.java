// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class owb extends ld2 {
    public final GestureDetector Pd;
    public final sl Qd;
    public final sl Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ pwb Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owb(pwb pwbVar, Context context, int i, rtb rtbVar, Context context2, int i2) {
        super(context, i, false, null, rtbVar);
        this.Td = pwbVar;
        this.Sd = i2;
        this.Pd = new GestureDetector(context2, new vn3(this, (byte) 2));
        j63 j63Var = j63.g;
        this.Qd = new sl(this, 180L, j63Var, 0);
        this.Rd = new sl(this, 180L, j63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        s87 messageObject = getMessageObject();
        sl slVar = this.Rd;
        sl slVar2 = this.Qd;
        oc0 oc0Var = this.E7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            slVar2.a(oc0Var.b(), false);
            boolean z = oc0Var.g;
            int i = oc0Var.e;
            if (z) {
                utb i2 = wtb.I.i(false);
                i = wtb.B(wtb.I, i2 != null ? i2.c : 0, i);
            }
            slVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                pg7 pg7Var = yg7.s1(xgc.t0).F3;
                og7 d = pg7Var != null ? pg7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = wtb.v0(wtb.p8[oc0.e(f)], this.gc);
                    v02 = wtb.v0(wtb.q8[oc0.e(f)], this.gc);
                } else {
                    long j = i3;
                    v0 = wtb.v0(wtb.p8[oc0.d(j)], this.gc);
                    v02 = wtb.v0(wtb.q8[oc0.d(j)], this.gc);
                }
            } else {
                long j2 = i3;
                v0 = wtb.v0(wtb.p8[oc0.d(j2)], this.gc);
                v02 = wtb.v0(wtb.q8[oc0.d(j2)], this.gc);
            }
            oc0Var.h(slVar2.a(v0, false), slVar.a(v02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - ol.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Sd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // ld2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Td.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Pd.onTouchEvent(motionEvent);
        return true;
    }
}
