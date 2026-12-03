// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ho4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho4(po4 po4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = po4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                po4 po4Var = this.b;
                m4a m4aVar = po4Var.J;
                if (m4aVar != null && m4aVar.a()) {
                    po4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    po4Var.J.draw(canvas);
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
                po4 po4Var = this.b;
                float[] fArr = po4Var.S;
                fo4 fo4Var = po4Var.T;
                boolean z2 = po4Var.d;
                nj8 nj8Var = po4Var.b;
                if (po4Var.N || po4Var.O || po4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        po4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        ol.e3(fo4Var, 500L);
                    } else {
                        po4Var.R = false;
                        nj8Var.R();
                        ol.r(fo4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    po4Var.R = false;
                    nj8Var.R();
                    ol.r(fo4Var);
                } else if (actionMasked == 2 && nj8Var.D()) {
                    nj8Var.T(motionEvent.getX());
                }
                if (po4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-po4Var.w.getX(), -po4Var.w.getY());
                    boolean dispatchTouchEvent = po4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        po4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = po4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !po4Var.s.isInProgress() && po4Var.t.Y(motionEvent);
                if (!po4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        po4Var.u = false;
                        po4Var.v = false;
                        if (z2) {
                            if (po4Var.h() > po4Var.A / 4.0f) {
                                po4Var.o();
                            } else if (po4Var.j.getAlpha() != 1.0f) {
                                po4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        mva mvaVar = po4Var.G;
                        if (!mvaVar.f) {
                            mvaVar.b = po4Var.E;
                            mvaVar.c = true;
                            mvaVar.m.i = po4.p(r1, po4Var.A);
                            po4Var.G.h();
                        }
                        mva mvaVar2 = po4Var.H;
                        if (!mvaVar2.f) {
                            mvaVar2.b = po4Var.F;
                            mvaVar2.c = true;
                            mvaVar2.m.i = po4.e(r1, po4Var.B);
                            po4Var.H.h();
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
                po4 po4Var = this.b;
                skc skcVar = po4Var.I;
                if (skcVar.j) {
                    skcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    skcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                po4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
