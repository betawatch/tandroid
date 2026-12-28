// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fy4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public fy4(ky4 ky4Var, int i) {
        this.b = ky4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ky4 ky4Var = this.b;
        ValueAnimator valueAnimator = ky4Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ky4Var.g0.cancel();
            ky4Var.g0 = null;
        }
        AnimatorSet animatorSet = ky4Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ky4Var.h0.cancel();
            ky4Var.h0 = null;
        }
        nm.r(ky4Var.i0);
        ky4Var.a = true;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.b.g();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ay4 ay4Var = this.b.b;
        if (this.a == 4) {
            ay4Var.d -= f * 0.5f;
            ay4Var.i -= f2 * 0.05f;
            return true;
        }
        ay4Var.d = (f * 0.5f) + ay4Var.d;
        ay4Var.i = (f2 * 0.05f) + ay4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        nm.i3(new ey4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
