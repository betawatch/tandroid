// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ju4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ju4(qu4 qu4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = qu4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                qu4 qu4Var = this.b;
                lga lgaVar = qu4Var.K;
                if (lgaVar != null && lgaVar.a()) {
                    qu4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    qu4Var.K.draw(canvas);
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
                qu4 qu4Var = this.b;
                float[] fArr = qu4Var.T;
                hu4 hu4Var = qu4Var.U;
                boolean z2 = qu4Var.d;
                iu8 iu8Var = qu4Var.b;
                if (qu4Var.O || qu4Var.P || qu4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        qu4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        cn.h3(hu4Var, 500L);
                    } else {
                        qu4Var.S = false;
                        iu8Var.W();
                        cn.r(hu4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    qu4Var.S = false;
                    iu8Var.W();
                    cn.r(hu4Var);
                } else if (actionMasked == 2 && iu8Var.B()) {
                    iu8Var.Z(motionEvent.getX());
                }
                if (qu4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-qu4Var.x.getX(), -qu4Var.x.getY());
                    boolean dispatchTouchEvent = qu4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        qu4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = qu4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !qu4Var.t.isInProgress() && qu4Var.u.u(motionEvent);
                if (!qu4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        qu4Var.v = false;
                        qu4Var.w = false;
                        if (z2) {
                            if (qu4Var.h() > qu4Var.B / 4.0f) {
                                qu4Var.o();
                            } else if (qu4Var.k.getAlpha() != 1.0f) {
                                qu4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        h8b h8bVar = qu4Var.H;
                        if (!h8bVar.f) {
                            h8bVar.b = qu4Var.F;
                            h8bVar.c = true;
                            h8bVar.m.i = qu4.p(r1, qu4Var.B);
                            qu4Var.H.h();
                        }
                        h8b h8bVar2 = qu4Var.I;
                        if (!h8bVar2.f) {
                            h8bVar2.b = qu4Var.G;
                            h8bVar2.c = true;
                            h8bVar2.m.i = qu4.e(r1, qu4Var.C);
                            qu4Var.I.h();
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
                qu4 qu4Var = this.b;
                hzc hzcVar = qu4Var.J;
                if (hzcVar.j) {
                    hzcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    hzcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                qu4Var.b.z0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
