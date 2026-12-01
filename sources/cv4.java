// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cv4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public cv4(hv4 hv4Var, int i) {
        this.b = hv4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        hv4 hv4Var = this.b;
        ValueAnimator valueAnimator = hv4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            hv4Var.d0.cancel();
            hv4Var.d0 = null;
        }
        AnimatorSet animatorSet = hv4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            hv4Var.e0.cancel();
            hv4Var.e0 = null;
        }
        gl.r(hv4Var.f0);
        hv4Var.a = true;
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
        xu4 xu4Var = this.b.b;
        if (this.a == 4) {
            xu4Var.d -= f * 0.5f;
            xu4Var.i -= f2 * 0.05f;
            return true;
        }
        xu4Var.d = (f * 0.5f) + xu4Var.d;
        xu4Var.i = (f2 * 0.05f) + xu4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        gl.e3(new bv4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
