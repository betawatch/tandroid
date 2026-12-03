// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pwb extends ld2 {
    public final GestureDetector Pd;
    public final sl Qd;
    public final sl Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ qwb Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwb(qwb qwbVar, Context context, int i, stb stbVar, Context context2, int i2) {
        super(context, i, false, null, stbVar);
        this.Td = qwbVar;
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
        t87 messageObject = getMessageObject();
        sl slVar = this.Rd;
        sl slVar2 = this.Qd;
        oc0 oc0Var = this.E7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            slVar2.a(oc0Var.b(), false);
            boolean z = oc0Var.g;
            int i = oc0Var.e;
            if (z) {
                vtb i2 = xtb.I.i(false);
                i = xtb.B(xtb.I, i2 != null ? i2.c : 0, i);
            }
            slVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                qg7 qg7Var = zg7.s1(ygc.t0).F3;
                pg7 d = qg7Var != null ? qg7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = xtb.v0(xtb.p8[oc0.e(f)], this.gc);
                    v02 = xtb.v0(xtb.q8[oc0.e(f)], this.gc);
                } else {
                    long j = i3;
                    v0 = xtb.v0(xtb.p8[oc0.d(j)], this.gc);
                    v02 = xtb.v0(xtb.q8[oc0.d(j)], this.gc);
                }
            } else {
                long j2 = i3;
                v0 = xtb.v0(xtb.p8[oc0.d(j2)], this.gc);
                v02 = xtb.v0(xtb.q8[oc0.d(j2)], this.gc);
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
