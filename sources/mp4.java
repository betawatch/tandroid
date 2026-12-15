// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mp4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mp4(tp4 tp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = tp4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                tp4 tp4Var = this.b;
                a8a a8aVar = tp4Var.J;
                if (a8aVar != null && a8aVar.a()) {
                    tp4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tp4Var.J.draw(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009b, code lost:
    
        if (r3 == false) goto L39;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.a) {
            case 1:
                tp4 tp4Var = this.b;
                float[] fArr = tp4Var.S;
                kp4 kp4Var = tp4Var.T;
                boolean z2 = tp4Var.d;
                dn8 dn8Var = tp4Var.b;
                if (tp4Var.N || tp4Var.O || tp4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        tp4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        bm.g3(kp4Var, 500L);
                    } else {
                        tp4Var.R = false;
                        dn8Var.P0();
                        bm.r(kp4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    tp4Var.R = false;
                    dn8Var.P0();
                    bm.r(kp4Var);
                } else if (actionMasked == 2 && dn8Var.U()) {
                    dn8Var.W0(motionEvent.getX());
                }
                if (tp4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-tp4Var.w.getX(), -tp4Var.w.getY());
                    boolean dispatchTouchEvent = tp4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        tp4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = tp4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !tp4Var.s.isInProgress() && tp4Var.t.y(motionEvent);
                if (!tp4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        tp4Var.u = false;
                        tp4Var.v = false;
                        if (z2) {
                            if (tp4Var.h() > tp4Var.A / 4.0f) {
                                tp4Var.o();
                            } else if (tp4Var.j.getAlpha() != 1.0f) {
                                tp4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        mza mzaVar = tp4Var.G;
                        if (!mzaVar.f) {
                            mzaVar.b = tp4Var.E;
                            mzaVar.c = true;
                            mzaVar.m.i = tp4.p(r1, tp4Var.A);
                            tp4Var.G.h();
                        }
                        mza mzaVar2 = tp4Var.H;
                        if (!mzaVar2.f) {
                            mzaVar2.b = tp4Var.F;
                            mzaVar2.c = true;
                            mzaVar2.m.i = tp4.e(r1, tp4Var.B);
                            tp4Var.H.h();
                        }
                    }
                    if (!z && !z3) {
                        return false;
                    }
                }
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tp4 tp4Var = this.b;
                apc apcVar = tp4Var.I;
                if (apcVar.j) {
                    apcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    apcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                tp4Var.b.p2(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
