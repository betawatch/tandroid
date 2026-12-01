// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i20 extends FrameLayout {
    public final ne0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ s20 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i20(s20 s20Var, Activity activity) {
        super(activity);
        this.e = s20Var;
        this.a = new ne0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new ne0(activity);
            this.a[i].getImageReceiver().h1 = new vg((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(gl.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], vxe.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        s20 s20Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                s20Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            s20Var.L0(false, true);
        }
        return true;
    }
}
