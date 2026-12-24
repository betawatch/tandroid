// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class lp4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lp4(tp4 tp4Var, Activity activity, byte b) {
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
                y9a y9aVar = tp4Var.J;
                if (y9aVar != null && y9aVar.a()) {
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
                jp4 jp4Var = tp4Var.T;
                boolean z2 = tp4Var.d;
                wo8 wo8Var = tp4Var.b;
                if (tp4Var.N || tp4Var.O || tp4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        tp4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        bm.h3(jp4Var, 500L);
                    } else {
                        tp4Var.R = false;
                        wo8Var.V();
                        bm.r(jp4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    tp4Var.R = false;
                    wo8Var.V();
                    bm.r(jp4Var);
                } else if (actionMasked == 2 && wo8Var.F()) {
                    wo8Var.Y(motionEvent.getX());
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
                boolean z3 = !tp4Var.s.isInProgress() && tp4Var.t.P(motionEvent);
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
                        l1b l1bVar = tp4Var.G;
                        if (!l1bVar.f) {
                            l1bVar.b = tp4Var.E;
                            l1bVar.c = true;
                            l1bVar.m.i = tp4.p(r1, tp4Var.A);
                            tp4Var.G.h();
                        }
                        l1b l1bVar2 = tp4Var.H;
                        if (!l1bVar2.f) {
                            l1bVar2.b = tp4Var.F;
                            l1bVar2.c = true;
                            l1bVar2.m.i = tp4.e(r1, tp4Var.B);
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
                jsc jscVar = tp4Var.I;
                if (jscVar.j) {
                    jscVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    jscVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                tp4Var.b.s0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
