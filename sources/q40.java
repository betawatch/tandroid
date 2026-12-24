// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q40 extends FrameLayout {
    public final yg0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ a50 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q40(a50 a50Var, Activity activity) {
        super(activity);
        this.e = a50Var;
        this.a = new yg0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new yg0(activity);
            this.a[i].getImageReceiver().k1 = new ri((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(cn.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], mgf.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        a50 a50Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                a50Var.M0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            a50Var.M0(false, true);
        }
        return true;
    }
}
