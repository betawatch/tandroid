// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f30 extends FrameLayout {
    public final mf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ p30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f30(p30 p30Var, Activity activity) {
        super(activity);
        this.e = p30Var;
        this.a = new mf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new mf0(activity);
            this.a[i].getImageReceiver().h1 = new qh((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(bm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], x2f.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        p30 p30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                p30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            p30Var.L0(false, true);
        }
        return true;
    }
}
