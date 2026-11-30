// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class km3 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ km3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                pub pubVar = (pub) this.b;
                int i = pubVar.a6;
                boolean z = false;
                if (pubVar.Pd == 2 && qu6.d0(i).S() != null) {
                    boolean G5 = pubVar.getMessageObject().G5(k89.b(qu6.d0(i).S()), false);
                    pubVar.z3(pubVar.getMessageObject(), null, false, false, false, false);
                    pubVar.requestLayout();
                    g89.b(false);
                    z = true;
                    if (G5) {
                        qub qubVar = pubVar.Qd;
                        g89.d(qubVar.x, null, qubVar.n[1], null, motionEvent.getX(), motionEvent.getY(), k89.b(qu6.d0(i).S()), pubVar.a6, 0);
                        g89.f();
                    }
                    pubVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 11));
                }
                return z;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                lm3 lm3Var = (lm3) this.b;
                lm3Var.n = true;
                lm3Var.a();
                return true;
            case 1:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                au4 au4Var = ((lm3) this.b).a;
                au4Var.d -= f * 0.5f;
                au4Var.i -= f2 * 0.05f;
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                lm3 lm3Var = (lm3) view;
                au4 au4Var = lm3Var.a;
                if (Math.abs(au4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, lm3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    lm3Var.a();
                    float f = au4Var.d;
                    float f2 = au4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    lm3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    lm3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    lm3Var.d.addUpdateListener(new am(this, f, x, f2, y, (byte) 3));
                    lm3Var.d.addListener(new mn2(this, (byte) 11));
                    lm3Var.d.start();
                    break;
                }
                break;
            case 1:
                j37 j37Var = ((i37) view).e;
                if (!j37Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (j37Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= j37Var.f.getRight() || j37Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= j37Var.f.getBottom())) {
                    j37Var.e(false);
                }
                break;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
