// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class e24 extends rz9 {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final /* synthetic */ w34 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(w34 w34Var, Context context, atb atbVar) {
        super(atbVar, context, w34Var.j2);
        this.E0 = w34Var;
        this.y0 = true;
        this.v0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // rz9, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s != null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0) {
            w34 w34Var = this.E0;
            if (w34Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((iic) w34Var.P0).c();
                if (this.w0) {
                    w34Var.h.i();
                    this.w0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // rz9, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w34 w34Var = this.E0;
        lv3 lv3Var = w34Var.g2;
        l14 l14Var = w34Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            w34Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && w34Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                gl.r(lv3Var);
                w34Var.Y1 = true;
                w34Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((iic) w34Var.P0).c();
                if (this.w0) {
                    l14Var.i();
                    this.w0 = false;
                }
            }
        }
        if (w34Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            gl.e3(lv3Var, 1500L);
        }
        if (!this.B0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.w0 || this.x0 - motionEvent.getX() >= 0.0f) {
                    if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && l14Var.f0) {
                        l14Var.i();
                        this.w0 = false;
                    }
                } else if (!l14Var.N) {
                    l14Var.f0 = true;
                    l14Var.setScrollState(1);
                    l14Var.S = 0.0f;
                    l14Var.U = 0.0f;
                    VelocityTracker velocityTracker = l14Var.a0;
                    if (velocityTracker == null) {
                        l14Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    l14Var.a0.addMovement(obtain);
                    obtain.recycle();
                    this.w0 = true;
                    getTranslationX();
                }
            }
            if (this.w0) {
                motionEvent.getX();
            }
            this.x0 = motionEvent.getX();
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.y0 = true;
                this.C0 = false;
                this.B0 = false;
                if (this.w0) {
                    l14Var.i();
                    this.w0 = false;
                }
            }
            return this.w0 || super.onTouchEvent(motionEvent);
        }
        VelocityTracker velocityTracker2 = this.D0;
        if (velocityTracker2 == null) {
            velocityTracker2 = VelocityTracker.obtain();
            this.D0 = velocityTracker2;
        }
        velocityTracker2.addMovement(motionEvent);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.D0.computeCurrentVelocity(1000);
            float yVelocity = this.D0.getYVelocity();
            this.D0.recycle();
            this.D0 = null;
            int action = motionEvent.getAction();
            d24 d24Var = w34Var.P0;
            if (action == 1) {
                iic iicVar = (iic) d24Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) iicVar.c;
                if (iicVar.a()) {
                    chatActivityEnterView.t4 = false;
                    if ((!iicVar.a || yVelocity < gl.M(200.0f)) && (iicVar.a || yVelocity > gl.M(-200.0f))) {
                        boolean z = iicVar.a;
                        float f2 = chatActivityEnterView.r4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.b2(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.b2(!iicVar.a, true, true, true);
                }
            } else {
                iic iicVar2 = (iic) d24Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) iicVar2.c;
                if (chatActivityEnterView2.m4) {
                    chatActivityEnterView2.t4 = false;
                    chatActivityEnterView2.b2(iicVar2.a, true, false, true);
                }
            }
            this.y0 = true;
            this.C0 = false;
            this.B0 = false;
        } else {
            d24 d24Var2 = w34Var.P0;
            int round = Math.round(motionEvent.getRawY() - this.A0);
            iic iicVar3 = (iic) d24Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) iicVar3.c;
            if (iicVar3.a()) {
                Point point = gl.q;
                int max = Math.max(Math.min(round + iicVar3.b, 0), -(chatActivityEnterView3.s4 - (point.x > point.y ? chatActivityEnterView3.n3 : chatActivityEnterView3.m3)));
                if (chatActivityEnterView3.I7 == null) {
                    float f3 = max;
                    chatActivityEnterView3.V0.setTranslationY(f3);
                    chatActivityEnterView3.setTranslationY(f3);
                }
                chatActivityEnterView3.r4 = max / (-(chatActivityEnterView3.s4 - r4));
                chatActivityEnterView3.b2.invalidate();
            }
        }
        cancelLongPress();
        return true;
    }
}
