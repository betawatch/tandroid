// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class urb extends View {
    public int E;
    public boolean F;
    public float G;
    public Animator H;
    public final pbb I;
    public boolean J;
    Path K;
    public StaticLayout a;
    public final TextPaint b;
    public final Paint c;
    public final int d;
    public final OvershootInterpolator e;
    public float f;
    public int h;
    public int n;
    public int r;
    public float s;
    public float w;
    public int x;
    public int y;

    public urb(Activity activity, atb atbVar) {
        super(activity);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = gl.M(24.0f);
        this.e = new OvershootInterpolator();
        this.I = new pbb(this, (byte) 24);
        this.K = new Path();
        int v0 = etb.v0(etb.yj, atbVar);
        int alpha = Color.alpha(v0);
        textPaint.setTextSize(gl.M(15.0f));
        textPaint.setColor(v0);
        paint.setColor(v0);
        paint.setAlpha((int) (alpha * 0.14d));
        int M = gl.M(6.0f);
        int i = etb.wj;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        setBackground(b0);
        cub.j(this, b0, M2, null, atbVar);
    }

    public static void b(Path path, float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2) {
        path.reset();
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        float f7 = f3 - f;
        float f8 = f4 - f2;
        float f9 = f7 / 2.0f;
        if (f5 > f9) {
            f5 = f9;
        }
        float f10 = f8 / 2.0f;
        if (f6 > f10) {
            f6 = f10;
        }
        float f11 = f7 - (f5 * 2.0f);
        float f12 = f8 - (2.0f * f6);
        path.moveTo(f3, f2 + f6);
        float f13 = -f6;
        if (z2) {
            path.rQuadTo(0.0f, f13, -f5, f13);
        } else {
            path.rLineTo(0.0f, f13);
            path.rLineTo(-f5, 0.0f);
        }
        path.rLineTo(-f11, 0.0f);
        float f14 = -f5;
        if (z) {
            path.rQuadTo(f14, 0.0f, f14, f6);
        } else {
            path.rLineTo(f14, 0.0f);
            path.rLineTo(0.0f, f6);
        }
        path.rLineTo(0.0f, f12);
        path.rLineTo(0.0f, f6);
        path.rLineTo(f5, 0.0f);
        path.rLineTo(f11, 0.0f);
        path.rLineTo(f5, 0.0f);
        path.rLineTo(0.0f, -f6);
        path.rLineTo(0.0f, -f12);
        path.close();
    }

    public final void a() {
        Animator animator = this.H;
        if (animator != null) {
            animator.removeAllListeners();
            this.H.cancel();
        }
        this.F = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, 0.0f);
        ofFloat.addUpdateListener(new trb(this, (byte) 0));
        ofFloat.addListener(new reb(this, (byte) 2));
        this.H = ofFloat;
        ofFloat.start();
    }

    public final void c() {
        pbb pbbVar = this.I;
        gl.r(pbbVar);
        Animator animator = this.H;
        if (animator != null) {
            animator.removeAllListeners();
            this.H.cancel();
        }
        if (getMeasuredHeight() == 0 || getMeasuredWidth() == 0) {
            this.J = true;
            return;
        }
        this.F = true;
        setVisibility(0);
        this.G = 0.0f;
        this.f = 0.0f;
        this.x = this.h;
        this.y = this.n;
        this.s = 1.0f;
        this.w = 1.0f;
        invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new trb(this, (byte) 1));
        ofFloat.setDuration(210L);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new trb(this, (byte) 2));
        ofFloat2.setStartDelay(600L);
        ofFloat2.setDuration(250L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setStartDelay(500L);
        ofFloat3.addUpdateListener(new trb(this, (byte) 3));
        q53 q53Var = q53.g;
        ofFloat3.setInterpolator(q53Var);
        ofFloat3.setDuration(500L);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat4.setStartDelay(400L);
        ofFloat4.addUpdateListener(new trb(this, (byte) 4));
        ofFloat4.setInterpolator(q53Var);
        ofFloat4.setDuration(900L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        this.H = animatorSet;
        animatorSet.start();
        gl.e3(pbbVar, 5000L);
    }

    public float getPrepareProgress() {
        return this.G;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        Canvas canvas2 = canvas;
        if (this.a == null) {
            return;
        }
        super.onDraw(canvas);
        canvas2.save();
        canvas2.translate(this.d, (getMeasuredHeight() - this.a.getHeight()) >> 1);
        float f2 = this.f;
        Paint paint = this.c;
        if (f2 != 0.0f) {
            StaticLayout staticLayout = this.a;
            int i = this.x;
            int i2 = this.y;
            int lineForOffset = staticLayout.getLineForOffset(i);
            int lineForOffset2 = staticLayout.getLineForOffset(i2);
            int primaryHorizontal = (int) staticLayout.getPrimaryHorizontal(i);
            int primaryHorizontal2 = (int) staticLayout.getPrimaryHorizontal(i2);
            float f3 = primaryHorizontal;
            if (lineForOffset != lineForOffset2) {
                canvas.drawRect(f3, staticLayout.getLineTop(lineForOffset), staticLayout.getLineWidth(lineForOffset), staticLayout.getLineBottom(lineForOffset), paint);
                canvas.drawRect(0.0f, staticLayout.getLineTop(lineForOffset2), primaryHorizontal2, staticLayout.getLineBottom(lineForOffset2), paint);
                while (true) {
                    lineForOffset++;
                    if (lineForOffset >= lineForOffset2) {
                        break;
                    } else {
                        canvas.drawRect(0.0f, staticLayout.getLineTop(lineForOffset), staticLayout.getLineWidth(lineForOffset), staticLayout.getLineBottom(lineForOffset), paint);
                    }
                }
            } else {
                canvas2.drawRect(f3, staticLayout.getLineTop(lineForOffset), primaryHorizontal2, staticLayout.getLineBottom(lineForOffset), paint);
            }
            canvas2 = canvas;
        }
        this.a.draw(canvas2);
        int M = gl.M(14.0f);
        int lineForOffset3 = this.a.getLineForOffset(this.y);
        this.a.getPrimaryHorizontal(this.y);
        int lineBottom = this.a.getLineBottom(lineForOffset3);
        int i3 = this.y;
        int i4 = this.r;
        if (i3 == i4) {
            b(this.K, this.a.getPrimaryHorizontal(i4), this.a.getLineTop(lineForOffset3), gl.O(4.0f) + this.a.getPrimaryHorizontal(this.r), this.a.getLineBottom(lineForOffset3), gl.O(4.0f), gl.O(4.0f), false, true);
            canvas2.drawPath(this.K, paint);
        }
        float interpolation = this.e.getInterpolation(this.f);
        int primaryHorizontal3 = (int) (((this.a.getPrimaryHorizontal(this.n) - this.a.getPrimaryHorizontal(this.r)) * this.w) + nf4.A(1.0f, this.w, gl.O(4.0f), this.a.getPrimaryHorizontal(this.r)));
        canvas2.save();
        canvas2.translate(primaryHorizontal3, lineBottom);
        float f4 = M;
        float f5 = f4 / 2.0f;
        canvas2.scale(interpolation, interpolation, f5, f5);
        this.K.reset();
        Path path = this.K;
        Path.Direction direction = Path.Direction.CCW;
        path.addCircle(f5, f5, f5, direction);
        this.K.addRect(0.0f, 0.0f, f5, f5, direction);
        Path path2 = this.K;
        TextPaint textPaint = this.b;
        canvas2.drawPath(path2, textPaint);
        canvas2.restore();
        int lineForOffset4 = this.a.getLineForOffset(this.x);
        this.a.getPrimaryHorizontal(this.x);
        int lineBottom2 = this.a.getLineBottom(lineForOffset4);
        if (this.x == 0) {
            f = 4.0f;
            b(this.K, -gl.M(4.0f), this.a.getLineTop(lineForOffset4), 0.0f, this.a.getLineBottom(lineForOffset4), gl.M(4.0f), gl.M(4.0f), true, false);
            canvas2.drawPath(this.K, paint);
        } else {
            f = 4.0f;
        }
        canvas2.save();
        float primaryHorizontal4 = this.a.getPrimaryHorizontal(0);
        canvas2.translate(((int) (((this.a.getPrimaryHorizontal(this.h) - this.a.getPrimaryHorizontal(0)) * this.s) + rw6.B(1.0f, this.s, gl.M(f), primaryHorizontal4))) - M, lineBottom2);
        canvas2.scale(interpolation, interpolation, f5, f5);
        this.K.reset();
        this.K.addCircle(f5, f5, f5, direction);
        this.K.addRect(f5, 0.0f, f4, f5, direction);
        canvas2.drawPath(this.K, textPaint);
        canvas2.restore();
        canvas2.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != this.E || this.a == null) {
            Animator animator = this.H;
            if (animator != null) {
                animator.removeAllListeners();
                this.H.cancel();
            }
            String M0 = ue6.M0(2131743832, null);
            Matcher matcher = Pattern.compile("\\*\\*.*\\*\\*").matcher(M0);
            String group = matcher.matches() ? matcher.group() : null;
            String replace = M0.replace("**", "");
            this.a = new StaticLayout(replace, this.b, getMeasuredWidth() - (this.d << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = 0;
            this.n = 0;
            if (group != null) {
                i3 = replace.indexOf(group);
                this.h = i3;
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                this.n = group.length() + i3;
            } else {
                int i4 = 0;
                for (int i5 = 0; i5 < replace.length(); i5++) {
                    if (replace.charAt(i5) == ' ') {
                        i4++;
                        if (i4 == 2) {
                            this.h = i5 + 1;
                        }
                        if (i4 == 3) {
                            this.n = i5 - 1;
                        }
                    }
                }
            }
            int i6 = this.n;
            if (i6 == 0) {
                i6 = replace.length();
                this.n = i6;
            }
            StaticLayout staticLayout = this.a;
            int offsetForHorizontal = staticLayout.getOffsetForHorizontal(staticLayout.getLineForOffset(i6), this.a.getWidth() - 1);
            this.r = offsetForHorizontal;
            this.x = this.h;
            this.y = this.n;
            if (this.F) {
                this.G = 1.0f;
                this.f = 1.0f;
                this.x = 0;
                this.y = offsetForHorizontal;
                this.s = 0.0f;
                this.w = 0.0f;
            } else if (this.J) {
                c();
            }
            this.J = false;
            this.E = getMeasuredWidth();
        }
        int height = this.a.getHeight() + (gl.M(8.0f) << 1);
        if (height < gl.M(56.0f)) {
            height = gl.M(56.0f);
        }
        setMeasuredDimension(getMeasuredWidth(), height);
    }
}
