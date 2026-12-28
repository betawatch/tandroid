// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class d44 extends b3a {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final /* synthetic */ t54 H0;
    public final int y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d44(t54 t54Var, Context context, wie wieVar) {
        super(wieVar, context, t54Var.l2);
        this.H0 = t54Var;
        this.B0 = true;
        this.y0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // b3a, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s != null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0) {
            t54 t54Var = this.H0;
            if (t54Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((q8f) t54Var.S0).d();
                if (this.z0) {
                    t54Var.h.i();
                    this.z0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // b3a, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t54 t54Var = this.H0;
        qu3 qu3Var = t54Var.i2;
        p34 p34Var = t54Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            t54Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && t54Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                nm.r(qu3Var);
                t54Var.b2 = true;
                t54Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((q8f) t54Var.S0).d();
                if (this.z0) {
                    p34Var.i();
                    this.z0 = false;
                }
            }
        }
        if (t54Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            nm.i3(qu3Var, 1500L);
        }
        if (!this.E0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.z0 || this.A0 - motionEvent.getX() >= 0.0f) {
                    if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && p34Var.i0) {
                        p34Var.i();
                        this.z0 = false;
                    }
                } else if (!p34Var.Q) {
                    p34Var.i0 = true;
                    p34Var.setScrollState(1);
                    p34Var.V = 0.0f;
                    p34Var.a0 = 0.0f;
                    VelocityTracker velocityTracker = p34Var.d0;
                    if (velocityTracker == null) {
                        p34Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    p34Var.d0.addMovement(obtain);
                    obtain.recycle();
                    this.z0 = true;
                    getTranslationX();
                }
            }
            if (this.z0) {
                motionEvent.getX();
            }
            this.A0 = motionEvent.getX();
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.B0 = true;
                this.F0 = false;
                this.E0 = false;
                if (this.z0) {
                    p34Var.i();
                    this.z0 = false;
                }
            }
            return this.z0 || super.onTouchEvent(motionEvent);
        }
        VelocityTracker velocityTracker2 = this.G0;
        if (velocityTracker2 == null) {
            velocityTracker2 = VelocityTracker.obtain();
            this.G0 = velocityTracker2;
        }
        velocityTracker2.addMovement(motionEvent);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.G0.computeCurrentVelocity(1000);
            float yVelocity = this.G0.getYVelocity();
            this.G0.recycle();
            this.G0 = null;
            int action = motionEvent.getAction();
            c44 c44Var = t54Var.S0;
            if (action == 1) {
                q8f q8fVar = (q8f) c44Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) q8fVar.c;
                if (q8fVar.a()) {
                    chatActivityEnterView.w4 = false;
                    if ((!q8fVar.a || yVelocity < nm.M(200.0f)) && (q8fVar.a || yVelocity > nm.M(-200.0f))) {
                        boolean z = q8fVar.a;
                        float f2 = chatActivityEnterView.u4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.g2(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.g2(!q8fVar.a, true, true, true);
                }
            } else {
                q8f q8fVar2 = (q8f) c44Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) q8fVar2.c;
                if (chatActivityEnterView2.p4) {
                    chatActivityEnterView2.w4 = false;
                    chatActivityEnterView2.g2(q8fVar2.a, true, false, true);
                }
            }
            this.B0 = true;
            this.F0 = false;
            this.E0 = false;
        } else {
            c44 c44Var2 = t54Var.S0;
            int round = Math.round(motionEvent.getRawY() - this.D0);
            q8f q8fVar3 = (q8f) c44Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) q8fVar3.c;
            if (q8fVar3.a()) {
                Point point = nm.q;
                int max = Math.max(Math.min(round + q8fVar3.b, 0), -(chatActivityEnterView3.v4 - (point.x > point.y ? chatActivityEnterView3.q3 : chatActivityEnterView3.p3)));
                if (chatActivityEnterView3.d9 == null) {
                    float f3 = max;
                    chatActivityEnterView3.Y0.setTranslationY(f3);
                    chatActivityEnterView3.setTranslationY(f3);
                }
                chatActivityEnterView3.u4 = max / (-(chatActivityEnterView3.v4 - r4));
                chatActivityEnterView3.e2.invalidate();
            }
        }
        cancelLongPress();
        return true;
    }
}
