// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class eu4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu4(mu4 mu4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = mu4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                mu4 mu4Var = this.b;
                dha dhaVar = mu4Var.K;
                if (dhaVar != null && dhaVar.a()) {
                    mu4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    mu4Var.K.draw(canvas);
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
                mu4 mu4Var = this.b;
                float[] fArr = mu4Var.T;
                cu4 cu4Var = mu4Var.U;
                boolean z2 = mu4Var.d;
                ev8 ev8Var = mu4Var.b;
                if (mu4Var.O || mu4Var.P || mu4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        mu4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        an.i3(cu4Var, 500L);
                    } else {
                        mu4Var.S = false;
                        ev8Var.P();
                        an.r(cu4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    mu4Var.S = false;
                    ev8Var.P();
                    an.r(cu4Var);
                } else if (actionMasked == 2 && ev8Var.A()) {
                    ev8Var.S(motionEvent.getX());
                }
                if (mu4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-mu4Var.x.getX(), -mu4Var.x.getY());
                    boolean dispatchTouchEvent = mu4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        mu4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = mu4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !mu4Var.t.isInProgress() && mu4Var.u.P(motionEvent);
                if (!mu4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        mu4Var.v = false;
                        mu4Var.w = false;
                        if (z2) {
                            if (mu4Var.h() > mu4Var.B / 4.0f) {
                                mu4Var.o();
                            } else if (mu4Var.k.getAlpha() != 1.0f) {
                                mu4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        z8b z8bVar = mu4Var.H;
                        if (!z8bVar.f) {
                            z8bVar.b = mu4Var.F;
                            z8bVar.c = true;
                            z8bVar.m.i = mu4.p(r1, mu4Var.B);
                            mu4Var.H.h();
                        }
                        z8b z8bVar2 = mu4Var.I;
                        if (!z8bVar2.f) {
                            z8bVar2.b = mu4Var.G;
                            z8bVar2.c = true;
                            z8bVar2.m.i = mu4.e(r1, mu4Var.C);
                            mu4Var.I.h();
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
                mu4 mu4Var = this.b;
                yje yjeVar = mu4Var.J;
                if (yjeVar.j) {
                    yjeVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    yjeVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                mu4Var.b.x0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
