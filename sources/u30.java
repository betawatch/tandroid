// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u30 extends FrameLayout {
    public final wf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ e40 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u30(e40 e40Var, Activity activity) {
        super(activity);
        this.e = e40Var;
        this.a = new wf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new wf0(activity);
            this.a[i].getImageReceiver().k1 = new qi((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(pm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], g2i.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        e40 e40Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                e40Var.M0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            e40Var.M0(false, true);
        }
        return true;
    }
}
