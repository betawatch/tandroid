// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class on4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on4(xn4 xn4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = xn4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                xn4 xn4Var = this.b;
                w3a w3aVar = xn4Var.J;
                if (w3aVar != null && w3aVar.a()) {
                    xn4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    xn4Var.J.draw(canvas);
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
                xn4 xn4Var = this.b;
                float[] fArr = xn4Var.S;
                mn4 mn4Var = xn4Var.T;
                boolean z2 = xn4Var.d;
                xi8 xi8Var = xn4Var.b;
                if (xn4Var.N || xn4Var.O || xn4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        xn4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        gl.e3(mn4Var, 500L);
                    } else {
                        xn4Var.R = false;
                        xi8Var.Q();
                        gl.r(mn4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    xn4Var.R = false;
                    xi8Var.Q();
                    gl.r(mn4Var);
                } else if (actionMasked == 2 && xi8Var.D()) {
                    xi8Var.S(motionEvent.getX());
                }
                if (xn4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-xn4Var.w.getX(), -xn4Var.w.getY());
                    boolean dispatchTouchEvent = xn4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        xn4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = xn4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !xn4Var.s.isInProgress() && xn4Var.t.W(motionEvent);
                if (!xn4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        xn4Var.u = false;
                        xn4Var.v = false;
                        if (z2) {
                            if (xn4Var.h() > xn4Var.A / 4.0f) {
                                xn4Var.o();
                            } else if (xn4Var.j.getAlpha() != 1.0f) {
                                xn4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        tua tuaVar = xn4Var.G;
                        if (!tuaVar.f) {
                            tuaVar.b = xn4Var.E;
                            tuaVar.c = true;
                            tuaVar.m.i = xn4.p(r1, xn4Var.A);
                            xn4Var.G.h();
                        }
                        tua tuaVar2 = xn4Var.H;
                        if (!tuaVar2.f) {
                            tuaVar2.b = xn4Var.F;
                            tuaVar2.c = true;
                            tuaVar2.m.i = xn4.e(r1, xn4Var.B);
                            xn4Var.H.h();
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
                xn4 xn4Var = this.b;
                vjc vjcVar = xn4Var.I;
                if (vjcVar.j) {
                    vjcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    vjcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                xn4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
