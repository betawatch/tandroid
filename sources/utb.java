// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class utb extends bd2 {
    public final GestureDetector Md;
    public final lm Nd;
    public final lm Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ vtb Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public utb(vtb vtbVar, Context context, int i, wqb wqbVar, Context context2, int i2) {
        super(context, i, false, null, wqbVar);
        this.Qd = vtbVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new fn3(this, (byte) 2));
        r53 r53Var = r53.g;
        this.Nd = new lm(this, 180L, r53Var, 0);
        this.Od = new lm(this, 180L, r53Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        s67 messageObject = getMessageObject();
        lm lmVar = this.Od;
        lm lmVar2 = this.Nd;
        rc0 rc0Var = this.B7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            lmVar2.a(rc0Var.b(), false);
            boolean z = rc0Var.g;
            int i = rc0Var.e;
            if (z) {
                zqb i2 = brb.I.i(false);
                i = brb.B(brb.I, i2 != null ? i2.c : 0, i);
            }
            lmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                pe7 pe7Var = ye7.t1(aec.t0).F3;
                oe7 d = pe7Var != null ? pe7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = brb.v0(brb.p8[rc0.e(f)], this.dc);
                    v02 = brb.v0(brb.q8[rc0.e(f)], this.dc);
                } else {
                    long j = i3;
                    v0 = brb.v0(brb.p8[rc0.d(j)], this.dc);
                    v02 = brb.v0(brb.q8[rc0.d(j)], this.dc);
                }
            } else {
                long j2 = i3;
                v0 = brb.v0(brb.p8[rc0.d(j2)], this.dc);
                v02 = brb.v0(brb.q8[rc0.d(j2)], this.dc);
            }
            rc0Var.h(lmVar2.a(v0, false), lmVar.a(v02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - hm.L(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Pd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // bd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Qd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Md.onTouchEvent(motionEvent);
        return true;
    }
}
