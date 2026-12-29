// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hq4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hq4(pq4 pq4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = pq4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                pq4 pq4Var = this.b;
                e9a e9aVar = pq4Var.K;
                if (e9aVar != null && e9aVar.a()) {
                    pq4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    pq4Var.K.draw(canvas);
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
                pq4 pq4Var = this.b;
                float[] fArr = pq4Var.T;
                fq4 fq4Var = pq4Var.U;
                boolean z2 = pq4Var.d;
                mo8 mo8Var = pq4Var.b;
                if (pq4Var.O || pq4Var.P || pq4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        pq4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        nm.i3(fq4Var, 500L);
                    } else {
                        pq4Var.S = false;
                        mo8Var.K();
                        nm.r(fq4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    pq4Var.S = false;
                    mo8Var.K();
                    nm.r(fq4Var);
                } else if (actionMasked == 2 && mo8Var.z()) {
                    mo8Var.N(motionEvent.getX());
                }
                if (pq4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-pq4Var.x.getX(), -pq4Var.x.getY());
                    boolean dispatchTouchEvent = pq4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        pq4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = pq4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !pq4Var.t.isInProgress() && pq4Var.u.w0(motionEvent);
                if (!pq4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        pq4Var.v = false;
                        pq4Var.w = false;
                        if (z2) {
                            if (pq4Var.h() > pq4Var.B / 4.0f) {
                                pq4Var.o();
                            } else if (pq4Var.k.getAlpha() != 1.0f) {
                                pq4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        sza szaVar = pq4Var.H;
                        if (!szaVar.f) {
                            szaVar.b = pq4Var.F;
                            szaVar.c = true;
                            szaVar.m.i = pq4.p(r1, pq4Var.B);
                            pq4Var.H.h();
                        }
                        sza szaVar2 = pq4Var.I;
                        if (!szaVar2.f) {
                            szaVar2.b = pq4Var.G;
                            szaVar2.c = true;
                            szaVar2.m.i = pq4.e(r1, pq4Var.C);
                            pq4Var.I.h();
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
                pq4 pq4Var = this.b;
                fef fefVar = pq4Var.J;
                if (fefVar.j) {
                    fefVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    fefVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                pq4Var.b.i0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
