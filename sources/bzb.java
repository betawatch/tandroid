// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bzb extends td2 {
    public final GestureDetector Yd;
    public final em Zd;
    public final em ae;
    public final /* synthetic */ int be;
    public final /* synthetic */ czb ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzb(czb czbVar, Context context, int i, ewb ewbVar, Context context2, int i2) {
        super(context, i, false, null, ewbVar);
        this.ce = czbVar;
        this.be = i2;
        this.Yd = new GestureDetector(context2, new do3(this, (byte) 2));
        r63 r63Var = r63.g;
        this.Zd = new em(this, 180L, r63Var, 0);
        this.ae = new em(this, 180L, r63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0;
        int w02;
        ca7 messageObject = getMessageObject();
        em emVar = this.ae;
        em emVar2 = this.Zd;
        zc0 zc0Var = this.D7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            emVar2.a(zc0Var.b(), false);
            boolean z = zc0Var.g;
            int i = zc0Var.e;
            if (z) {
                hwb i2 = jwb.I.i(false);
                i = jwb.B(jwb.I, i2 != null ? i2.c : 0, i);
            }
            emVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                bi7 bi7Var = li7.s1(djc.t0).H3;
                ai7 d = bi7Var != null ? bi7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    w0 = jwb.w0(jwb.p8[zc0.e(f)], this.fc);
                    w02 = jwb.w0(jwb.q8[zc0.e(f)], this.fc);
                } else {
                    long j = i3;
                    w0 = jwb.w0(jwb.p8[zc0.d(j)], this.fc);
                    w02 = jwb.w0(jwb.q8[zc0.d(j)], this.fc);
                }
            } else {
                long j2 = i3;
                w0 = jwb.w0(jwb.p8[zc0.d(j2)], this.fc);
                w02 = jwb.w0(jwb.q8[zc0.d(j2)], this.fc);
            }
            zc0Var.h(emVar2.a(w0, false), emVar.a(w02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - am.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.be == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // td2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ce.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Yd.onTouchEvent(motionEvent);
        return true;
    }
}
