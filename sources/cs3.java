// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cs3 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ cs3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                ctd ctdVar = (ctd) this.b;
                int i = ctdVar.g6;
                boolean z = false;
                if (ctdVar.Ne == 2 && c57.e0(i).T() != null) {
                    boolean V5 = ctdVar.getMessageObject().V5(kl9.b(c57.e0(i).T()), false);
                    ctdVar.N3(ctdVar.getMessageObject(), null, false, false, false, false);
                    ctdVar.requestLayout();
                    gl9.b(false);
                    z = true;
                    if (V5) {
                        ftd ftdVar = ctdVar.Oe;
                        gl9.d(ftdVar.y, null, ftdVar.r[1], null, motionEvent.getX(), motionEvent.getY(), kl9.b(c57.e0(i).T()), ctdVar.g6, 0);
                        gl9.f();
                    }
                    ctdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                ds3 ds3Var = (ds3) this.b;
                ds3Var.n = true;
                ds3Var.a();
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
                z15 z15Var = ((ds3) this.b).a;
                z15Var.d -= f * 0.5f;
                z15Var.i -= f2 * 0.05f;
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
                ds3 ds3Var = (ds3) view;
                z15 z15Var = ds3Var.a;
                if (Math.abs(z15Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, ds3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    ds3Var.a();
                    float f = z15Var.d;
                    float f2 = z15Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ds3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    ds3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    ds3Var.d.addUpdateListener(new tn(this, f, x, f2, y, (byte) 2));
                    ds3Var.d.addListener(new pi2((Object) this, (byte) 16));
                    ds3Var.d.start();
                    break;
                }
                break;
            case 1:
                td7 td7Var = ((sd7) view).e;
                if (!td7Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (td7Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= td7Var.f.getRight() || td7Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= td7Var.f.getBottom())) {
                    td7Var.e(false);
                }
                break;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
