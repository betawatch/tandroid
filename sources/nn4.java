// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class nn4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nn4(wn4 wn4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = wn4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                wn4 wn4Var = this.b;
                x3a x3aVar = wn4Var.J;
                if (x3aVar != null && x3aVar.a()) {
                    wn4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    wn4Var.J.draw(canvas);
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
                wn4 wn4Var = this.b;
                float[] fArr = wn4Var.S;
                ln4 ln4Var = wn4Var.T;
                boolean z2 = wn4Var.d;
                yi8 yi8Var = wn4Var.b;
                if (wn4Var.N || wn4Var.O || wn4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        wn4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        gl.e3(ln4Var, 500L);
                    } else {
                        wn4Var.R = false;
                        yi8Var.Q();
                        gl.r(ln4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    wn4Var.R = false;
                    yi8Var.Q();
                    gl.r(ln4Var);
                } else if (actionMasked == 2 && yi8Var.D()) {
                    yi8Var.S(motionEvent.getX());
                }
                if (wn4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-wn4Var.w.getX(), -wn4Var.w.getY());
                    boolean dispatchTouchEvent = wn4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        wn4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = wn4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !wn4Var.s.isInProgress() && wn4Var.t.W(motionEvent);
                if (!wn4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        wn4Var.u = false;
                        wn4Var.v = false;
                        if (z2) {
                            if (wn4Var.h() > wn4Var.A / 4.0f) {
                                wn4Var.o();
                            } else if (wn4Var.j.getAlpha() != 1.0f) {
                                wn4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        uua uuaVar = wn4Var.G;
                        if (!uuaVar.f) {
                            uuaVar.b = wn4Var.E;
                            uuaVar.c = true;
                            uuaVar.m.i = wn4.p(r1, wn4Var.A);
                            wn4Var.G.h();
                        }
                        uua uuaVar2 = wn4Var.H;
                        if (!uuaVar2.f) {
                            uuaVar2.b = wn4Var.F;
                            uuaVar2.c = true;
                            uuaVar2.m.i = wn4.e(r1, wn4Var.B);
                            wn4Var.H.h();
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
                wn4 wn4Var = this.b;
                yjc yjcVar = wn4Var.I;
                if (yjcVar.j) {
                    yjcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    yjcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                wn4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
