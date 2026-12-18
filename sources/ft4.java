// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ft4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ft4(nt4 nt4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = nt4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                nt4 nt4Var = this.b;
                vfa vfaVar = nt4Var.K;
                if (vfaVar != null && vfaVar.a()) {
                    nt4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    nt4Var.K.draw(canvas);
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
                nt4 nt4Var = this.b;
                float[] fArr = nt4Var.T;
                dt4 dt4Var = nt4Var.U;
                boolean z2 = nt4Var.d;
                wt8 wt8Var = nt4Var.b;
                if (nt4Var.O || nt4Var.P || nt4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        nt4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        cm.g3(dt4Var, 500L);
                    } else {
                        nt4Var.S = false;
                        wt8Var.T();
                        cm.r(dt4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    nt4Var.S = false;
                    wt8Var.T();
                    cm.r(dt4Var);
                } else if (actionMasked == 2 && wt8Var.A()) {
                    wt8Var.W(motionEvent.getX());
                }
                if (nt4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-nt4Var.x.getX(), -nt4Var.x.getY());
                    boolean dispatchTouchEvent = nt4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        nt4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = nt4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !nt4Var.t.isInProgress() && nt4Var.u.u(motionEvent);
                if (!nt4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        nt4Var.v = false;
                        nt4Var.w = false;
                        if (z2) {
                            if (nt4Var.h() > nt4Var.B / 4.0f) {
                                nt4Var.o();
                            } else if (nt4Var.k.getAlpha() != 1.0f) {
                                nt4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        j7b j7bVar = nt4Var.H;
                        if (!j7bVar.f) {
                            j7bVar.b = nt4Var.F;
                            j7bVar.c = true;
                            j7bVar.m.i = nt4.p(r1, nt4Var.B);
                            nt4Var.H.h();
                        }
                        j7b j7bVar2 = nt4Var.I;
                        if (!j7bVar2.f) {
                            j7bVar2.b = nt4Var.G;
                            j7bVar2.c = true;
                            j7bVar2.m.i = nt4.e(r1, nt4Var.C);
                            nt4Var.I.h();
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
                nt4 nt4Var = this.b;
                iyc iycVar = nt4Var.J;
                if (iycVar.j) {
                    iycVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    iycVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                nt4Var.b.t0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
