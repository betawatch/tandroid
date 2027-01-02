// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qxe extends nb2 {
    public final GestureDetector Ye;
    public final tm Ze;
    public final tm af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ txe cf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxe(txe txeVar, Context context, int i, ave aveVar, Context context2, int i2) {
        super(context, i, false, null, aveVar);
        this.cf = txeVar;
        this.bf = i2;
        this.Ye = new GestureDetector(context2, new fm3(this, (byte) 3));
        q33 q33Var = q33.g;
        this.Ze = new tm(this, 180L, q33Var, 0);
        this.af = new tm(this, 180L, q33Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        n57 messageObject = getMessageObject();
        tm tmVar = this.af;
        tm tmVar2 = this.Ze;
        md0 md0Var = this.J7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            tmVar2.a(md0Var.b(), false);
            boolean z = md0Var.g;
            int i = md0Var.e;
            if (z) {
                cve i2 = eve.I.i(false);
                i = eve.y(eve.I, i2 != null ? i2.c : 0, i);
            }
            tmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                vz0 vz0Var = rd7.w1(yhf.w0).K3;
                hd7 g = vz0Var != null ? vz0Var.g(i3) : null;
                if (g != null) {
                    int f = g.f();
                    u0 = eve.u0(eve.j8[md0.e(f)], this.Dc);
                    u02 = eve.u0(eve.k8[md0.e(f)], this.Dc);
                } else {
                    long j = i3;
                    u0 = eve.u0(eve.j8[md0.d(j)], this.Dc);
                    u02 = eve.u0(eve.k8[md0.d(j)], this.Dc);
                }
            } else {
                long j2 = i3;
                u0 = eve.u0(eve.j8[md0.d(j2)], this.Dc);
                u02 = eve.u0(eve.k8[md0.d(j2)], this.Dc);
            }
            md0Var.h(tmVar2.a(u0, false), tmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - pm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().o0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.bf == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // nb2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.cf.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ye.onTouchEvent(motionEvent);
        return true;
    }
}
