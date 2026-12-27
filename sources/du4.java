// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class du4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du4(lu4 lu4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = lu4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                lu4 lu4Var = this.b;
                ega egaVar = lu4Var.K;
                if (egaVar != null && egaVar.a()) {
                    lu4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    lu4Var.K.draw(canvas);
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
                lu4 lu4Var = this.b;
                float[] fArr = lu4Var.T;
                bu4 bu4Var = lu4Var.U;
                boolean z2 = lu4Var.d;
                eu8 eu8Var = lu4Var.b;
                if (lu4Var.O || lu4Var.P || lu4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        lu4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        an.i3(bu4Var, 500L);
                    } else {
                        lu4Var.S = false;
                        eu8Var.P();
                        an.r(bu4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    lu4Var.S = false;
                    eu8Var.P();
                    an.r(bu4Var);
                } else if (actionMasked == 2 && eu8Var.A()) {
                    eu8Var.S(motionEvent.getX());
                }
                if (lu4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-lu4Var.x.getX(), -lu4Var.x.getY());
                    boolean dispatchTouchEvent = lu4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        lu4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = lu4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !lu4Var.t.isInProgress() && lu4Var.u.P(motionEvent);
                if (!lu4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        lu4Var.v = false;
                        lu4Var.w = false;
                        if (z2) {
                            if (lu4Var.h() > lu4Var.B / 4.0f) {
                                lu4Var.o();
                            } else if (lu4Var.k.getAlpha() != 1.0f) {
                                lu4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        a8b a8bVar = lu4Var.H;
                        if (!a8bVar.f) {
                            a8bVar.b = lu4Var.F;
                            a8bVar.c = true;
                            a8bVar.m.i = lu4.p(r1, lu4Var.B);
                            lu4Var.H.h();
                        }
                        a8b a8bVar2 = lu4Var.I;
                        if (!a8bVar2.f) {
                            a8bVar2.b = lu4Var.G;
                            a8bVar2.c = true;
                            a8bVar2.m.i = lu4.e(r1, lu4Var.C);
                            lu4Var.I.h();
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
                lu4 lu4Var = this.b;
                jie jieVar = lu4Var.J;
                if (jieVar.j) {
                    jieVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    jieVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                lu4Var.b.x0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
