// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h15 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;

    /* JADX WARN: Multi-variable type inference failed */
    public h15(m15 m15Var, int i) {
        this.b = m15Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        m15 m15Var = this.b;
        ValueAnimator valueAnimator = m15Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            m15Var.g0.cancel();
            m15Var.g0 = null;
        }
        AnimatorSet animatorSet = m15Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            m15Var.h0.cancel();
            m15Var.h0 = null;
        }
        cm.r(m15Var.i0);
        m15Var.a = true;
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
        b15 b15Var = this.b.b;
        if (this.a == 4) {
            b15Var.d -= f * 0.5f;
            b15Var.i -= f2 * 0.05f;
            return true;
        }
        b15Var.d = (f * 0.5f) + b15Var.d;
        b15Var.i = (f2 * 0.05f) + b15Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        cm.g3(new f15(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
