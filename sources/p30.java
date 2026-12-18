// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p30 extends FrameLayout {
    public final xf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ z30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(z30 z30Var, Activity activity) {
        super(activity);
        this.e = z30Var;
        this.a = new xf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new xf0(activity);
            this.a[i].getImageReceiver().k1 = new rh((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(cm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], zdf.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        z30 z30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                z30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            z30Var.L0(false, true);
        }
        return true;
    }
}
