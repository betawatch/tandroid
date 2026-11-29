// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class no7 extends scc implements wa4 {
    public final int n3;
    public final int o3;
    public ya4 p3;
    public float q3;
    public float r3;
    public float s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public ValueAnimator x3;
    public boolean y3;
    public final /* synthetic */ qo7 z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public no7(qo7 qo7Var, Context context, int i, f fVar, cg cgVar, wh whVar) {
        super(context, r2, r3, false, fVar, cgVar, whVar, r8);
        int i2;
        int i3;
        wqb wqbVar;
        this.z3 = qo7Var;
        i2 = ((e) qo7Var).currentAccount;
        i3 = ((e) qo7Var).classGuid;
        wqbVar = ((e) qo7Var).resourceProvider;
        this.n3 = i;
        this.o3 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // u99
    public final boolean J0(View view, float f, float f2) {
        if (!(view instanceof ya4)) {
            return true;
        }
        ya4 ya4Var = (ya4) view;
        HorizontalScrollView horizontalScrollView = ya4Var.y;
        return ya4Var.R <= 0.0f || horizontalScrollView.getVisibility() != 0 || f2 < ((float) horizontalScrollView.getTop()) || f2 > ((float) horizontalScrollView.getBottom());
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d9  */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N1(MotionEvent motionEvent) {
        boolean z;
        char c;
        float f;
        ?? r16;
        ValueAnimator valueAnimator;
        po7 po7Var;
        ValueAnimator valueAnimator2;
        qo7 qo7Var = this.z3;
        po7 po7Var2 = qo7Var.U;
        HashMap hashMap = qo7Var.V;
        int actionMasked = motionEvent.getActionMasked();
        float f2 = nd6.a0 ? -1.0f : 1.0f;
        int i = this.n3;
        if (actionMasked == 0) {
            this.u3 = false;
            this.t3 = false;
            float width = getWidth() * 0.35f;
            boolean z2 = !nd6.a0 ? motionEvent.getX() >= width : motionEvent.getX() <= ((float) getWidth()) - width;
            View F = F(motionEvent.getX(), motionEvent.getY());
            if (z2 && (F instanceof ya4) && getScrollState() == 0 && ((valueAnimator2 = this.x3) == null || !valueAnimator2.isRunning())) {
                ya4 ya4Var = (ya4) F;
                if (ya4Var.getMessage() != null) {
                    po7 po7Var3 = (po7) hashMap.get(qo7.z0(i, ya4Var.getMessage()));
                    if (!(po7Var3 != null ? po7Var3.b() : po7Var2.b())) {
                        this.p3 = ya4Var;
                        this.t3 = true;
                        this.q3 = motionEvent.getX();
                        this.r3 = motionEvent.getY();
                        return false;
                    }
                }
            }
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - this.q3) * f2;
            float y = motionEvent.getY() - this.r3;
            if (this.u3) {
                O1(x);
                return true;
            }
            if (this.t3) {
                int i2 = this.o3;
                if (x >= (-i2)) {
                    float f3 = i2;
                    if (Math.abs(y) <= f3 || Math.abs(y) < Math.abs(x)) {
                        if (x > f3 && x > Math.abs(y) * 1.5f) {
                            this.t3 = false;
                            this.u3 = true;
                            this.v3 = false;
                            this.w3 = !qo7Var.t0(i, this.p3.getMessage());
                            this.q3 = motionEvent.getX() - (f2 * f3);
                            getParent().requestDisallowInterceptTouchEvent(true);
                            K0(true);
                            O1(f3);
                            return true;
                        }
                    }
                }
                this.t3 = false;
                return false;
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.t3 = false;
            if (this.u3) {
                this.u3 = false;
                boolean z3 = actionMasked == 1 && this.v3;
                ya4 ya4Var2 = this.p3;
                s67 message = ya4Var2.getMessage();
                boolean z4 = this.w3;
                if (z3) {
                    s67 message2 = ya4Var2.getMessage();
                    oo7 oo7Var = qo7Var.b[i];
                    if (message2 != null) {
                        boolean z5 = true;
                        z = z5;
                        if (oo7Var.f != null) {
                            String z0 = qo7.z0(i, message2);
                            po7 po7Var4 = (po7) hashMap.get(z0);
                            c = 0;
                            if (po7Var4 == null) {
                                f = 0.0f;
                                po7Var = new po7(qo7Var, po7Var2.a, po7Var2.b);
                                hashMap.put(z0, po7Var);
                            } else {
                                f = 0.0f;
                                po7Var = po7Var4;
                            }
                            oo7Var.f.getClass();
                            int S = RecyclerView.S(ya4Var2);
                            if (S != -1) {
                                ko7 ko7Var = new ko7();
                                ko7Var.a = S;
                                ko7Var.e = ya4Var2.getTop();
                                ko7Var.d = po7Var;
                                ko7Var.f = po7Var.a;
                                qo7Var.X[i] = ko7Var;
                            }
                            try {
                                View view = qo7Var.fragmentView;
                                if (view != null) {
                                    view.performHapticFeedback(3, 2);
                                }
                            } catch (Exception unused) {
                            }
                            if (po7Var.b <= 0.5f) {
                                qo7Var.D0(qo7Var.n0(i, message2, "expand", null));
                            }
                            po7Var.a(po7Var.b > 0.5f ? f : 1.0f);
                            r16 = z5;
                            valueAnimator = this.x3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float[] fArr = new float[2];
                            fArr[c] = this.s3;
                            fArr[r16] = f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            this.x3 = ofFloat;
                            ofFloat.addUpdateListener(new mo7(ya4Var2, message, z4));
                            this.x3.setDuration(z3 ? 315L : 300L);
                            this.x3.setInterpolator(r53.h);
                            this.x3.start();
                            return r16;
                        }
                        c = 0;
                        f = 0.0f;
                        r16 = z;
                        valueAnimator = this.x3;
                        if (valueAnimator != null) {
                        }
                        float[] fArr2 = new float[2];
                        fArr2[c] = this.s3;
                        fArr2[r16] = f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr2);
                        this.x3 = ofFloat2;
                        ofFloat2.addUpdateListener(new mo7(ya4Var2, message, z4));
                        this.x3.setDuration(z3 ? 315L : 300L);
                        this.x3.setInterpolator(r53.h);
                        this.x3.start();
                        return r16;
                    }
                }
                z = true;
                c = 0;
                f = 0.0f;
                r16 = z;
                valueAnimator = this.x3;
                if (valueAnimator != null) {
                }
                float[] fArr22 = new float[2];
                fArr22[c] = this.s3;
                fArr22[r16] = f;
                ValueAnimator ofFloat22 = ValueAnimator.ofFloat(fArr22);
                this.x3 = ofFloat22;
                ofFloat22.addUpdateListener(new mo7(ya4Var2, message, z4));
                this.x3.setDuration(z3 ? 315L : 300L);
                this.x3.setInterpolator(r53.h);
                this.x3.start();
                return r16;
            }
        }
        return false;
    }

    public final void O1(float f) {
        float L = hm.L(88.0f);
        float max = Math.max(0.0f, f);
        if (max > L) {
            max = te4.A(max, L, 0.3f, L);
        }
        this.s3 = max;
        boolean z = max >= L;
        if (z != this.v3) {
            this.v3 = z;
            if (z) {
                try {
                    View view = this.z3.fragmentView;
                    if (view != null) {
                        view.performHapticFeedback(3, 2);
                    }
                } catch (Exception unused) {
                }
            }
        }
        this.p3.o(this.w3, max);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.y3 && (view instanceof ya4) && ((ya4) view).n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof ya4) {
            ((ya4) view).p();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m(Canvas canvas, View view, long j) {
        this.y3 = true;
        drawChild(canvas, view, j);
        this.y3 = false;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (N1(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.u3) {
            N1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() == 0 || !N1(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
        return true;
    }
}
