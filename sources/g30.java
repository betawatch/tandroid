// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g30 extends FrameLayout {
    public final lf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ q30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(q30 q30Var, Activity activity) {
        super(activity);
        this.e = q30Var;
        this.a = new lf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new lf0(activity);
            this.a[i].getImageReceiver().h1 = new qh((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(bm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], k1f.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        q30 q30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                q30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            q30Var.L0(false, true);
        }
        return true;
    }
}
