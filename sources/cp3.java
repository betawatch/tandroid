// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cp3 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ cp3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                rle rleVar = (rle) this.b;
                int i = rleVar.g6;
                boolean z = false;
                if (rleVar.Ne == 2 && sy6.e0(i).T() != null) {
                    boolean W5 = rleVar.getMessageObject().W5(id9.c(sy6.e0(i).T()), false);
                    rleVar.N3(rleVar.getMessageObject(), null, false, false, false, false);
                    rleVar.requestLayout();
                    ed9.b(false);
                    z = true;
                    if (W5) {
                        ule uleVar = rleVar.Oe;
                        ed9.d(uleVar.y, null, uleVar.r[1], null, motionEvent.getX(), motionEvent.getY(), id9.c(sy6.e0(i).T()), rleVar.g6, 0);
                        ed9.f();
                    }
                    rleVar.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 10));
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
                dp3 dp3Var = (dp3) this.b;
                dp3Var.n = true;
                dp3Var.a();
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
                ay4 ay4Var = ((dp3) this.b).a;
                ay4Var.d -= f * 0.5f;
                ay4Var.i -= f2 * 0.05f;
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
                dp3 dp3Var = (dp3) view;
                ay4 ay4Var = dp3Var.a;
                if (Math.abs(ay4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, dp3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    dp3Var.a();
                    float f = ay4Var.d;
                    float f2 = ay4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dp3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    dp3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    dp3Var.d.addUpdateListener(new gn(this, f, x, f2, y, (byte) 2));
                    dp3Var.d.addListener(new ch2((Object) this, (byte) 15));
                    dp3Var.d.start();
                    break;
                }
                break;
            case 1:
                j77 j77Var = ((i77) view).e;
                if (!j77Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (j77Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= j77Var.f.getRight() || j77Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= j77Var.f.getBottom())) {
                    j77Var.e(false);
                }
                break;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
