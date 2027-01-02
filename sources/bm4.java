// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bm4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm4(jm4 jm4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = jm4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                jm4 jm4Var = this.b;
                ty9 ty9Var = jm4Var.K;
                if (ty9Var != null && ty9Var.a()) {
                    jm4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    jm4Var.K.draw(canvas);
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
                jm4 jm4Var = this.b;
                float[] fArr = jm4Var.T;
                zl4 zl4Var = jm4Var.U;
                boolean z2 = jm4Var.d;
                yg8 yg8Var = jm4Var.b;
                if (jm4Var.O || jm4Var.P || jm4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        jm4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        pm.i3(zl4Var, 500L);
                    } else {
                        jm4Var.S = false;
                        yg8Var.O();
                        pm.r(zl4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    jm4Var.S = false;
                    yg8Var.O();
                    pm.r(zl4Var);
                } else if (actionMasked == 2 && yg8Var.z()) {
                    yg8Var.R(motionEvent.getX());
                }
                if (jm4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-jm4Var.x.getX(), -jm4Var.x.getY());
                    boolean dispatchTouchEvent = jm4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        jm4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = jm4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !jm4Var.t.isInProgress() && jm4Var.u.e0(motionEvent);
                if (!jm4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        jm4Var.v = false;
                        jm4Var.w = false;
                        if (z2) {
                            if (jm4Var.h() > jm4Var.B / 4.0f) {
                                jm4Var.o();
                            } else if (jm4Var.k.getAlpha() != 1.0f) {
                                jm4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        eoa eoaVar = jm4Var.H;
                        if (!eoaVar.f) {
                            eoaVar.b = jm4Var.F;
                            eoaVar.c = true;
                            eoaVar.m.i = jm4.p(r1, jm4Var.B);
                            jm4Var.H.h();
                        }
                        eoa eoaVar2 = jm4Var.I;
                        if (!eoaVar2.f) {
                            eoaVar2.b = jm4Var.G;
                            eoaVar2.c = true;
                            eoaVar2.m.i = jm4.e(r1, jm4Var.C);
                            jm4Var.I.h();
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
                jm4 jm4Var = this.b;
                imf imfVar = jm4Var.J;
                if (imfVar.j) {
                    imfVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    imfVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                jm4Var.b.l0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
