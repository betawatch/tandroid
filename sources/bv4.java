// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bv4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public bv4(gv4 gv4Var, int i) {
        this.b = gv4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        gv4 gv4Var = this.b;
        ValueAnimator valueAnimator = gv4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            gv4Var.d0.cancel();
            gv4Var.d0 = null;
        }
        AnimatorSet animatorSet = gv4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            gv4Var.e0.cancel();
            gv4Var.e0 = null;
        }
        gl.r(gv4Var.f0);
        gv4Var.a = true;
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
        wu4 wu4Var = this.b.b;
        if (this.a == 4) {
            wu4Var.d -= f * 0.5f;
            wu4Var.i -= f2 * 0.05f;
            return true;
        }
        wu4Var.d = (f * 0.5f) + wu4Var.d;
        wu4Var.i = (f2 * 0.05f) + wu4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        gl.e3(new av4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
