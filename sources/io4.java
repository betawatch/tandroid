// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class io4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io4(qo4 qo4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = qo4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                qo4 qo4Var = this.b;
                n4a n4aVar = qo4Var.J;
                if (n4aVar != null && n4aVar.a()) {
                    qo4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    qo4Var.J.draw(canvas);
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
                qo4 qo4Var = this.b;
                float[] fArr = qo4Var.S;
                go4 go4Var = qo4Var.T;
                boolean z2 = qo4Var.d;
                oj8 oj8Var = qo4Var.b;
                if (qo4Var.N || qo4Var.O || qo4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        qo4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        ol.e3(go4Var, 500L);
                    } else {
                        qo4Var.R = false;
                        oj8Var.R();
                        ol.r(go4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    qo4Var.R = false;
                    oj8Var.R();
                    ol.r(go4Var);
                } else if (actionMasked == 2 && oj8Var.D()) {
                    oj8Var.T(motionEvent.getX());
                }
                if (qo4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-qo4Var.w.getX(), -qo4Var.w.getY());
                    boolean dispatchTouchEvent = qo4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        qo4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = qo4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !qo4Var.s.isInProgress() && qo4Var.t.Y(motionEvent);
                if (!qo4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        qo4Var.u = false;
                        qo4Var.v = false;
                        if (z2) {
                            if (qo4Var.h() > qo4Var.A / 4.0f) {
                                qo4Var.o();
                            } else if (qo4Var.j.getAlpha() != 1.0f) {
                                qo4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        nva nvaVar = qo4Var.G;
                        if (!nvaVar.f) {
                            nvaVar.b = qo4Var.E;
                            nvaVar.c = true;
                            nvaVar.m.i = qo4.p(r1, qo4Var.A);
                            qo4Var.G.h();
                        }
                        nva nvaVar2 = qo4Var.H;
                        if (!nvaVar2.f) {
                            nvaVar2.b = qo4Var.F;
                            nvaVar2.c = true;
                            nvaVar2.m.i = qo4.e(r1, qo4Var.B);
                            qo4Var.H.h();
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
                qo4 qo4Var = this.b;
                tkc tkcVar = qo4Var.I;
                if (tkcVar.j) {
                    tkcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tkcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                qo4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
