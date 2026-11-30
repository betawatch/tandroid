// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pub extends fc2 {
    public final GestureDetector Md;
    public final ll Nd;
    public final ll Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ qub Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pub(qub qubVar, Context context, int i, trb trbVar, Context context2, int i2) {
        super(context, i, false, null, trbVar);
        this.Qd = qubVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new km3(this, (byte) 2));
        v43 v43Var = v43.g;
        this.Nd = new ll(this, 180L, v43Var, 0);
        this.Od = new ll(this, 180L, v43Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        a77 messageObject = getMessageObject();
        ll llVar = this.Od;
        ll llVar2 = this.Nd;
        rb0 rb0Var = this.B7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            llVar2.a(rb0Var.b(), false);
            boolean z = rb0Var.g;
            int i = rb0Var.e;
            if (z) {
                vrb i2 = xrb.I.i(false);
                i = xrb.B(xrb.I, i2 != null ? i2.c : 0, i);
            }
            llVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                ve7 ve7Var = ef7.s1(wec.t0).F3;
                ue7 d = ve7Var != null ? ve7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = xrb.v0(xrb.p8[rb0.e(f)], this.dc);
                    v02 = xrb.v0(xrb.q8[rb0.e(f)], this.dc);
                } else {
                    long j = i3;
                    v0 = xrb.v0(xrb.p8[rb0.d(j)], this.dc);
                    v02 = xrb.v0(xrb.q8[rb0.d(j)], this.dc);
                }
            } else {
                long j2 = i3;
                v0 = xrb.v0(xrb.p8[rb0.d(j2)], this.dc);
                v02 = xrb.v0(xrb.q8[rb0.d(j2)], this.dc);
            }
            rb0Var.h(llVar2.a(v0, false), llVar.a(v02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - hl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Pd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // fc2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Qd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Md.onTouchEvent(motionEvent);
        return true;
    }
}
