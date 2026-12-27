// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class r74 extends uba {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final /* synthetic */ i94 H0;
    public final int y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r74(i94 i94Var, Context context, bqd bqdVar) {
        super(bqdVar, context, i94Var.l2);
        this.H0 = i94Var;
        this.B0 = true;
        this.y0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // uba, android.widget.HorizontalScrollView, android.view.ViewGroup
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
            i94 i94Var = this.H0;
            if (i94Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((rge) i94Var.S0).d();
                if (this.z0) {
                    i94Var.h.i();
                    this.z0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // uba, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i94 i94Var = this.H0;
        t04 t04Var = i94Var.i2;
        y64 y64Var = i94Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            i94Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && i94Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                an.r(t04Var);
                i94Var.b2 = true;
                i94Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((rge) i94Var.S0).d();
                if (this.z0) {
                    y64Var.i();
                    this.z0 = false;
                }
            }
        }
        if (i94Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            an.i3(t04Var, 1500L);
        }
        if (!this.E0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.z0 || this.A0 - motionEvent.getX() >= 0.0f) {
                    if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && y64Var.i0) {
                        y64Var.i();
                        this.z0 = false;
                    }
                } else if (!y64Var.Q) {
                    y64Var.i0 = true;
                    y64Var.setScrollState(1);
                    y64Var.V = 0.0f;
                    y64Var.a0 = 0.0f;
                    VelocityTracker velocityTracker = y64Var.d0;
                    if (velocityTracker == null) {
                        y64Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    y64Var.d0.addMovement(obtain);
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
                    y64Var.i();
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
            q74 q74Var = i94Var.S0;
            if (action == 1) {
                rge rgeVar = (rge) q74Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) rgeVar.c;
                if (rgeVar.a()) {
                    chatActivityEnterView.w4 = false;
                    if ((!rgeVar.a || yVelocity < an.M(200.0f)) && (rgeVar.a || yVelocity > an.M(-200.0f))) {
                        boolean z = rgeVar.a;
                        float f2 = chatActivityEnterView.u4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.g2(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.g2(!rgeVar.a, true, true, true);
                }
            } else {
                rge rgeVar2 = (rge) q74Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) rgeVar2.c;
                if (chatActivityEnterView2.p4) {
                    chatActivityEnterView2.w4 = false;
                    chatActivityEnterView2.g2(rgeVar2.a, true, false, true);
                }
            }
            this.B0 = true;
            this.F0 = false;
            this.E0 = false;
        } else {
            q74 q74Var2 = i94Var.S0;
            int round = Math.round(motionEvent.getRawY() - this.D0);
            rge rgeVar3 = (rge) q74Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) rgeVar3.c;
            if (rgeVar3.a()) {
                Point point = an.q;
                int max = Math.max(Math.min(round + rgeVar3.b, 0), -(chatActivityEnterView3.v4 - (point.x > point.y ? chatActivityEnterView3.q3 : chatActivityEnterView3.p3)));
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
