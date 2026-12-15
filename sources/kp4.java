// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class kp4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kp4(rp4 rp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = rp4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                rp4 rp4Var = this.b;
                x7a x7aVar = rp4Var.J;
                if (x7aVar != null && x7aVar.a()) {
                    rp4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    rp4Var.J.draw(canvas);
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
                rp4 rp4Var = this.b;
                float[] fArr = rp4Var.S;
                ip4 ip4Var = rp4Var.T;
                boolean z2 = rp4Var.d;
                an8 an8Var = rp4Var.b;
                if (rp4Var.N || rp4Var.O || rp4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        rp4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        bm.g3(ip4Var, 500L);
                    } else {
                        rp4Var.R = false;
                        an8Var.P0();
                        bm.r(ip4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    rp4Var.R = false;
                    an8Var.P0();
                    bm.r(ip4Var);
                } else if (actionMasked == 2 && an8Var.U()) {
                    an8Var.W0(motionEvent.getX());
                }
                if (rp4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-rp4Var.w.getX(), -rp4Var.w.getY());
                    boolean dispatchTouchEvent = rp4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        rp4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = rp4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !rp4Var.s.isInProgress() && rp4Var.t.y(motionEvent);
                if (!rp4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        rp4Var.u = false;
                        rp4Var.v = false;
                        if (z2) {
                            if (rp4Var.h() > rp4Var.A / 4.0f) {
                                rp4Var.o();
                            } else if (rp4Var.j.getAlpha() != 1.0f) {
                                rp4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        jza jzaVar = rp4Var.G;
                        if (!jzaVar.f) {
                            jzaVar.b = rp4Var.E;
                            jzaVar.c = true;
                            jzaVar.m.i = rp4.p(r1, rp4Var.A);
                            rp4Var.G.h();
                        }
                        jza jzaVar2 = rp4Var.H;
                        if (!jzaVar2.f) {
                            jzaVar2.b = rp4Var.F;
                            jzaVar2.c = true;
                            jzaVar2.m.i = rp4.e(r1, rp4Var.B);
                            rp4Var.H.h();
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
                rp4 rp4Var = this.b;
                toc tocVar = rp4Var.I;
                if (tocVar.j) {
                    tocVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tocVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                rp4Var.b.p2(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
