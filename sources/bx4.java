// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bx4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public bx4(gx4 gx4Var, int i) {
        this.b = gx4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        gx4 gx4Var = this.b;
        ValueAnimator valueAnimator = gx4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            gx4Var.d0.cancel();
            gx4Var.d0 = null;
        }
        AnimatorSet animatorSet = gx4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            gx4Var.e0.cancel();
            gx4Var.e0 = null;
        }
        bm.r(gx4Var.f0);
        gx4Var.a = true;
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
        ww4 ww4Var = this.b.b;
        if (this.a == 4) {
            ww4Var.d -= f * 0.5f;
            ww4Var.i -= f2 * 0.05f;
            return true;
        }
        ww4Var.d = (f * 0.5f) + ww4Var.d;
        ww4Var.i = (f2 * 0.05f) + ww4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        bm.g3(new ax4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
