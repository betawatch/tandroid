// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ro4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro4(zo4 zo4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = zo4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                zo4 zo4Var = this.b;
                v5a v5aVar = zo4Var.J;
                if (v5aVar != null && v5aVar.a()) {
                    zo4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    zo4Var.J.draw(canvas);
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
                zo4 zo4Var = this.b;
                float[] fArr = zo4Var.S;
                po4 po4Var = zo4Var.T;
                boolean z2 = zo4Var.d;
                wk8 wk8Var = zo4Var.b;
                if (zo4Var.N || zo4Var.O || zo4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        zo4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        pl.f3(po4Var, 500L);
                    } else {
                        zo4Var.R = false;
                        wk8Var.P();
                        pl.r(po4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    zo4Var.R = false;
                    wk8Var.P();
                    pl.r(po4Var);
                } else if (actionMasked == 2 && wk8Var.B()) {
                    wk8Var.R(motionEvent.getX());
                }
                if (zo4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-zo4Var.w.getX(), -zo4Var.w.getY());
                    boolean dispatchTouchEvent = zo4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        zo4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = zo4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !zo4Var.s.isInProgress() && zo4Var.t.E(motionEvent);
                if (!zo4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        zo4Var.u = false;
                        zo4Var.v = false;
                        if (z2) {
                            if (zo4Var.h() > zo4Var.A / 4.0f) {
                                zo4Var.o();
                            } else if (zo4Var.j.getAlpha() != 1.0f) {
                                zo4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        axa axaVar = zo4Var.G;
                        if (!axaVar.f) {
                            axaVar.b = zo4Var.E;
                            axaVar.c = true;
                            axaVar.m.i = zo4.p(r1, zo4Var.A);
                            zo4Var.G.h();
                        }
                        axa axaVar2 = zo4Var.H;
                        if (!axaVar2.f) {
                            axaVar2.b = zo4Var.F;
                            axaVar2.c = true;
                            axaVar2.m.i = zo4.e(r1, zo4Var.B);
                            zo4Var.H.h();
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
                zo4 zo4Var = this.b;
                hmc hmcVar = zo4Var.I;
                if (hmcVar.j) {
                    hmcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    hmcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                zo4Var.b.u0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
