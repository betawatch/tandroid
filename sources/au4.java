// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class au4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public au4(fu4 fu4Var, int i) {
        this.b = fu4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        fu4 fu4Var = this.b;
        ValueAnimator valueAnimator = fu4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            fu4Var.d0.cancel();
            fu4Var.d0 = null;
        }
        AnimatorSet animatorSet = fu4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            fu4Var.e0.cancel();
            fu4Var.e0 = null;
        }
        gl.r(fu4Var.f0);
        fu4Var.a = true;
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
        vt4 vt4Var = this.b.b;
        if (this.a == 4) {
            vt4Var.d -= f * 0.5f;
            vt4Var.i -= f2 * 0.05f;
            return true;
        }
        vt4Var.d = (f * 0.5f) + vt4Var.d;
        vt4Var.i = (f2 * 0.05f) + vt4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        gl.e3(new zt4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
