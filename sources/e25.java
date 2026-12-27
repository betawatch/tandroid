// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e25 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j25 b;

    /* JADX WARN: Multi-variable type inference failed */
    public e25(j25 j25Var, int i) {
        this.b = j25Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        j25 j25Var = this.b;
        ValueAnimator valueAnimator = j25Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            j25Var.g0.cancel();
            j25Var.g0 = null;
        }
        AnimatorSet animatorSet = j25Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            j25Var.h0.cancel();
            j25Var.h0 = null;
        }
        an.r(j25Var.i0);
        j25Var.a = true;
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
        z15 z15Var = this.b.b;
        if (this.a == 4) {
            z15Var.d -= f * 0.5f;
            z15Var.i -= f2 * 0.05f;
            return true;
        }
        z15Var.d = (f * 0.5f) + z15Var.d;
        z15Var.i = (f2 * 0.05f) + z15Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        an.i3(new d25(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
