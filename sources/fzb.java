// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fzb extends vd2 {
    public final GestureDetector Nd;
    public final fm Od;
    public final fm Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ gzb Rd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzb(gzb gzbVar, Context context, int i, iwb iwbVar, Context context2, int i2) {
        super(context, i, false, null, iwbVar);
        this.Rd = gzbVar;
        this.Qd = i2;
        this.Nd = new GestureDetector(context2, new eo3(this, (byte) 2));
        t63 t63Var = t63.g;
        this.Od = new fm(this, 180L, t63Var, 0);
        this.Pd = new fm(this, 180L, t63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0;
        int w02;
        pa7 messageObject = getMessageObject();
        fm fmVar = this.Pd;
        fm fmVar2 = this.Od;
        zc0 zc0Var = this.D7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            fmVar2.a(zc0Var.b(), false);
            boolean z = zc0Var.g;
            int i = zc0Var.e;
            if (z) {
                lwb i2 = nwb.I.i(false);
                i = nwb.B(nwb.I, i2 != null ? i2.c : 0, i);
            }
            fmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                oi7 oi7Var = xi7.s1(njc.t0).H3;
                ni7 d = oi7Var != null ? oi7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    w0 = nwb.w0(nwb.p8[zc0.e(f)], this.fc);
                    w02 = nwb.w0(nwb.q8[zc0.e(f)], this.fc);
                } else {
                    long j = i3;
                    w0 = nwb.w0(nwb.p8[zc0.d(j)], this.fc);
                    w02 = nwb.w0(nwb.q8[zc0.d(j)], this.fc);
                }
            } else {
                long j2 = i3;
                w0 = nwb.w0(nwb.p8[zc0.d(j2)], this.fc);
                w02 = nwb.w0(nwb.q8[zc0.d(j2)], this.fc);
            }
            zc0Var.h(fmVar2.a(w0, false), fmVar.a(w02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - bm.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Qd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // vd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Rd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Nd.onTouchEvent(motionEvent);
        return true;
    }
}
