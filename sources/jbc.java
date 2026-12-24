// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jbc extends eg2 {
    public final GestureDetector Ke;
    public final gn Le;
    public final gn Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ mbc Oe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbc(mbc mbcVar, Context context, int i, h8c h8cVar, Context context2, int i2) {
        super(context, i, false, null, h8cVar);
        this.Oe = mbcVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new js3(this, (byte) 3));
        m93 m93Var = m93.g;
        this.Le = new gn(this, 180L, m93Var, 0);
        this.Me = new gn(this, 180L, m93Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        fi7 messageObject = getMessageObject();
        gn gnVar = this.Me;
        gn gnVar2 = this.Le;
        le0 le0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            gnVar2.a(le0Var.b(), false);
            boolean z = le0Var.g;
            int i = le0Var.e;
            if (z) {
                j8c i2 = l8c.I.i(false);
                i = l8c.y(l8c.I, i2 != null ? i2.c : 0, i);
            }
            gnVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                gq7 gq7Var = pq7.v1(hwc.w0).K3;
                fq7 d = gq7Var != null ? gq7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = l8c.u0(l8c.j8[le0.e(f)], this.pc);
                    u02 = l8c.u0(l8c.k8[le0.e(f)], this.pc);
                } else {
                    long j = i3;
                    u0 = l8c.u0(l8c.j8[le0.d(j)], this.pc);
                    u02 = l8c.u0(l8c.k8[le0.d(j)], this.pc);
                }
            } else {
                long j2 = i3;
                u0 = l8c.u0(l8c.j8[le0.d(j2)], this.pc);
                u02 = l8c.u0(l8c.k8[le0.d(j2)], this.pc);
            }
            le0Var.h(gnVar2.a(u0, false), gnVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - cn.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().p0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ne == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // eg2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
