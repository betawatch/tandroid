// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class so4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so4(ap4 ap4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ap4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                ap4 ap4Var = this.b;
                f6a f6aVar = ap4Var.J;
                if (f6aVar != null && f6aVar.a()) {
                    ap4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ap4Var.J.draw(canvas);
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
                ap4 ap4Var = this.b;
                float[] fArr = ap4Var.S;
                qo4 qo4Var = ap4Var.T;
                boolean z2 = ap4Var.d;
                dl8 dl8Var = ap4Var.b;
                if (ap4Var.N || ap4Var.O || ap4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        ap4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        ul.f3(qo4Var, 500L);
                    } else {
                        ap4Var.R = false;
                        dl8Var.Y();
                        ul.r(qo4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    ap4Var.R = false;
                    dl8Var.Y();
                    ul.r(qo4Var);
                } else if (actionMasked == 2 && dl8Var.K()) {
                    dl8Var.a0(motionEvent.getX());
                }
                if (ap4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-ap4Var.w.getX(), -ap4Var.w.getY());
                    boolean dispatchTouchEvent = ap4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        ap4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = ap4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !ap4Var.s.isInProgress() && ap4Var.t.G(motionEvent);
                if (!ap4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        ap4Var.u = false;
                        ap4Var.v = false;
                        if (z2) {
                            if (ap4Var.h() > ap4Var.A / 4.0f) {
                                ap4Var.o();
                            } else if (ap4Var.j.getAlpha() != 1.0f) {
                                ap4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        jxa jxaVar = ap4Var.G;
                        if (!jxaVar.f) {
                            jxaVar.b = ap4Var.E;
                            jxaVar.c = true;
                            jxaVar.m.i = ap4.p(r1, ap4Var.A);
                            ap4Var.G.h();
                        }
                        jxa jxaVar2 = ap4Var.H;
                        if (!jxaVar2.f) {
                            jxaVar2.b = ap4Var.F;
                            jxaVar2.c = true;
                            jxaVar2.m.i = ap4.e(r1, ap4Var.B);
                            ap4Var.H.h();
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
                ap4 ap4Var = this.b;
                omc omcVar = ap4Var.I;
                if (omcVar.j) {
                    omcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    omcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                ap4Var.b.E0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
