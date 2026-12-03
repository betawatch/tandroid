// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class jo4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo4(ro4 ro4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ro4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                ro4 ro4Var = this.b;
                n4a n4aVar = ro4Var.J;
                if (n4aVar != null && n4aVar.a()) {
                    ro4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ro4Var.J.draw(canvas);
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
                ro4 ro4Var = this.b;
                float[] fArr = ro4Var.S;
                ho4 ho4Var = ro4Var.T;
                boolean z2 = ro4Var.d;
                oj8 oj8Var = ro4Var.b;
                if (ro4Var.N || ro4Var.O || ro4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        ro4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        pl.f3(ho4Var, 500L);
                    } else {
                        ro4Var.R = false;
                        oj8Var.R();
                        pl.r(ho4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    ro4Var.R = false;
                    oj8Var.R();
                    pl.r(ho4Var);
                } else if (actionMasked == 2 && oj8Var.D()) {
                    oj8Var.T(motionEvent.getX());
                }
                if (ro4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-ro4Var.w.getX(), -ro4Var.w.getY());
                    boolean dispatchTouchEvent = ro4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        ro4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = ro4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !ro4Var.s.isInProgress() && ro4Var.t.Y(motionEvent);
                if (!ro4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        ro4Var.u = false;
                        ro4Var.v = false;
                        if (z2) {
                            if (ro4Var.h() > ro4Var.A / 4.0f) {
                                ro4Var.o();
                            } else if (ro4Var.j.getAlpha() != 1.0f) {
                                ro4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        nva nvaVar = ro4Var.G;
                        if (!nvaVar.f) {
                            nvaVar.b = ro4Var.E;
                            nvaVar.c = true;
                            nvaVar.m.i = ro4.p(r1, ro4Var.A);
                            ro4Var.G.h();
                        }
                        nva nvaVar2 = ro4Var.H;
                        if (!nvaVar2.f) {
                            nvaVar2.b = ro4Var.F;
                            nvaVar2.c = true;
                            nvaVar2.m.i = ro4.e(r1, ro4Var.B);
                            ro4Var.H.h();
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
                ro4 ro4Var = this.b;
                tkc tkcVar = ro4Var.I;
                if (tkcVar.j) {
                    tkcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tkcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                ro4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
