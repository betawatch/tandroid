// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u4d extends FrameLayout {
    public static final /* synthetic */ int J = 0;
    public AnimatorSet E;
    public int F;
    public int G;
    public final hqc H;
    public final /* synthetic */ y4d I;
    public final ImageReceiver a;
    public boolean b;
    public final TextPaint c;
    public StaticLayout d;
    public StaticLayout e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4d(y4d y4dVar, Activity activity) {
        super(activity);
        this.I = y4dVar;
        this.y = true;
        this.H = new hqc(this, (byte) 27);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(ol.M(12.0f));
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-15095832);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(-6975081);
        Paint paint3 = new Paint(1);
        this.n = paint3;
        paint3.setColor(-1);
        this.a = new ImageReceiver(this);
    }

    public final void a() {
        hqc hqcVar = this.H;
        ol.r(hqcVar);
        if (this.y && this.I.a.c0()) {
            ol.e3(hqcVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s == i || i < 0 || this.I.I) {
            return;
        }
        this.s = i;
        StaticLayout staticLayout = new StaticLayout(ol.h0(this.s, false, false), this.c, ol.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            this.r = (int) Math.ceil(this.d.getLineWidth(0));
        }
        invalidate();
    }

    public final void c(int i) {
        if (this.b || i < 0 || this.I.I) {
            return;
        }
        this.w = i;
        this.e = new StaticLayout(ol.h0(this.w, false, false), this.c, ol.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public final void d(boolean z, boolean z2) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        boolean z3 = this.y;
        Property property = View.ALPHA;
        if (z3) {
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<u4d, Float>) property, 1.0f));
                this.E.setDuration(150L);
                this.E.addListener(new t4d(this, (byte) 0));
                this.E.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.E = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, (Property<u4d, Float>) property, 0.0f));
            this.E.setDuration(150L);
            this.E.addListener(new t4d(this, (byte) 1));
            this.E.start();
        } else {
            setAlpha(0.0f);
        }
        a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M;
        int M2;
        Canvas canvas2;
        int i;
        y4d y4dVar = this.I;
        if (y4dVar.Q) {
            if (y4dVar.N && y4dVar.O != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - y4dVar.M;
                y4dVar.M = currentTimeMillis;
                float f = y4dVar.O - (j / 150.0f);
                y4dVar.O = f;
                if (f < 0.0f) {
                    y4dVar.O = 0.0f;
                }
                invalidate();
            }
            float f2 = y4dVar.O;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.h(canvas, null);
        }
        if (y4dVar.a.d == null || y4dVar.I) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!y4dVar.V) {
            if (this.d != null) {
                canvas.save();
                canvas.translate((measuredWidth - ol.M(58.0f)) - this.r, measuredHeight - ol.M((y4dVar.U ? 6 : 10) + 29));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (this.e != null) {
                canvas.save();
                canvas.translate(ol.M(18.0f), measuredHeight - ol.M((y4dVar.U ? 6 : 10) + 29));
                this.e.draw(canvas);
                canvas.restore();
            }
        }
        if (this.s != 0) {
            int i2 = 0;
            if (y4dVar.V) {
                M = measuredHeight - ol.M(3.0f);
                M2 = ol.M(7.0f);
            } else if (y4dVar.U) {
                M = measuredHeight - ol.M(29.0f);
                i2 = ol.M(36.0f) + this.r;
                measuredWidth = (measuredWidth - ol.M(76.0f)) - this.r;
                M2 = ol.M(28.0f);
            } else {
                M = measuredHeight - ol.M(13.0f);
                M2 = ol.M(12.0f);
            }
            int i3 = measuredHeight - M2;
            boolean z = y4dVar.U;
            Paint paint = this.h;
            if (z) {
                canvas.drawRect(i2, M, measuredWidth, ol.M(3.0f) + M, paint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            int i4 = this.b ? this.G : ((int) ((this.w / this.s) * (measuredWidth - i2))) + i2;
            int i5 = this.x;
            if (i5 != 0 && (i = this.s) != 0) {
                float f3 = i2;
                float f4 = M;
                float B = z00.B(i5, i, measuredWidth - i2, f3);
                float M3 = ol.M(3.0f) + M;
                if (y4dVar.U) {
                    paint = this.n;
                }
                canvas2.drawRect(f3, f4, B, M3, paint);
            }
            float f5 = i4;
            float M4 = ol.M(3.0f) + M;
            Paint paint2 = this.f;
            canvas2.drawRect(i2, M, f5, M4, paint2);
            if (y4dVar.V) {
                return;
            }
            canvas2.drawCircle(f5, i3, ol.M(this.b ? 7.0f : 5.0f), paint2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.y) {
            onTouchEvent(motionEvent);
            return this.b;
        }
        d(true, true);
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int measuredWidth;
        int measuredHeight;
        int i;
        int i2;
        y4d y4dVar = this.I;
        llc llcVar = y4dVar.a;
        if (y4dVar.U) {
            i = ol.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - ol.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - ol.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - ol.M(12.0f);
            i = 0;
        }
        int i3 = this.s;
        if (i3 != 0) {
            i2 = (int) ((this.w / i3) * (measuredWidth - i));
        } else {
            i2 = 0;
        }
        int i4 = i2 + i;
        int action = motionEvent.getAction();
        hqc hqcVar = this.H;
        if (action == 0) {
            if (!this.y || y4dVar.V || y4dVar.I) {
                d(true, true);
            } else if (this.s != 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x >= i4 - ol.M(10.0f) && x <= ol.M(10.0f) + i4 && y >= measuredHeight - ol.M(10.0f) && y <= ol.M(10.0f) + measuredHeight) {
                    this.b = true;
                    this.F = x;
                    this.G = i4;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    invalidate();
                }
            }
            ol.r(hqcVar);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (y4dVar.x && llcVar.c0()) {
                ol.e3(hqcVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (y4dVar.x) {
                    int i5 = (int) (((this.G - i) / (measuredWidth - i)) * this.s);
                    this.w = i5;
                    llcVar.p0(i5 * 1000, false);
                }
            }
        } else if (motionEvent.getAction() == 2 && this.b) {
            int x2 = (int) motionEvent.getX();
            int i6 = this.G - (this.F - x2);
            this.G = i6;
            this.F = x2;
            if (i6 < i) {
                this.G = i;
                i6 = i;
            } else if (i6 > measuredWidth) {
                this.G = measuredWidth;
                i6 = measuredWidth;
            }
            c((int) (((i6 - i) / (measuredWidth - i)) * this.s * 1000));
            invalidate();
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        a();
    }
}
