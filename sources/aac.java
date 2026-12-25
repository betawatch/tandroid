// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aac extends dg2 {
    public final GestureDetector Ke;
    public final gn Le;
    public final gn Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ dac Oe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aac(dac dacVar, Context context, int i, z6c z6cVar, Context context2, int i2) {
        super(context, i, false, null, z6cVar);
        this.Oe = dacVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new hs3(this, (byte) 2));
        k93 k93Var = k93.g;
        this.Le = new gn(this, 180L, k93Var, 0);
        this.Me = new gn(this, 180L, k93Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        qh7 messageObject = getMessageObject();
        gn gnVar = this.Me;
        gn gnVar2 = this.Le;
        le0 le0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            gnVar2.a(le0Var.b(), false);
            boolean z = le0Var.g;
            int i = le0Var.e;
            if (z) {
                b7c i2 = d7c.I.i(false);
                i = d7c.y(d7c.I, i2 != null ? i2.c : 0, i);
            }
            gnVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                tp7 tp7Var = cq7.w1(yuc.w0).K3;
                sp7 d = tp7Var != null ? tp7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = d7c.u0(d7c.j8[le0.e(f)], this.pc);
                    u02 = d7c.u0(d7c.k8[le0.e(f)], this.pc);
                } else {
                    long j = i3;
                    u0 = d7c.u0(d7c.j8[le0.d(j)], this.pc);
                    u02 = d7c.u0(d7c.k8[le0.d(j)], this.pc);
                }
            } else {
                long j2 = i3;
                u0 = d7c.u0(d7c.j8[le0.d(j2)], this.pc);
                u02 = d7c.u0(d7c.k8[le0.d(j2)], this.pc);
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

    @Override // dg2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
