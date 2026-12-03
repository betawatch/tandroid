// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class p8a implements GestureDetector.OnGestureListener {
    public final /* synthetic */ k9a a;

    public p8a(k9a k9aVar) {
        this.a = k9aVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        k9a k9aVar = this.a;
        k9aVar.d.abortAnimation();
        ValueAnimator valueAnimator = k9aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            k9aVar.N.cancel();
            k9aVar.N = null;
        }
        k9aVar.M = false;
        k9aVar.P.x = false;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k9a k9aVar = this.a;
        k9aVar.d.fling((int) k9aVar.e, 0, (int) (-f), 0, (int) k9aVar.f, (int) k9aVar.h, 0, 0);
        k9aVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k9a k9aVar = this.a;
        float f3 = k9aVar.e + f;
        k9aVar.e = f3;
        float f4 = k9aVar.f;
        if (f3 < f4) {
            k9aVar.e = f4;
            f3 = f4;
        }
        float f5 = k9aVar.h;
        if (f3 > f5) {
            k9aVar.e = f5;
        }
        k9aVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        k9a k9aVar = this.a;
        ArrayList arrayList = k9aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            q8a q8aVar = (q8a) arrayList.get(i);
            if (((q8a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = k9aVar.L;
                int i3 = q8aVar.b;
                if (i2 != i3) {
                    k9aVar.c(i3, true, false);
                } else {
                    k9aVar.O.k(false);
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
