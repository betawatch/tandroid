// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class tm4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm4(an4 an4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = an4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                an4 an4Var = this.b;
                v1a v1aVar = an4Var.J;
                if (v1aVar != null && v1aVar.a()) {
                    an4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    an4Var.J.draw(canvas);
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
                an4 an4Var = this.b;
                float[] fArr = an4Var.S;
                rm4 rm4Var = an4Var.T;
                boolean z2 = an4Var.d;
                ug8 ug8Var = an4Var.b;
                if (an4Var.N || an4Var.O || an4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        an4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        hm.d3(rm4Var, 500L);
                    } else {
                        an4Var.R = false;
                        ug8Var.S();
                        hm.r(rm4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    an4Var.R = false;
                    ug8Var.S();
                    hm.r(rm4Var);
                } else if (actionMasked == 2 && ug8Var.G()) {
                    ug8Var.U(motionEvent.getX());
                }
                if (an4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-an4Var.w.getX(), -an4Var.w.getY());
                    boolean dispatchTouchEvent = an4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        an4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = an4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !an4Var.s.isInProgress() && an4Var.t.F(motionEvent);
                if (!an4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        an4Var.u = false;
                        an4Var.v = false;
                        if (z2) {
                            if (an4Var.h() > an4Var.A / 4.0f) {
                                an4Var.o();
                            } else if (an4Var.j.getAlpha() != 1.0f) {
                                an4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        qsa qsaVar = an4Var.G;
                        if (!qsaVar.f) {
                            qsaVar.b = an4Var.E;
                            qsaVar.c = true;
                            qsaVar.m.i = an4.p(r1, an4Var.A);
                            an4Var.G.h();
                        }
                        qsa qsaVar2 = an4Var.H;
                        if (!qsaVar2.f) {
                            qsaVar2.b = an4Var.F;
                            qsaVar2.c = true;
                            qsaVar2.m.i = an4.e(r1, an4Var.B);
                            an4Var.H.h();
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
                an4 an4Var = this.b;
                thc thcVar = an4Var.I;
                if (thcVar.j) {
                    thcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    thcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                an4Var.b.v0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
