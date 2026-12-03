// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class owb extends md2 {
    public final GestureDetector Pd;
    public final tl Qd;
    public final tl Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ pwb Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owb(pwb pwbVar, Context context, int i, stb stbVar, Context context2, int i2) {
        super(context, i, false, null, stbVar);
        this.Td = pwbVar;
        this.Sd = i2;
        this.Pd = new GestureDetector(context2, new wn3(this, (byte) 2));
        k63 k63Var = k63.g;
        this.Qd = new tl(this, 180L, k63Var, 0);
        this.Rd = new tl(this, 180L, k63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        u87 messageObject = getMessageObject();
        tl tlVar = this.Rd;
        tl tlVar2 = this.Qd;
        pc0 pc0Var = this.E7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            tlVar2.a(pc0Var.b(), false);
            boolean z = pc0Var.g;
            int i = pc0Var.e;
            if (z) {
                utb i2 = wtb.I.i(false);
                i = wtb.B(wtb.I, i2 != null ? i2.c : 0, i);
            }
            tlVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                rg7 rg7Var = ah7.s1(ygc.t0).H3;
                qg7 d = rg7Var != null ? rg7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = wtb.v0(wtb.p8[pc0.e(f)], this.gc);
                    v02 = wtb.v0(wtb.q8[pc0.e(f)], this.gc);
                } else {
                    long j = i3;
                    v0 = wtb.v0(wtb.p8[pc0.d(j)], this.gc);
                    v02 = wtb.v0(wtb.q8[pc0.d(j)], this.gc);
                }
            } else {
                long j2 = i3;
                v0 = wtb.v0(wtb.p8[pc0.d(j2)], this.gc);
                v02 = wtb.v0(wtb.q8[pc0.d(j2)], this.gc);
            }
            pc0Var.h(tlVar2.a(v0, false), tlVar.a(v02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - pl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Sd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // md2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Td.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Pd.onTouchEvent(motionEvent);
        return true;
    }
}
