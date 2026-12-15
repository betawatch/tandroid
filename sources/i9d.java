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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i9d extends FrameLayout {
    public static final /* synthetic */ int J = 0;
    public AnimatorSet E;
    public int F;
    public int G;
    public final b3d H;
    public final /* synthetic */ m9d I;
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
    public i9d(m9d m9dVar, Activity activity) {
        super(activity);
        this.I = m9dVar;
        this.y = true;
        this.H = new b3d(this, (byte) 10);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(12.0f));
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
        b3d b3dVar = this.H;
        bm.r(b3dVar);
        if (this.y && this.I.a.c0()) {
            bm.g3(b3dVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s == i || i < 0 || this.I.I) {
            return;
        }
        this.s = i;
        StaticLayout staticLayout = new StaticLayout(bm.h0(this.s, false, false), this.c, bm.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        this.e = new StaticLayout(bm.h0(this.w, false, false), this.c, bm.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<i9d, Float>) property, 1.0f));
                this.E.setDuration(150L);
                this.E.addListener(new h9d(this, (byte) 0));
                this.E.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.E = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, (Property<i9d, Float>) property, 0.0f));
            this.E.setDuration(150L);
            this.E.addListener(new h9d(this, (byte) 1));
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
        m9d m9dVar = this.I;
        if (m9dVar.Q) {
            if (m9dVar.N && m9dVar.O != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - m9dVar.M;
                m9dVar.M = currentTimeMillis;
                float f = m9dVar.O - (j / 150.0f);
                m9dVar.O = f;
                if (f < 0.0f) {
                    m9dVar.O = 0.0f;
                }
                invalidate();
            }
            float f2 = m9dVar.O;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.h(canvas, null);
        }
        if (m9dVar.a.d == null || m9dVar.I) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!m9dVar.V) {
            if (this.d != null) {
                canvas.save();
                canvas.translate((measuredWidth - bm.M(58.0f)) - this.r, measuredHeight - bm.M((m9dVar.U ? 6 : 10) + 29));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (this.e != null) {
                canvas.save();
                canvas.translate(bm.M(18.0f), measuredHeight - bm.M((m9dVar.U ? 6 : 10) + 29));
                this.e.draw(canvas);
                canvas.restore();
            }
        }
        if (this.s != 0) {
            int i2 = 0;
            if (m9dVar.V) {
                M = measuredHeight - bm.M(3.0f);
                M2 = bm.M(7.0f);
            } else if (m9dVar.U) {
                M = measuredHeight - bm.M(29.0f);
                i2 = bm.M(36.0f) + this.r;
                measuredWidth = (measuredWidth - bm.M(76.0f)) - this.r;
                M2 = bm.M(28.0f);
            } else {
                M = measuredHeight - bm.M(13.0f);
                M2 = bm.M(12.0f);
            }
            int i3 = measuredHeight - M2;
            boolean z = m9dVar.U;
            Paint paint = this.h;
            if (z) {
                canvas.drawRect(i2, M, measuredWidth, bm.M(3.0f) + M, paint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            int i4 = this.b ? this.G : ((int) ((this.w / this.s) * (measuredWidth - i2))) + i2;
            int i5 = this.x;
            if (i5 != 0 && (i = this.s) != 0) {
                float f3 = i2;
                float f4 = M;
                float B = o40.B(i5, i, measuredWidth - i2, f3);
                float M3 = bm.M(3.0f) + M;
                if (m9dVar.U) {
                    paint = this.n;
                }
                canvas2.drawRect(f3, f4, B, M3, paint);
            }
            float f5 = i4;
            float M4 = bm.M(3.0f) + M;
            Paint paint2 = this.f;
            canvas2.drawRect(i2, M, f5, M4, paint2);
            if (m9dVar.V) {
                return;
            }
            canvas2.drawCircle(f5, i3, bm.M(this.b ? 7.0f : 5.0f), paint2);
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
        m9d m9dVar = this.I;
        vpc vpcVar = m9dVar.a;
        if (m9dVar.U) {
            i = bm.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - bm.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - bm.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - bm.M(12.0f);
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
        b3d b3dVar = this.H;
        if (action == 0) {
            if (!this.y || m9dVar.V || m9dVar.I) {
                d(true, true);
            } else if (this.s != 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x >= i4 - bm.M(10.0f) && x <= bm.M(10.0f) + i4 && y >= measuredHeight - bm.M(10.0f) && y <= bm.M(10.0f) + measuredHeight) {
                    this.b = true;
                    this.F = x;
                    this.G = i4;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    invalidate();
                }
            }
            bm.r(b3dVar);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (m9dVar.x && vpcVar.c0()) {
                bm.g3(b3dVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (m9dVar.x) {
                    int i5 = (int) (((this.G - i) / (measuredWidth - i)) * this.s);
                    this.w = i5;
                    vpcVar.p0(i5 * 1000, false);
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
