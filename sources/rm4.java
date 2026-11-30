// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class rm4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rm4(zm4 zm4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = zm4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                zm4 zm4Var = this.b;
                u2a u2aVar = zm4Var.J;
                if (u2aVar != null && u2aVar.a()) {
                    zm4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    zm4Var.J.draw(canvas);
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
                zm4 zm4Var = this.b;
                float[] fArr = zm4Var.S;
                om4 om4Var = zm4Var.T;
                boolean z2 = zm4Var.d;
                th8 th8Var = zm4Var.b;
                if (zm4Var.N || zm4Var.O || zm4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        zm4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        hl.e3(om4Var, 500L);
                    } else {
                        zm4Var.R = false;
                        th8Var.S();
                        hl.r(om4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    zm4Var.R = false;
                    th8Var.S();
                    hl.r(om4Var);
                } else if (actionMasked == 2 && th8Var.G()) {
                    th8Var.U(motionEvent.getX());
                }
                if (zm4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-zm4Var.w.getX(), -zm4Var.w.getY());
                    boolean dispatchTouchEvent = zm4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        zm4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = zm4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !zm4Var.s.isInProgress() && zm4Var.t.F(motionEvent);
                if (!zm4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        zm4Var.u = false;
                        zm4Var.v = false;
                        if (z2) {
                            if (zm4Var.h() > zm4Var.A / 4.0f) {
                                zm4Var.o();
                            } else if (zm4Var.j.getAlpha() != 1.0f) {
                                zm4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        pta ptaVar = zm4Var.G;
                        if (!ptaVar.f) {
                            ptaVar.b = zm4Var.E;
                            ptaVar.c = true;
                            ptaVar.m.i = zm4.p(r1, zm4Var.A);
                            zm4Var.G.h();
                        }
                        pta ptaVar2 = zm4Var.H;
                        if (!ptaVar2.f) {
                            ptaVar2.b = zm4Var.F;
                            ptaVar2.c = true;
                            ptaVar2.m.i = zm4.e(r1, zm4Var.B);
                            zm4Var.H.h();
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
                zm4 zm4Var = this.b;
                qic qicVar = zm4Var.I;
                if (qicVar.j) {
                    qicVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    qicVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                zm4Var.b.v0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
