// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m3c extends yd2 {
    public final fm Ae;
    public final fm Be;
    public final /* synthetic */ int Ce;
    public final /* synthetic */ p3c De;
    public final GestureDetector ze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3c(p3c p3cVar, Context context, int i, k0c k0cVar, Context context2, int i2) {
        super(context, i, false, null, k0cVar);
        this.De = p3cVar;
        this.Ce = i2;
        this.ze = new GestureDetector(context2, new ro3(this, (byte) 3));
        a73 a73Var = a73.g;
        this.Ae = new fm(this, 180L, a73Var, 0);
        this.Be = new fm(this, 180L, a73Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        fc7 messageObject = getMessageObject();
        fm fmVar = this.Be;
        fm fmVar2 = this.Ae;
        ad0 ad0Var = this.G7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            fmVar2.a(ad0Var.b(), false);
            boolean z = ad0Var.g;
            int i = ad0Var.e;
            if (z) {
                n0c i2 = p0c.I.i(false);
                i = p0c.y(p0c.I, i2 != null ? i2.c : 0, i);
            }
            fmVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                gk7 gk7Var = pk7.u1(znc.t0).H3;
                fk7 d = gk7Var != null ? gk7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    u0 = p0c.u0(p0c.j8[ad0.e(f)], this.ic);
                    u02 = p0c.u0(p0c.k8[ad0.e(f)], this.ic);
                } else {
                    long j = i3;
                    u0 = p0c.u0(p0c.j8[ad0.d(j)], this.ic);
                    u02 = p0c.u0(p0c.k8[ad0.d(j)], this.ic);
                }
            } else {
                long j2 = i3;
                u0 = p0c.u0(p0c.j8[ad0.d(j2)], this.ic);
                u02 = p0c.u0(p0c.k8[ad0.d(j2)], this.ic);
            }
            ad0Var.h(fmVar2.a(u0, false), fmVar.a(u02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - bm.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().o0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ce == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // yd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.De.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.ze.onTouchEvent(motionEvent);
        return true;
    }
}
