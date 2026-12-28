// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gq4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gq4(oq4 oq4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = oq4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                oq4 oq4Var = this.b;
                j7a j7aVar = oq4Var.K;
                if (j7aVar != null && j7aVar.a()) {
                    oq4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    oq4Var.K.draw(canvas);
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
                oq4 oq4Var = this.b;
                float[] fArr = oq4Var.T;
                eq4 eq4Var = oq4Var.U;
                boolean z2 = oq4Var.d;
                um8 um8Var = oq4Var.b;
                if (oq4Var.O || oq4Var.P || oq4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        oq4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        nm.i3(eq4Var, 500L);
                    } else {
                        oq4Var.S = false;
                        um8Var.K();
                        nm.r(eq4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    oq4Var.S = false;
                    um8Var.K();
                    nm.r(eq4Var);
                } else if (actionMasked == 2 && um8Var.z()) {
                    um8Var.N(motionEvent.getX());
                }
                if (oq4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-oq4Var.x.getX(), -oq4Var.x.getY());
                    boolean dispatchTouchEvent = oq4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        oq4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = oq4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !oq4Var.t.isInProgress() && oq4Var.u.x0(motionEvent);
                if (!oq4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        oq4Var.v = false;
                        oq4Var.w = false;
                        if (z2) {
                            if (oq4Var.h() > oq4Var.B / 4.0f) {
                                oq4Var.o();
                            } else if (oq4Var.k.getAlpha() != 1.0f) {
                                oq4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        xxa xxaVar = oq4Var.H;
                        if (!xxaVar.f) {
                            xxaVar.b = oq4Var.F;
                            xxaVar.c = true;
                            xxaVar.m.i = oq4.p(r1, oq4Var.B);
                            oq4Var.H.h();
                        }
                        xxa xxaVar2 = oq4Var.I;
                        if (!xxaVar2.f) {
                            xxaVar2.b = oq4Var.G;
                            xxaVar2.c = true;
                            xxaVar2.m.i = oq4.e(r1, oq4Var.C);
                            oq4Var.I.h();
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
                oq4 oq4Var = this.b;
                jaf jafVar = oq4Var.J;
                if (jafVar.j) {
                    jafVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    jafVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                oq4Var.b.h0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
