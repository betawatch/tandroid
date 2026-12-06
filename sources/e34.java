// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class e34 extends z1a {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final /* synthetic */ w44 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e34(w44 w44Var, Context context, nvb nvbVar) {
        super(nvbVar, context, w44Var.j2);
        this.E0 = w44Var;
        this.y0 = true;
        this.v0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // z1a, android.widget.HorizontalScrollView, android.view.ViewGroup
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
            w44 w44Var = this.E0;
            if (w44Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((zkc) w44Var.P0).d();
                if (this.w0) {
                    w44Var.h.i();
                    this.w0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // z1a, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w44 w44Var = this.E0;
        lw3 lw3Var = w44Var.g2;
        l24 l24Var = w44Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            w44Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && w44Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                ul.r(lw3Var);
                w44Var.Y1 = true;
                w44Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((zkc) w44Var.P0).d();
                if (this.w0) {
                    l24Var.i();
                    this.w0 = false;
                }
            }
        }
        if (w44Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            ul.f3(lw3Var, 1500L);
        }
        if (!this.B0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.w0 || this.x0 - motionEvent.getX() >= 0.0f) {
                    if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && l24Var.f0) {
                        l24Var.i();
                        this.w0 = false;
                    }
                } else if (!l24Var.N) {
                    l24Var.f0 = true;
                    l24Var.setScrollState(1);
                    l24Var.S = 0.0f;
                    l24Var.U = 0.0f;
                    VelocityTracker velocityTracker = l24Var.a0;
                    if (velocityTracker == null) {
                        l24Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    l24Var.a0.addMovement(obtain);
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
                    l24Var.i();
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
            d34 d34Var = w44Var.P0;
            if (action == 1) {
                zkc zkcVar = (zkc) d34Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zkcVar.c;
                if (zkcVar.a()) {
                    chatActivityEnterView.t4 = false;
                    if ((!zkcVar.a || yVelocity < ul.M(200.0f)) && (zkcVar.a || yVelocity > ul.M(-200.0f))) {
                        boolean z = zkcVar.a;
                        float f2 = chatActivityEnterView.r4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.Z1(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.Z1(!zkcVar.a, true, true, true);
                }
            } else {
                zkc zkcVar2 = (zkc) d34Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) zkcVar2.c;
                if (chatActivityEnterView2.m4) {
                    chatActivityEnterView2.t4 = false;
                    chatActivityEnterView2.Z1(zkcVar2.a, true, false, true);
                }
            }
            this.y0 = true;
            this.C0 = false;
            this.B0 = false;
        } else {
            d34 d34Var2 = w44Var.P0;
            int round = Math.round(motionEvent.getRawY() - this.A0);
            zkc zkcVar3 = (zkc) d34Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) zkcVar3.c;
            if (zkcVar3.a()) {
                Point point = ul.q;
                int max = Math.max(Math.min(round + zkcVar3.b, 0), -(chatActivityEnterView3.s4 - (point.x > point.y ? chatActivityEnterView3.n3 : chatActivityEnterView3.m3)));
                if (chatActivityEnterView3.H7 == null) {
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
