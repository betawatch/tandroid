// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t30 extends FrameLayout {
    public final vf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ d40 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t30(d40 d40Var, Activity activity) {
        super(activity);
        this.e = d40Var;
        this.a = new vf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new vf0(activity);
            this.a[i].getImageReceiver().k1 = new ri((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(pm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], f2i.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        d40 d40Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                d40Var.M0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            d40Var.M0(false, true);
        }
        return true;
    }
}
