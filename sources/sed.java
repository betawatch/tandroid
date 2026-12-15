// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sed extends View {
    public int E;
    public float F;
    public boolean G;
    public boolean H;
    public float I;
    public float J;
    public float K;
    public AnimatorSet L;
    public red M;
    public boolean N;
    public final c30 O;
    public final Drawable a;
    public final Drawable b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public sed(Context context) {
        super(context);
        this.N = true;
        this.O = new c30(this);
        this.a = context.getResources().getDrawable(R.drawable.zoom_minus);
        this.b = context.getResources().getDrawable(R.drawable.zoom_plus);
        this.c = context.getResources().getDrawable(R.drawable.zoom_slide);
        this.d = context.getResources().getDrawable(R.drawable.zoom_slide_a);
        this.e = context.getResources().getDrawable(R.drawable.zoom_round);
        this.f = context.getResources().getDrawable(R.drawable.zoom_round_b);
    }

    public final boolean a(float f) {
        if (f < 0.0f || f > 1.0f) {
            return false;
        }
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.K = f;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.L = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.O, f));
        this.L.setDuration(180L);
        this.L.addListener(new cxc(this, (byte) 12));
        this.L.start();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
    
        if (r4 > 1.0f) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z, float f) {
        red redVar;
        if (f == this.F) {
            return;
        }
        float f2 = f >= 0.0f ? 1.0f : 0.0f;
        f = f2;
        this.F = f;
        if (z && (redVar = this.M) != null) {
            redVar.b(f);
        }
        invalidate();
    }

    public float getZoom() {
        return this.L != null ? this.K : this.F;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        boolean z = getMeasuredWidth() > getMeasuredHeight();
        if (z) {
            this.h = bm.M(41.0f);
            this.n = measuredHeight;
            this.r = getMeasuredWidth() - bm.M(41.0f);
            this.s = measuredHeight;
            this.w = bm.M(18.0f) + this.h;
            this.x = measuredHeight;
            this.y = this.r - bm.M(18.0f);
            this.E = measuredHeight;
        } else {
            this.h = measuredWidth;
            this.n = bm.M(41.0f);
            this.r = measuredWidth;
            this.s = getMeasuredHeight() - bm.M(41.0f);
            this.w = measuredWidth;
            this.x = bm.M(18.0f) + this.n;
            this.y = measuredWidth;
            this.E = this.s - bm.M(18.0f);
        }
        int M = this.h - bm.M(7.0f);
        int M2 = this.n - bm.M(7.0f);
        int M3 = bm.M(7.0f) + this.h;
        int M4 = bm.M(7.0f) + this.n;
        Drawable drawable = this.a;
        drawable.setBounds(M, M2, M3, M4);
        drawable.draw(canvas);
        int M5 = this.r - bm.M(7.0f);
        int M6 = this.s - bm.M(7.0f);
        int M7 = bm.M(7.0f) + this.r;
        int M8 = bm.M(7.0f) + this.s;
        Drawable drawable2 = this.b;
        drawable2.setBounds(M5, M6, M7, M8);
        drawable2.draw(canvas);
        int i = this.y;
        int i2 = this.w;
        int i3 = this.E;
        int i4 = this.x;
        float f = this.F;
        int i5 = (int) (((i - i2) * f) + i2);
        int i6 = (int) (((i3 - i4) * f) + i4);
        Drawable drawable3 = this.c;
        Drawable drawable4 = this.d;
        if (z) {
            drawable3.setBounds(i2, i4 - bm.M(3.0f), this.y, bm.M(3.0f) + this.x);
            drawable4.setBounds(this.w, this.x - bm.M(3.0f), i5, bm.M(3.0f) + this.x);
        } else {
            drawable3.setBounds(i4, 0, i3, bm.M(6.0f));
            drawable4.setBounds(this.x, 0, i6, bm.M(6.0f));
            canvas.save();
            canvas.rotate(90.0f);
            canvas.translate(0.0f, (-this.w) - bm.M(3.0f));
        }
        drawable3.draw(canvas);
        drawable4.draw(canvas);
        if (!z) {
            canvas.restore();
        }
        Drawable drawable5 = this.H ? this.f : this.e;
        int intrinsicWidth = drawable5.getIntrinsicWidth() / 2;
        drawable5.setBounds(i5 - intrinsicWidth, i6 - intrinsicWidth, i5 + intrinsicWidth, i6 + intrinsicWidth);
        drawable5.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        red redVar;
        if (!this.N) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z2 = getMeasuredWidth() > getMeasuredHeight();
        int i = this.w;
        float f2 = i;
        float f3 = this.y - i;
        float f4 = this.F;
        int i2 = (int) ((f3 * f4) + f2);
        int i3 = this.x;
        float f5 = i3;
        float f6 = this.E - i3;
        int i4 = (int) ((f4 * f6) + f5);
        if (action == 1 || action == 0) {
            if (x < i2 - bm.M(20.0f) || x > bm.M(20.0f) + i2 || y < i4 - bm.M(25.0f) || y > bm.M(25.0f) + i4) {
                try {
                    if (x >= this.h - bm.M(16.0f)) {
                        if (x <= bm.M(16.0f) + this.h && y >= this.n - bm.M(16.0f)) {
                            if (y <= bm.M(16.0f) + this.n) {
                                if (action == 1 && a((((float) Math.floor(getZoom() / 0.25f)) * 0.25f) - 0.25f)) {
                                    performHapticFeedback(3);
                                } else {
                                    this.G = true;
                                }
                            }
                        }
                    }
                    if (x >= this.r - bm.M(16.0f)) {
                        if (x <= bm.M(16.0f) + this.r && y >= this.s - bm.M(16.0f)) {
                            if (y <= bm.M(16.0f) + this.s) {
                                if (action == 1 && a((((float) Math.floor(getZoom() / 0.25f)) * 0.25f) + 0.25f)) {
                                    performHapticFeedback(3);
                                } else {
                                    this.G = true;
                                }
                            }
                        }
                    }
                    if (z2) {
                        if (x >= this.w && x <= this.y) {
                            if (action == 0) {
                                this.I = x;
                                this.G = true;
                            } else if (Math.abs(this.I - x) <= bm.M(10.0f)) {
                                float f7 = (x - this.w) / (this.y - r2);
                                this.F = f7;
                                red redVar2 = this.M;
                                if (redVar2 != null) {
                                    redVar2.b(f7);
                                }
                                invalidate();
                            }
                        }
                    } else if (y >= this.x && y <= this.E) {
                        if (action == 1) {
                            this.J = y;
                            this.G = true;
                        } else if (Math.abs(this.J - y) <= bm.M(10.0f)) {
                            float f8 = (y - this.x) / (this.E - r0);
                            this.F = f8;
                            red redVar3 = this.M;
                            if (redVar3 != null) {
                                redVar3.b(f8);
                            }
                            invalidate();
                        }
                    }
                } catch (Exception unused) {
                }
            } else if (action == 0) {
                this.H = true;
                this.I = x - i2;
                this.J = y - i4;
                invalidate();
            }
            z = true;
            if (action == 1) {
                this.G = false;
                this.H = false;
                invalidate();
            }
            return !z || this.G || this.H || super.onTouchEvent(motionEvent);
        }
        if (action == 2 && this.H) {
            if (z2) {
                f = ((x + this.I) - f2) / f3;
                this.F = f;
            } else {
                f = ((y + this.J) - f5) / f6;
                this.F = f;
            }
            float f9 = 0.0f;
            if (f < 0.0f) {
                this.F = 0.0f;
            } else {
                f9 = 1.0f;
                if (f > 1.0f) {
                    this.F = 1.0f;
                }
                redVar = this.M;
                if (redVar != null) {
                    redVar.b(f);
                }
                invalidate();
            }
            f = f9;
            redVar = this.M;
            if (redVar != null) {
            }
            invalidate();
        }
        z = false;
        if (action == 1) {
        }
        if (z) {
        }
    }

    public void setDelegate(red redVar) {
        this.M = redVar;
    }
}
