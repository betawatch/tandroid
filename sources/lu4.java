// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lu4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu4(su4 su4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = su4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                su4 su4Var = this.b;
                lha lhaVar = su4Var.K;
                if (lhaVar != null && lhaVar.a()) {
                    su4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    su4Var.K.draw(canvas);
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
                su4 su4Var = this.b;
                float[] fArr = su4Var.T;
                ju4 ju4Var = su4Var.U;
                boolean z2 = su4Var.d;
                iv8 iv8Var = su4Var.b;
                if (su4Var.O || su4Var.P || su4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        su4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        cn.h3(ju4Var, 500L);
                    } else {
                        su4Var.S = false;
                        iv8Var.W();
                        cn.r(ju4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    su4Var.S = false;
                    iv8Var.W();
                    cn.r(ju4Var);
                } else if (actionMasked == 2 && iv8Var.B()) {
                    iv8Var.Z(motionEvent.getX());
                }
                if (su4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-su4Var.x.getX(), -su4Var.x.getY());
                    boolean dispatchTouchEvent = su4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        su4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = su4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !su4Var.t.isInProgress() && su4Var.u.u(motionEvent);
                if (!su4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        su4Var.v = false;
                        su4Var.w = false;
                        if (z2) {
                            if (su4Var.h() > su4Var.B / 4.0f) {
                                su4Var.o();
                            } else if (su4Var.k.getAlpha() != 1.0f) {
                                su4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        g9b g9bVar = su4Var.H;
                        if (!g9bVar.f) {
                            g9bVar.b = su4Var.F;
                            g9bVar.c = true;
                            g9bVar.m.i = su4.p(r1, su4Var.B);
                            su4Var.H.h();
                        }
                        g9b g9bVar2 = su4Var.I;
                        if (!g9bVar2.f) {
                            g9bVar2.b = su4Var.G;
                            g9bVar2.c = true;
                            g9bVar2.m.i = su4.e(r1, su4Var.C);
                            su4Var.I.h();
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
                su4 su4Var = this.b;
                t0d t0dVar = su4Var.J;
                if (t0dVar.j) {
                    t0dVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    t0dVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                su4Var.b.z0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
