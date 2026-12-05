// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eyb extends ld2 {
    public final GestureDetector Pd;
    public final tl Qd;
    public final tl Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ fyb Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyb(fyb fybVar, Context context, int i, hvb hvbVar, Context context2, int i2) {
        super(context, i, false, null, hvbVar);
        this.Td = fybVar;
        this.Sd = i2;
        this.Pd = new GestureDetector(context2, new vn3(this, (byte) 2));
        j63 j63Var = j63.g;
        this.Qd = new tl(this, 180L, j63Var, 0);
        this.Rd = new tl(this, 180L, j63Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        e97 messageObject = getMessageObject();
        tl tlVar = this.Rd;
        tl tlVar2 = this.Qd;
        pc0 pc0Var = this.E7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            tlVar2.a(pc0Var.b(), false);
            boolean z = pc0Var.g;
            int i = pc0Var.e;
            if (z) {
                jvb i2 = lvb.I.i(false);
                i = lvb.B(lvb.I, i2 != null ? i2.c : 0, i);
            }
            tlVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                bh7 bh7Var = kh7.s1(nic.t0).H3;
                ah7 d = bh7Var != null ? bh7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = lvb.v0(lvb.p8[pc0.e(f)], this.gc);
                    v02 = lvb.v0(lvb.q8[pc0.e(f)], this.gc);
                } else {
                    long j = i3;
                    v0 = lvb.v0(lvb.p8[pc0.d(j)], this.gc);
                    v02 = lvb.v0(lvb.q8[pc0.d(j)], this.gc);
                }
            } else {
                long j2 = i3;
                v0 = lvb.v0(lvb.p8[pc0.d(j2)], this.gc);
                v02 = lvb.v0(lvb.q8[pc0.d(j2)], this.gc);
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

    @Override // ld2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Td.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Pd.onTouchEvent(motionEvent);
        return true;
    }
}
