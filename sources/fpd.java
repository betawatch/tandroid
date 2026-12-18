// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fpd extends View {
    public int H;
    public float I;
    public boolean J;
    public boolean K;
    public float L;
    public float M;
    public float N;
    public AnimatorSet O;
    public epd P;
    public boolean Q;
    public final m30 R;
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

    public fpd(Context context) {
        super(context);
        this.Q = true;
        this.R = new m30(this);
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
        AnimatorSet animatorSet = this.O;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.N = f;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.R, f));
        this.O.setDuration(180L);
        this.O.addListener(new n7d(this, (byte) 12));
        this.O.start();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
    
        if (r4 > 1.0f) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z, float f) {
        epd epdVar;
        if (f == this.I) {
            return;
        }
        float f2 = f >= 0.0f ? 1.0f : 0.0f;
        f = f2;
        this.I = f;
        if (z && (epdVar = this.P) != null) {
            epdVar.b(f);
        }
        invalidate();
    }

    public float getZoom() {
        return this.O != null ? this.N : this.I;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        boolean z = getMeasuredWidth() > getMeasuredHeight();
        if (z) {
            this.h = cm.M(41.0f);
            this.n = measuredHeight;
            this.r = getMeasuredWidth() - cm.M(41.0f);
            this.s = measuredHeight;
            this.w = cm.M(18.0f) + this.h;
            this.x = measuredHeight;
            this.y = this.r - cm.M(18.0f);
            this.H = measuredHeight;
        } else {
            this.h = measuredWidth;
            this.n = cm.M(41.0f);
            this.r = measuredWidth;
            this.s = getMeasuredHeight() - cm.M(41.0f);
            this.w = measuredWidth;
            this.x = cm.M(18.0f) + this.n;
            this.y = measuredWidth;
            this.H = this.s - cm.M(18.0f);
        }
        int M = this.h - cm.M(7.0f);
        int M2 = this.n - cm.M(7.0f);
        int M3 = cm.M(7.0f) + this.h;
        int M4 = cm.M(7.0f) + this.n;
        Drawable drawable = this.a;
        drawable.setBounds(M, M2, M3, M4);
        drawable.draw(canvas);
        int M5 = this.r - cm.M(7.0f);
        int M6 = this.s - cm.M(7.0f);
        int M7 = cm.M(7.0f) + this.r;
        int M8 = cm.M(7.0f) + this.s;
        Drawable drawable2 = this.b;
        drawable2.setBounds(M5, M6, M7, M8);
        drawable2.draw(canvas);
        int i = this.y;
        int i2 = this.w;
        int i3 = this.H;
        int i4 = this.x;
        float f = this.I;
        int i5 = (int) (((i - i2) * f) + i2);
        int i6 = (int) (((i3 - i4) * f) + i4);
        Drawable drawable3 = this.c;
        Drawable drawable4 = this.d;
        if (z) {
            drawable3.setBounds(i2, i4 - cm.M(3.0f), this.y, cm.M(3.0f) + this.x);
            drawable4.setBounds(this.w, this.x - cm.M(3.0f), i5, cm.M(3.0f) + this.x);
        } else {
            drawable3.setBounds(i4, 0, i3, cm.M(6.0f));
            drawable4.setBounds(this.x, 0, i6, cm.M(6.0f));
            canvas.save();
            canvas.rotate(90.0f);
            canvas.translate(0.0f, (-this.w) - cm.M(3.0f));
        }
        drawable3.draw(canvas);
        drawable4.draw(canvas);
        if (!z) {
            canvas.restore();
        }
        Drawable drawable5 = this.K ? this.f : this.e;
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
        epd epdVar;
        if (!this.Q) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z2 = getMeasuredWidth() > getMeasuredHeight();
        int i = this.w;
        float f2 = i;
        float f3 = this.y - i;
        float f4 = this.I;
        int i2 = (int) ((f3 * f4) + f2);
        int i3 = this.x;
        float f5 = i3;
        float f6 = this.H - i3;
        int i4 = (int) ((f4 * f6) + f5);
        if (action == 1 || action == 0) {
            if (x < i2 - cm.M(20.0f) || x > cm.M(20.0f) + i2 || y < i4 - cm.M(25.0f) || y > cm.M(25.0f) + i4) {
                try {
                    if (x >= this.h - cm.M(16.0f)) {
                        if (x <= cm.M(16.0f) + this.h && y >= this.n - cm.M(16.0f)) {
                            if (y <= cm.M(16.0f) + this.n) {
                                if (action == 1 && a((((float) Math.floor(getZoom() / 0.25f)) * 0.25f) - 0.25f)) {
                                    performHapticFeedback(3);
                                } else {
                                    this.J = true;
                                }
                            }
                        }
                    }
                    if (x >= this.r - cm.M(16.0f)) {
                        if (x <= cm.M(16.0f) + this.r && y >= this.s - cm.M(16.0f)) {
                            if (y <= cm.M(16.0f) + this.s) {
                                if (action == 1 && a((((float) Math.floor(getZoom() / 0.25f)) * 0.25f) + 0.25f)) {
                                    performHapticFeedback(3);
                                } else {
                                    this.J = true;
                                }
                            }
                        }
                    }
                    if (z2) {
                        if (x >= this.w && x <= this.y) {
                            if (action == 0) {
                                this.L = x;
                                this.J = true;
                            } else if (Math.abs(this.L - x) <= cm.M(10.0f)) {
                                float f7 = (x - this.w) / (this.y - r2);
                                this.I = f7;
                                epd epdVar2 = this.P;
                                if (epdVar2 != null) {
                                    epdVar2.b(f7);
                                }
                                invalidate();
                            }
                        }
                    } else if (y >= this.x && y <= this.H) {
                        if (action == 1) {
                            this.M = y;
                            this.J = true;
                        } else if (Math.abs(this.M - y) <= cm.M(10.0f)) {
                            float f8 = (y - this.x) / (this.H - r0);
                            this.I = f8;
                            epd epdVar3 = this.P;
                            if (epdVar3 != null) {
                                epdVar3.b(f8);
                            }
                            invalidate();
                        }
                    }
                } catch (Exception unused) {
                }
            } else if (action == 0) {
                this.K = true;
                this.L = x - i2;
                this.M = y - i4;
                invalidate();
            }
            z = true;
            if (action == 1) {
                this.J = false;
                this.K = false;
                invalidate();
            }
            return !z || this.J || this.K || super.onTouchEvent(motionEvent);
        }
        if (action == 2 && this.K) {
            if (z2) {
                f = ((x + this.L) - f2) / f3;
                this.I = f;
            } else {
                f = ((y + this.M) - f5) / f6;
                this.I = f;
            }
            float f9 = 0.0f;
            if (f < 0.0f) {
                this.I = 0.0f;
            } else {
                f9 = 1.0f;
                if (f > 1.0f) {
                    this.I = 1.0f;
                }
                epdVar = this.P;
                if (epdVar != null) {
                    epdVar.b(f);
                }
                invalidate();
            }
            f = f9;
            epdVar = this.P;
            if (epdVar != null) {
            }
            invalidate();
        }
        z = false;
        if (action == 1) {
        }
        if (z) {
        }
    }

    public void setDelegate(epd epdVar) {
        this.P = epdVar;
    }
}
