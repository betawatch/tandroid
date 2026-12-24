// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jx4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public jx4(ox4 ox4Var, int i) {
        this.b = ox4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ox4 ox4Var = this.b;
        ValueAnimator valueAnimator = ox4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ox4Var.d0.cancel();
            ox4Var.d0 = null;
        }
        AnimatorSet animatorSet = ox4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ox4Var.e0.cancel();
            ox4Var.e0 = null;
        }
        bm.r(ox4Var.f0);
        ox4Var.a = true;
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
        ex4 ex4Var = this.b.b;
        if (this.a == 4) {
            ex4Var.d -= f * 0.5f;
            ex4Var.i -= f2 * 0.05f;
            return true;
        }
        ex4Var.d = (f * 0.5f) + ex4Var.d;
        ex4Var.i = (f2 * 0.05f) + ex4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        bm.h3(new ix4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
