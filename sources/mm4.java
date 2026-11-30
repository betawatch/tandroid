// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class mm4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mm4(um4 um4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = um4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                um4 um4Var = this.b;
                n1a n1aVar = um4Var.J;
                if (n1aVar != null && n1aVar.a()) {
                    um4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    um4Var.J.draw(canvas);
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
                um4 um4Var = this.b;
                float[] fArr = um4Var.S;
                jm4 jm4Var = um4Var.T;
                boolean z2 = um4Var.d;
                lg8 lg8Var = um4Var.b;
                if (um4Var.N || um4Var.O || um4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        um4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        gl.e3(jm4Var, 500L);
                    } else {
                        um4Var.R = false;
                        lg8Var.T();
                        gl.r(jm4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    um4Var.R = false;
                    lg8Var.T();
                    gl.r(jm4Var);
                } else if (actionMasked == 2 && lg8Var.H()) {
                    lg8Var.V(motionEvent.getX());
                }
                if (um4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-um4Var.w.getX(), -um4Var.w.getY());
                    boolean dispatchTouchEvent = um4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        um4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = um4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !um4Var.s.isInProgress() && um4Var.t.E(motionEvent);
                if (!um4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        um4Var.u = false;
                        um4Var.v = false;
                        if (z2) {
                            if (um4Var.h() > um4Var.A / 4.0f) {
                                um4Var.o();
                            } else if (um4Var.j.getAlpha() != 1.0f) {
                                um4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        hsa hsaVar = um4Var.G;
                        if (!hsaVar.f) {
                            hsaVar.b = um4Var.E;
                            hsaVar.c = true;
                            hsaVar.m.i = um4.p(r1, um4Var.A);
                            um4Var.G.h();
                        }
                        hsa hsaVar2 = um4Var.H;
                        if (!hsaVar2.f) {
                            hsaVar2.b = um4Var.F;
                            hsaVar2.c = true;
                            hsaVar2.m.i = um4.e(r1, um4Var.B);
                            um4Var.H.h();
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
                um4 um4Var = this.b;
                ihc ihcVar = um4Var.I;
                if (ihcVar.j) {
                    ihcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ihcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                um4Var.b.v0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
