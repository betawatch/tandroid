// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class np4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ np4(up4 up4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = up4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                up4 up4Var = this.b;
                b8a b8aVar = up4Var.J;
                if (b8aVar != null && b8aVar.a()) {
                    up4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    up4Var.J.draw(canvas);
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
                up4 up4Var = this.b;
                float[] fArr = up4Var.S;
                lp4 lp4Var = up4Var.T;
                boolean z2 = up4Var.d;
                en8 en8Var = up4Var.b;
                if (up4Var.N || up4Var.O || up4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        up4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        bm.g3(lp4Var, 500L);
                    } else {
                        up4Var.R = false;
                        en8Var.P0();
                        bm.r(lp4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    up4Var.R = false;
                    en8Var.P0();
                    bm.r(lp4Var);
                } else if (actionMasked == 2 && en8Var.U()) {
                    en8Var.W0(motionEvent.getX());
                }
                if (up4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-up4Var.w.getX(), -up4Var.w.getY());
                    boolean dispatchTouchEvent = up4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        up4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = up4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !up4Var.s.isInProgress() && up4Var.t.y(motionEvent);
                if (!up4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        up4Var.u = false;
                        up4Var.v = false;
                        if (z2) {
                            if (up4Var.h() > up4Var.A / 4.0f) {
                                up4Var.o();
                            } else if (up4Var.j.getAlpha() != 1.0f) {
                                up4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        nza nzaVar = up4Var.G;
                        if (!nzaVar.f) {
                            nzaVar.b = up4Var.E;
                            nzaVar.c = true;
                            nzaVar.m.i = up4.p(r1, up4Var.A);
                            up4Var.G.h();
                        }
                        nza nzaVar2 = up4Var.H;
                        if (!nzaVar2.f) {
                            nzaVar2.b = up4Var.F;
                            nzaVar2.c = true;
                            nzaVar2.m.i = up4.e(r1, up4Var.B);
                            up4Var.H.h();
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
                up4 up4Var = this.b;
                cpc cpcVar = up4Var.I;
                if (cpcVar.j) {
                    cpcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    cpcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                up4Var.b.p2(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
