// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kka implements GestureDetector.OnGestureListener {
    public final /* synthetic */ fla a;

    public kka(fla flaVar) {
        this.a = flaVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        fla flaVar = this.a;
        flaVar.d.abortAnimation();
        ValueAnimator valueAnimator = flaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            flaVar.Q.cancel();
            flaVar.Q = null;
        }
        flaVar.P = false;
        flaVar.S.x = false;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        fla flaVar = this.a;
        flaVar.d.fling((int) flaVar.e, 0, (int) (-f), 0, (int) flaVar.f, (int) flaVar.h, 0, 0);
        flaVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        fla flaVar = this.a;
        float f3 = flaVar.e + f;
        flaVar.e = f3;
        float f4 = flaVar.f;
        if (f3 < f4) {
            flaVar.e = f4;
            f3 = f4;
        }
        float f5 = flaVar.h;
        if (f3 > f5) {
            flaVar.e = f5;
        }
        flaVar.invalidate();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fla flaVar = this.a;
        ArrayList arrayList = flaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            lka lkaVar = (lka) arrayList.get(i);
            if (((lka) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = flaVar.O;
                int i3 = lkaVar.b;
                if (i2 != i3) {
                    flaVar.c(i3, true, false);
                } else {
                    flaVar.R.k(false);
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
