// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v20 extends FrameLayout {
    public final af0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ f30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(f30 f30Var, Activity activity) {
        super(activity);
        this.e = f30Var;
        this.a = new af0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new af0(activity);
            this.a[i].getImageReceiver().h1 = new dh((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(ol.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], tye.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        f30 f30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                f30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            f30Var.L0(false, true);
        }
        return true;
    }
}
