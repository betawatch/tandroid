// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class s04 extends qu9 {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final /* synthetic */ d24 H0;
    public final int y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s04(d24 d24Var, Context context, ave aveVar) {
        super(aveVar, context, d24Var.l2);
        this.H0 = d24Var;
        this.B0 = true;
        this.y0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // qu9, android.widget.HorizontalScrollView, android.view.ViewGroup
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
            d24 d24Var = this.H0;
            if (d24Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((kkf) d24Var.S0).d();
                if (this.z0) {
                    d24Var.h.i();
                    this.z0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // qu9, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d24 d24Var = this.H0;
        zq3 zq3Var = d24Var.i2;
        g04 g04Var = d24Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            d24Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && d24Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                pm.r(zq3Var);
                d24Var.b2 = true;
                d24Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((kkf) d24Var.S0).d();
                if (this.z0) {
                    g04Var.i();
                    this.z0 = false;
                }
            }
        }
        if (d24Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            pm.i3(zq3Var, 1500L);
        }
        if (!this.E0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.z0 || this.A0 - motionEvent.getX() >= 0.0f) {
                    if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && g04Var.i0) {
                        g04Var.i();
                        this.z0 = false;
                    }
                } else if (!g04Var.Q) {
                    g04Var.i0 = true;
                    g04Var.setScrollState(1);
                    g04Var.V = 0.0f;
                    g04Var.a0 = 0.0f;
                    VelocityTracker velocityTracker = g04Var.d0;
                    if (velocityTracker == null) {
                        g04Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    g04Var.d0.addMovement(obtain);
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
                    g04Var.i();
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
            r04 r04Var = d24Var.S0;
            if (action == 1) {
                kkf kkfVar = (kkf) r04Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kkfVar.c;
                if (kkfVar.a()) {
                    chatActivityEnterView.w4 = false;
                    if ((!kkfVar.a || yVelocity < pm.M(200.0f)) && (kkfVar.a || yVelocity > pm.M(-200.0f))) {
                        boolean z = kkfVar.a;
                        float f2 = chatActivityEnterView.u4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.h2(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.h2(!kkfVar.a, true, true, true);
                }
            } else {
                kkf kkfVar2 = (kkf) r04Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) kkfVar2.c;
                if (chatActivityEnterView2.p4) {
                    chatActivityEnterView2.w4 = false;
                    chatActivityEnterView2.h2(kkfVar2.a, true, false, true);
                }
            }
            this.B0 = true;
            this.F0 = false;
            this.E0 = false;
        } else {
            r04 r04Var2 = d24Var.S0;
            int round = Math.round(motionEvent.getRawY() - this.D0);
            kkf kkfVar3 = (kkf) r04Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) kkfVar3.c;
            if (kkfVar3.a()) {
                Point point = pm.q;
                int max = Math.max(Math.min(round + kkfVar3.b, 0), -(chatActivityEnterView3.v4 - (point.x > point.y ? chatActivityEnterView3.q3 : chatActivityEnterView3.p3)));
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
