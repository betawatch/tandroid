// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j0a extends yz9 {
    public final TL_iv.pageBlockMath c0;
    public final Bitmap d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public int j0;
    public float k0;
    public int l0;
    public boolean m0;
    public int n0;
    public final Paint o0;
    public int p0;
    public int q0;
    public VelocityTracker r0;
    public OverScroller s0;
    public final zi7 t0;

    public j0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockMath pageblockmath) {
        super(d1aVar, rect, i);
        this.o0 = new Paint(3);
        this.t0 = new zi7(this, (byte) 19);
        this.c0 = pageblockmath;
        int i2 = this.c;
        this.g0 = i2;
        lb6 a = !TextUtils.isEmpty(pageblockmath.source) ? lb6.a(pageblockmath.source, cm.M(d1aVar.M + 4), false) : null;
        if (a != null) {
            this.d0 = a.a;
            this.e0 = a.b;
            this.f0 = a.c;
        }
        int M = this.e0 + (cm.M(0.0f) << 1);
        this.h0 = M;
        this.i0 = Math.max(0, M - i2);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.f0 + (cm.M(8.0f) << 1) + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        return L();
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.g0, this.h0) + rect.left + rect.right;
    }

    @Override // yz9
    public final boolean Q() {
        if (this.m0) {
            return true;
        }
        OverScroller overScroller = this.s0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        float f;
        Canvas canvas2;
        Bitmap bitmap = this.d0;
        if (bitmap == null) {
            return;
        }
        d1a d1aVar = this.a;
        boolean D = d1aVar.D();
        re3 re3Var = d1aVar.z;
        int u0 = j6c.u0(D ? j6c.Qc : j6c.Pc, d1aVar.D);
        Paint paint = this.o0;
        paint.setColor(u0);
        int M = this.f0 + (cm.M(8.0f) << 1);
        int i = this.i0;
        Rect rect = this.b;
        if (i > 0) {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(-d1aVar.S, 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, M, v18.d4, 31);
            canvas2.save();
            canvas2.translate(cm.M(0.0f) - this.j0, cm.M(8.0f));
        } else {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.save();
            canvas2.translate(((d1aVar.C / 2.0f) - rect.left) - (this.e0 / 2.0f), cm.M(8.0f));
        }
        float f2 = f;
        canvas2.drawBitmap(bitmap, f2, f2, paint);
        if (i > 0) {
            canvas2.restore();
            RectF rectF = cm.P;
            float f3 = M;
            rectF.set(-d1aVar.S, f2, cm.M(12.0f) + r3, f3);
            re3Var.n(canvas2, rectF, 0, 1.0f);
            rectF.set(r3 - cm.M(12.0f), f2, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, f3);
            re3Var.n(canvas2, rectF, 2, 1.0f);
        }
        canvas2.restore();
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int i = this.i0;
        if (i > 0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (this.n0 == 0 && (view = this.b0) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.n0 = viewConfiguration.getScaledTouchSlop();
                    this.p0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.q0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                OverScroller overScroller = this.s0;
                if (overScroller == null && this.b0 != null) {
                    overScroller = new OverScroller(this.b0.getContext());
                    this.s0 = overScroller;
                }
                if (overScroller != null && !overScroller.isFinished()) {
                    this.s0.forceFinished(true);
                }
                this.k0 = motionEvent.getX();
                this.l0 = this.j0;
                this.m0 = false;
                VelocityTracker velocityTracker2 = this.r0;
                if (velocityTracker2 == null) {
                    this.r0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.r0.addMovement(motionEvent);
                return true;
            }
            if (actionMasked == 2) {
                VelocityTracker velocityTracker3 = this.r0;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.k0;
                if (!this.m0 && Math.abs(x) > this.n0) {
                    this.m0 = true;
                    b0(true);
                }
                if (this.m0) {
                    int i2 = (int) (this.l0 - x);
                    int i3 = i2 >= 0 ? i2 : 0;
                    if (i3 <= i) {
                        i = i3;
                    }
                    if (i != this.j0) {
                        this.j0 = i;
                        View view2 = this.b0;
                        if (view2 != null) {
                            view2.invalidate();
                            return true;
                        }
                    }
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.m0;
                this.m0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.r0) != null && this.s0 != null && this.b0 != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.r0.computeCurrentVelocity(1000, this.q0);
                        float f = -this.r0.getXVelocity();
                        if (Math.abs(f) > this.p0) {
                            this.s0.fling(this.j0, 0, (int) f, 0, 0, this.i0, 0, 0);
                            this.b0.postOnAnimation(this.t0);
                        }
                    }
                }
                VelocityTracker velocityTracker4 = this.r0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.r0 = null;
                }
                if (z || actionMasked == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        TL_iv.pageBlockMath pageblockmath = this.c0;
        if (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) {
            return;
        }
        spannableStringBuilder.append((CharSequence) pageblockmath.source);
    }
}
