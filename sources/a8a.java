// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class a8a implements GestureDetector.OnGestureListener {
    public final /* synthetic */ v8a a;

    public a8a(v8a v8aVar) {
        this.a = v8aVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        v8a v8aVar = this.a;
        v8aVar.d.abortAnimation();
        ValueAnimator valueAnimator = v8aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            v8aVar.N.cancel();
            v8aVar.N = null;
        }
        v8aVar.M = false;
        v8aVar.P.x = false;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        v8a v8aVar = this.a;
        v8aVar.d.fling((int) v8aVar.e, 0, (int) (-f), 0, (int) v8aVar.f, (int) v8aVar.h, 0, 0);
        v8aVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        v8a v8aVar = this.a;
        float f3 = v8aVar.e + f;
        v8aVar.e = f3;
        float f4 = v8aVar.f;
        if (f3 < f4) {
            v8aVar.e = f4;
            f3 = f4;
        }
        float f5 = v8aVar.h;
        if (f3 > f5) {
            v8aVar.e = f5;
        }
        v8aVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        v8a v8aVar = this.a;
        ArrayList arrayList = v8aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            b8a b8aVar = (b8a) arrayList.get(i);
            if (((b8a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = v8aVar.L;
                int i3 = b8aVar.b;
                if (i2 != i3) {
                    v8aVar.c(i3, true, false);
                } else {
                    v8aVar.O.k(false);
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
