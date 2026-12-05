// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class a34 extends o1a {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final /* synthetic */ s44 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a34(s44 s44Var, Context context, hvb hvbVar) {
        super(hvbVar, context, s44Var.j2);
        this.E0 = s44Var;
        this.y0 = true;
        this.v0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // o1a, android.widget.HorizontalScrollView, android.view.ViewGroup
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
            s44 s44Var = this.E0;
            if (s44Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((skc) s44Var.P0).d();
                if (this.w0) {
                    s44Var.h.i();
                    this.w0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // o1a, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s44 s44Var = this.E0;
        hw3 hw3Var = s44Var.g2;
        h24 h24Var = s44Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            s44Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && s44Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                pl.r(hw3Var);
                s44Var.Y1 = true;
                s44Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((skc) s44Var.P0).d();
                if (this.w0) {
                    h24Var.i();
                    this.w0 = false;
                }
            }
        }
        if (s44Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            pl.f3(hw3Var, 1500L);
        }
        if (!this.B0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.w0 || this.x0 - motionEvent.getX() >= 0.0f) {
                    if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && h24Var.f0) {
                        h24Var.i();
                        this.w0 = false;
                    }
                } else if (!h24Var.N) {
                    h24Var.f0 = true;
                    h24Var.setScrollState(1);
                    h24Var.S = 0.0f;
                    h24Var.U = 0.0f;
                    VelocityTracker velocityTracker = h24Var.a0;
                    if (velocityTracker == null) {
                        h24Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    h24Var.a0.addMovement(obtain);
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
                    h24Var.i();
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
            z24 z24Var = s44Var.P0;
            if (action == 1) {
                skc skcVar = (skc) z24Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) skcVar.c;
                if (skcVar.a()) {
                    chatActivityEnterView.t4 = false;
                    if ((!skcVar.a || yVelocity < pl.M(200.0f)) && (skcVar.a || yVelocity > pl.M(-200.0f))) {
                        boolean z = skcVar.a;
                        float f2 = chatActivityEnterView.r4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.Z1(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.Z1(!skcVar.a, true, true, true);
                }
            } else {
                skc skcVar2 = (skc) z24Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) skcVar2.c;
                if (chatActivityEnterView2.m4) {
                    chatActivityEnterView2.t4 = false;
                    chatActivityEnterView2.Z1(skcVar2.a, true, false, true);
                }
            }
            this.y0 = true;
            this.C0 = false;
            this.B0 = false;
        } else {
            z24 z24Var2 = s44Var.P0;
            int round = Math.round(motionEvent.getRawY() - this.A0);
            skc skcVar3 = (skc) z24Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) skcVar3.c;
            if (skcVar3.a()) {
                Point point = pl.q;
                int max = Math.max(Math.min(round + skcVar3.b, 0), -(chatActivityEnterView3.s4 - (point.x > point.y ? chatActivityEnterView3.n3 : chatActivityEnterView3.m3)));
                if (chatActivityEnterView3.J7 == null) {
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
