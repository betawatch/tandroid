// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.PixelCopy;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ard extends FrameLayout implements ypd {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final /* synthetic */ ThemeActivity L;
    public final ftd a;
    public final wfa b;
    public final byte c;
    public final byte d;
    public final TextPaint e;
    public int f;
    public ValueAnimator h;
    public Bitmap n;
    public final Rect r;
    public float s;
    public int w;
    public float x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ard(ThemeActivity themeActivity, Context context) {
        super(context);
        ww5 ww5Var;
        this.L = themeActivity;
        this.c = (byte) 12;
        this.d = (byte) 30;
        this.r = new Rect();
        this.w = -1;
        this.I = new Paint(2);
        this.J = new Paint();
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(an.M(16.0f));
        wfa wfaVar = new wfa(context);
        this.b = wfaVar;
        wfaVar.setReportChanges(true);
        wfaVar.setSeparatorsCount(19);
        wfaVar.setDelegate(new d79(this, (byte) 22));
        wfaVar.setImportantForAccessibility(2);
        addView(wfaVar, hyg.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        ww5Var = ((e) themeActivity).parentLayout;
        ftd ftdVar = new ftd(context, ww5Var, 0);
        this.a = ftdVar;
        ftdVar.setImportantForAccessibility(4);
        addView(ftdVar, hyg.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, wy0 wy0Var) {
        final ard ardVar;
        final wy0 wy0Var2;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
        ValueAnimator valueAnimator2 = this.h;
        ftd ftdVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (ftdVar.J != null) {
                ftdVar.J = null;
                og0 og0Var = ftdVar.b;
                if (og0Var != null) {
                    og0Var.dispose();
                    ftdVar.b = null;
                }
                ftdVar.d = null;
                ftdVar.h = false;
                ftdVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = ftdVar.getWidth();
        final int height = ftdVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && pwa.o() != 0 && wp7.g1().getBoolean("view_animations", true)) {
            ftdVar.getLocationInWindow(new int[2]);
            float f2 = f - r10[0];
            if (ftdVar.J != null) {
                ftdVar.J = null;
                og0 og0Var2 = ftdVar.b;
                if (og0Var2 != null) {
                    og0Var2.dispose();
                    ftdVar.b = null;
                }
                ftdVar.d = null;
                ftdVar.h = false;
                ftdVar.invalidate();
            }
            if (i >= 29 && ftdVar.isHardwareAccelerated() && ftdVar.getWidth() > 0) {
                etd etdVar = new etd(ftdVar);
                etdVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    vf2[] vf2VarArr = etdVar.q.r;
                    if (i2 >= vf2VarArr.length) {
                        break;
                    }
                    vf2 vf2Var = vf2VarArr[i2];
                    if (vf2Var != null && vf2Var.Q6 != null && vf2Var.getMessageObject() != null && vf2Var.getWidth() > 0 && vf2Var.S1(false) != null) {
                        dtd dtdVar = new dtd(etdVar);
                        etdVar.d[i2] = dtdVar;
                        dtdVar.a(vf2Var);
                        etdVar.e[i2] = new dtd(etdVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    etdVar.j = id.f();
                    Paint paint = new Paint();
                    etdVar.k = paint;
                    paint.setShader(etdVar.j);
                    etdVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    etdVar.l = paint2;
                    paint2.setShader(etdVar.j);
                }
                if (z) {
                    ftdVar.J = etdVar;
                    this.w = height;
                    this.x = 0.0f;
                    wy0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(uj7.O);
                    this.h.addUpdateListener(new yqd(this, (byte) 0));
                    this.h.addListener(new zqd(this, (byte) 1));
                    this.h.start();
                    return;
                }
                i = i3;
            }
        }
        if (i < 26 || parentActivity == null || parentActivity.getWindow() == null || !isAttachedToWindow() || width <= 0 || height <= 0 || !wp7.g1().getBoolean("view_animations", true)) {
            wy0Var.run();
            b();
            return;
        }
        int[] iArr = new int[2];
        ftdVar.getLocationInWindow(iArr);
        View decorView = parentActivity.getWindow().getDecorView();
        int i4 = iArr[0];
        int i5 = iArr[1];
        Rect rect = new Rect(i4, i5, width + i4, i5 + height);
        if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
            wy0Var.run();
            b();
            return;
        }
        int i6 = rect.left;
        int i7 = iArr[0];
        int i8 = rect.top;
        int i9 = iArr[1];
        final Rect rect2 = new Rect(i6 - i7, i8 - i9, rect.right - i7, rect.bottom - i9);
        final Bitmap createBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
        try {
            ardVar = this;
            wy0Var2 = wy0Var;
        } catch (Exception e) {
            e = e;
            ardVar = this;
            wy0Var2 = wy0Var;
        }
        try {
            PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: xqd
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    ard ardVar2 = ard.this;
                    Bitmap bitmap2 = createBitmap;
                    Rect rect3 = rect2;
                    int i11 = height;
                    wy0 wy0Var3 = wy0Var2;
                    if (i10 == 0 && ardVar2.isAttachedToWindow()) {
                        ardVar2.n = bitmap2;
                        ardVar2.r.set(rect3);
                        ardVar2.y = fqd.v0(null, fqd.oa, false);
                        ardVar2.w = i11;
                        ardVar2.x = 0.0f;
                        ardVar2.a.n = true;
                        ardVar2.s = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ardVar2.H = ofFloat2;
                        ofFloat2.setDuration(420L);
                        ardVar2.H.setInterpolator(uj7.O);
                        ardVar2.H.addUpdateListener(new yqd(ardVar2, (byte) 1));
                        ardVar2.H.addListener(new zqd(ardVar2, (byte) 0));
                        ardVar2.H.start();
                    } else {
                        bitmap2.recycle();
                    }
                    wy0Var3.run();
                    ardVar2.b();
                }
            }, new Handler(Looper.getMainLooper()));
        } catch (Exception e2) {
            e = e2;
            lk4.g(e, true);
            createBitmap.recycle();
            wy0Var2.run();
            ardVar.b();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Ej));
    }

    public final void b() {
        ftd ftdVar = this.a;
        for (vf2 vf2Var : ftdVar.getCells()) {
            vf2Var.getMessageObject().S1 = false;
            vf2Var.N1();
            vf2Var.requestLayout();
        }
        ftdVar.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            ftd ftdVar = this.a;
            float height = ftdVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(ftdVar.getLeft(), ftdVar.getTop(), ftdVar.getRight(), ftdVar.getTop() + height);
            int left = ftdVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, ftdVar.getTop() + rect.top);
            Paint paint = this.I;
            paint.setAlpha(i);
            canvas.drawBitmap(this.n, 0.0f, 0.0f, paint);
            int height2 = this.n.getHeight();
            if (rect.top + height2 < height) {
                int i2 = this.y;
                Paint paint2 = this.J;
                paint2.setColor(i2);
                paint2.setAlpha((int) ((1.0f - this.s) * Color.alpha(this.y)));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, height2, this.n.getWidth(), height - rect.top, paint2);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            this.h = null;
            valueAnimator.cancel();
            ftd ftdVar = this.a;
            if (ftdVar.J != null) {
                ftdVar.J = null;
                og0 og0Var = ftdVar.b;
                if (og0Var != null) {
                    og0Var.dispose();
                    ftdVar.b = null;
                }
                ftdVar.d = null;
                ftdVar.h = false;
                ftdVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        ValueAnimator valueAnimator2 = this.H;
        if (valueAnimator2 != null) {
            this.H = null;
            valueAnimator2.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = fqd.v0(null, fqd.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(pwa.S0), getMeasuredWidth() - an.M(39.0f), an.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.b.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.f != size) {
            int i3 = pwa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            ftd ftdVar = this.a;
            int measuredHeight = ftdVar.getMeasuredHeight();
            int round = Math.round(an.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                ftdVar.measure(View.MeasureSpec.makeMeasureSpec(ftdVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
                setMeasuredDimension(getMeasuredWidth(), (getMeasuredHeight() - measuredHeight) + round);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // ypd
    public final void updateColors() {
        wfa wfaVar = this.b;
        if (wfaVar == null) {
            return;
        }
        try {
            int v0 = fqd.v0(null, fqd.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                wfaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
