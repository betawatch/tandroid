package org.telegram.ui.Components;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.StateSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class Switch extends View implements c6c {
    public int H;
    public int I;
    public Drawable J;
    public int K;
    public boolean L;
    public w2a M;
    public final int[] N;
    public byte O;
    public boolean P;
    public Bitmap[] Q;
    public Canvas[] R;
    public Bitmap S;
    public Canvas T;
    public float U;
    public float V;
    public float W;
    public final fo0 a;
    public Paint a0;
    public final RectF b;
    public Paint b0;
    public float c;
    public final f6c c0;
    public ObjectAnimator d;
    public int d0;
    public ObjectAnimator e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public int s;
    public float w;
    public int x;
    public int y;

    public Switch(Context context, f6c f6cVar) {
        super(context);
        this.a = new fo0(0, new xh0(this, (byte) 3), i83.h, 380L, true);
        this.w = 1.0f;
        this.x = j6c.l7;
        this.y = j6c.P6;
        int i = j6c.X5;
        this.H = i;
        this.I = i;
        this.N = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        this.c0 = f6cVar;
        this.b = new RectF();
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.r = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cm.M(2.0f));
        setHapticFeedbackEnabled(true);
    }

    public final void b(int i, boolean z, boolean z2) {
        if (z != this.h) {
            this.h = z;
            if (this.f && z2) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", z ? 1.0f : 0.0f);
                this.d = ofFloat;
                ofFloat.setDuration(200L);
                this.d.addListener(new uyb(this, (byte) 0));
                this.d.start();
            } else {
                ObjectAnimator objectAnimator = this.d;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                    this.d = null;
                }
                setProgress(z ? 1.0f : 0.0f);
            }
        }
        if (this.s != i) {
            this.s = i;
            if (this.f && z2) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "iconProgress", i == 0 ? 1.0f : 0.0f);
                this.e = ofFloat2;
                ofFloat2.setDuration(200L);
                this.e.addListener(new uyb(this, (byte) 1));
                this.e.start();
                return;
            }
            ObjectAnimator objectAnimator2 = this.e;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
                this.e = null;
            }
            setIconProgress(i == 0 ? 1.0f : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        b(this.s, z, z2);
    }

    public final void d(int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = i2;
        this.H = i3;
        this.I = i4;
    }

    public float getIconProgress() {
        return this.w;
    }

    public float getProgress() {
        return this.c;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0208, code lost:
    
        r6 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0203, code lost:
    
        if (r2 == 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00bb, code lost:
    
        if (r12 == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c3, code lost:
    
        r20 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        if (r12 != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01fd, code lost:
    
        if (r2 == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0205, code lost:
    
        r6 = 1.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03e8 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        f6c f6cVar;
        Paint paint;
        Paint paint2;
        float f;
        float f2;
        float f3;
        Paint paint3;
        Paint paint4;
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        Paint paint5;
        w2a w2aVar;
        Drawable drawable;
        if (getVisibility() == 0) {
            int M = cm.M(31.0f);
            int i4 = 2;
            int measuredWidth = (getMeasuredWidth() - M) / 2;
            float f4 = 14.0f;
            float f5 = 2.0f;
            float measuredHeight = (getMeasuredHeight() - cm.O(14.0f)) / 2.0f;
            float f6 = 7.0f;
            int M2 = cm.M(7.0f) + measuredWidth + ((int) (cm.M(17.0f) * this.c));
            int measuredHeight2 = getMeasuredHeight() / 2;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                f6cVar = this.c0;
                paint = this.r;
                float f7 = 1.0f;
                paint2 = this.n;
                float f8 = f4;
                f = f5;
                f2 = f6;
                if (i6 >= i4) {
                    break;
                }
                if (i6 == 1 && this.d0 == 0) {
                    i2 = M;
                    i3 = i5;
                } else {
                    Canvas canvas3 = i6 == 0 ? canvas : this.R[i5];
                    if (i6 == 1) {
                        this.Q[i5].eraseColor(i5);
                        paint2.setColor(-16777216);
                        i3 = i5;
                        this.T.drawRect(0.0f, 0.0f, this.S.getWidth(), this.S.getHeight(), paint2);
                        paint5 = paint2;
                        i2 = M;
                        this.T.drawCircle(this.U - getX(), this.V - getY(), this.W, this.a0);
                    } else {
                        i2 = M;
                        i3 = i5;
                        paint5 = paint2;
                    }
                    int i7 = this.d0;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            f7 = this.c;
                        }
                        int a = a(j6c.u0(this.x, f6cVar));
                        int a2 = a(j6c.u0(this.y, f6cVar));
                        if (i6 == 0 && (drawable = this.J) != null) {
                            if (this.K != (this.h ? a2 : a)) {
                                int i8 = this.h ? a2 : a;
                                this.K = i8;
                                drawable.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.MULTIPLY));
                            }
                        }
                        int red = Color.red(a);
                        int red2 = Color.red(a2);
                        int green = Color.green(a);
                        int green2 = Color.green(a2);
                        int blue = Color.blue(a);
                        int blue2 = Color.blue(a2);
                        int alpha = ((((int) (((Color.alpha(a2) - r6) * f7) + Color.alpha(a))) & v18.d4) << 24) | ((((int) (((red2 - red) * f7) + red)) & v18.d4) << 16) | ((((int) (((green2 - green) * f7) + green)) & v18.d4) << 8) | (((int) (((blue2 - blue) * f7) + blue)) & v18.d4);
                        paint5.setColor(alpha);
                        paint.setColor(alpha);
                        float O = cm.O(f8) + measuredHeight;
                        RectF rectF = this.b;
                        rectF.set(measuredWidth, measuredHeight, measuredWidth + i2, O);
                        canvas3.drawRoundRect(rectF, cm.O(f2), cm.O(f2), paint5);
                        canvas3.drawCircle(M2, measuredHeight2, cm.O(10.0f), paint5);
                        if (i6 == 0 && (w2aVar = this.M) != null) {
                            w2aVar.setBounds(M2 - cm.M(18.0f), measuredHeight2 - cm.M(18.0f), cm.M(18.0f) + M2, cm.M(18.0f) + measuredHeight2);
                            this.M.draw(canvas3);
                        } else if (i6 == 1) {
                            canvas3.drawBitmap(this.S, 0.0f, 0.0f, this.b0);
                        }
                    }
                }
                i6++;
                f4 = f8;
                M = i2;
                f5 = f;
                f6 = f2;
                i5 = i3;
                i4 = 2;
            }
            int i9 = i5;
            Paint paint6 = paint2;
            if (this.d0 != 0) {
                canvas.drawBitmap(this.Q[i9], 0.0f, 0.0f, (Paint) null);
            }
            int i10 = i9;
            int i11 = 2;
            while (i10 < i11) {
                if (i10 == 1 && this.d0 == 0) {
                    paint3 = paint6;
                    paint4 = paint;
                    i = 2;
                } else {
                    Canvas canvas4 = i10 == 0 ? canvas : this.R[1];
                    if (i10 == 1) {
                        this.Q[1].eraseColor(i9);
                    }
                    int i12 = this.d0;
                    if (i12 != 1) {
                        if (i12 != 2) {
                            f3 = this.c;
                        }
                    }
                    int u0 = j6c.u0(this.H, f6cVar);
                    int a3 = a(j6c.u0(this.I, f6cVar));
                    int red3 = Color.red(u0);
                    int red4 = Color.red(a3);
                    int green3 = Color.green(u0);
                    int green4 = Color.green(a3);
                    int blue3 = Color.blue(u0);
                    int blue4 = Color.blue(a3);
                    float f9 = f3;
                    paint6.setColor(((((int) (((Color.alpha(a3) - r7) * f9) + Color.alpha(u0))) & v18.d4) << 24) | ((((int) (((red4 - red3) * f9) + red3)) & v18.d4) << 16) | ((((int) (((green4 - green3) * f9) + green3)) & v18.d4) << 8) | (((int) (((blue4 - blue3) * f9) + blue3)) & v18.d4));
                    float f10 = M2;
                    float f11 = measuredHeight2;
                    canvas4.drawCircle(f10, f11, cm.M(8.0f), paint6);
                    if (i10 == 0) {
                        if (this.J != null) {
                            float f12 = this.a.e;
                            if (f12 > 0.0f) {
                                boolean z = f12 < 1.0f;
                                if (z) {
                                    canvas.save();
                                    canvas.scale(f12, f12, f10, f11);
                                }
                                Drawable drawable2 = this.J;
                                drawable2.setBounds(fr1.z(2, M2, drawable2), fr1.y(2, measuredHeight2, this.J), fr1.w(2, M2, this.J), fr1.j(2, measuredHeight2, this.J));
                                this.J.draw(canvas4);
                                if (z) {
                                    canvas.restore();
                                }
                            }
                        } else {
                            int i13 = this.s;
                            if (i13 == 1) {
                                M2 = (int) (f10 - (cm.M(10.8f) - (cm.M(1.3f) * this.c)));
                                measuredHeight2 = (int) (f11 - (cm.M(8.5f) - (cm.M(0.5f) * this.c)));
                                int O2 = ((int) cm.O(4.6f)) + M2;
                                int O3 = (int) (cm.O(9.5f) + measuredHeight2);
                                int M3 = cm.M(f) + O2;
                                int M4 = cm.M(f) + O3;
                                int O4 = ((int) cm.O(7.5f)) + M2;
                                int O5 = ((int) cm.O(5.4f)) + measuredHeight2;
                                int M5 = cm.M(f2) + O4;
                                int M6 = cm.M(f2) + O5;
                                paint3 = paint6;
                                float f13 = this.c;
                                paint4 = paint;
                                canvas2 = canvas4;
                                canvas2.drawLine((int) (((O2 - O4) * f13) + O4), (int) (((O3 - O5) * f13) + O5), (int) (((M3 - M5) * f13) + M5), (int) (((M4 - M6) * f13) + M6), paint4);
                                canvas2.drawLine(((int) cm.O(7.5f)) + M2, ((int) cm.O(12.5f)) + measuredHeight2, cm.M(f2) + r3, r4 - cm.M(f2), paint4);
                                i = 2;
                                if (i10 == 1) {
                                    canvas2.drawBitmap(this.S, 0.0f, 0.0f, this.b0);
                                }
                            } else {
                                paint3 = paint6;
                                Paint paint7 = paint;
                                canvas2 = canvas4;
                                i = 2;
                                if (i13 == 2 || this.e != null) {
                                    paint7.setAlpha((int) ((1.0f - this.w) * 255.0f));
                                    paint4 = paint7;
                                    canvas2.drawLine(f10, f11, f10, measuredHeight2 - cm.M(5.0f), paint4);
                                    canvas2.save();
                                    canvas2.rotate(this.w * (-90.0f), f10, f11);
                                    canvas2.drawLine(f10, f11, cm.M(4.0f) + M2, f11, paint4);
                                    canvas2.restore();
                                } else {
                                    paint4 = paint7;
                                }
                                if (i10 == 1) {
                                }
                            }
                        }
                    }
                    paint3 = paint6;
                    paint4 = paint;
                    canvas2 = canvas4;
                    i = 2;
                    if (i10 == 1) {
                    }
                }
                i10++;
                i11 = i;
                paint = paint4;
                paint6 = paint3;
                i9 = 0;
            }
            if (this.d0 != 0) {
                canvas.drawBitmap(this.Q[1], 0.0f, 0.0f, (Paint) null);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.h);
    }

    public void setDrawIconType(int i) {
        this.s = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDrawRipple(boolean z) {
        int i;
        if (z == this.L) {
            return;
        }
        this.L = z;
        if (this.M == null) {
            new Paint(1).setColor(-1);
            w2a w2aVar = new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{0}), null, null);
            this.M = w2aVar;
            w2aVar.setRadius(cm.M(18.0f));
            this.M.setCallback(this);
        }
        boolean z2 = this.h;
        byte b = this.O;
        if (!z2) {
            if (b != 1) {
                i = j6c.M6;
                this.M.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{a(j6c.u0(i, this.c0))}));
                z2 = this.h;
                this.O = z2 ? (byte) 2 : (byte) 1;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.M.setHotspot(!z2 ? 0.0f : cm.M(100.0f), cm.M(18.0f));
            }
            this.M.setState(!z ? this.N : StateSet.NOTHING);
            invalidate();
        }
        if (b != 2) {
            i = j6c.N6;
            this.M.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{a(j6c.u0(i, this.c0))}));
            z2 = this.h;
            this.O = z2 ? (byte) 2 : (byte) 1;
        }
        if (Build.VERSION.SDK_INT >= 28 && z) {
            this.M.setHotspot(!z2 ? 0.0f : cm.M(100.0f), cm.M(18.0f));
        }
        this.M.setState(!z ? this.N : StateSet.NOTHING);
        invalidate();
    }

    public void setIcon(int i) {
        if (i != 0) {
            Drawable mutate = getResources().getDrawable(i).mutate();
            this.J = mutate;
            if (mutate != null) {
                int u0 = j6c.u0(this.h ? this.y : this.x, this.c0);
                this.K = u0;
                mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            this.J = null;
        }
        invalidate();
    }

    public void setIconProgress(float f) {
        if (this.w == f) {
            return;
        }
        this.w = f;
        invalidate();
    }

    public void setOverrideColor(int i) {
        if (this.d0 != i) {
            if (this.Q == null) {
                try {
                    this.Q = new Bitmap[2];
                    this.R = new Canvas[2];
                    for (int i2 = 0; i2 < 2; i2++) {
                        this.Q[i2] = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        this.R[i2] = new Canvas(this.Q[i2]);
                    }
                    this.S = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    this.T = new Canvas(this.S);
                    Paint paint = new Paint(1);
                    this.a0 = paint;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    this.b0 = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    this.P = true;
                } catch (Throwable unused) {
                    return;
                }
            }
            if (this.P) {
                this.d0 = i;
                this.U = 0.0f;
                this.V = 0.0f;
                this.W = 0.0f;
                invalidate();
            }
        }
    }

    public void setProgress(float f) {
        if (this.c == f) {
            return;
        }
        this.c = f;
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        this.O = (byte) 0;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        w2a w2aVar = this.M;
        return w2aVar != null && drawable == w2aVar;
    }

    public int a(int i) {
        return i;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnCheckedChangeListener(vyb vybVar) {
    }
}
