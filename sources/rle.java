// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rle extends od2 {
    public final GestureDetector Ke;
    public final rm Le;
    public final rm Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ ule Oe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rle(ule uleVar, Context context, int i, wie wieVar, Context context2, int i2) {
        super(context, i, false, null, wieVar);
        this.Oe = uleVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new cp3(this, (byte) 2));
        h63 h63Var = h63.g;
        this.Le = new rm(this, 180L, h63Var, 0);
        this.Me = new rm(this, 180L, h63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        xa7 messageObject = getMessageObject();
        rm rmVar = this.Me;
        rm rmVar2 = this.Le;
        sd0 sd0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            rmVar2.a(sd0Var.b(), false);
            boolean z = sd0Var.g;
            int i = sd0Var.e;
            if (z) {
                yie i2 = aje.I.i(false);
                i = aje.y(aje.I, i2 != null ? i2.c : 0, i);
            }
            rmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                l01 l01Var = gj7.w1(b6f.w0).K3;
                xi7 g = l01Var != null ? l01Var.g(i3) : null;
                if (g != null) {
                    int f = g.f();
                    u0 = aje.u0(aje.j8[sd0.e(f)], this.pc);
                    u02 = aje.u0(aje.k8[sd0.e(f)], this.pc);
                } else {
                    long j = i3;
                    u0 = aje.u0(aje.j8[sd0.d(j)], this.pc);
                    u02 = aje.u0(aje.k8[sd0.d(j)], this.pc);
                }
            } else {
                long j2 = i3;
                u0 = aje.u0(aje.j8[sd0.d(j2)], this.pc);
                u02 = aje.u0(aje.k8[sd0.d(j2)], this.pc);
            }
            sd0Var.h(rmVar2.a(u0, false), rmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - nm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().o0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ne == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // od2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
