// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.StateSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k9a extends FrameLayout {
    public static final int[] d = {xw7.E1, 76, xw7.x2, 96, xw7.V1, 76, xw7.T2, xw7.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(Context context, k0c k0cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new t75(8);
                this.b = k0cVar;
                break;
            default:
                LinearLayout i = nu9.i(context, 1);
                jo joVar = new jo(context, false, false, false);
                this.b = joVar;
                int i2 = p0c.A6;
                r1c.U(joVar, i2, k0cVar);
                joVar.setTextSize(bm.M(17.0f));
                joVar.setTypeface(bm.o());
                i.addView(joVar, o6f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                r1c.X(textView, i2, k0cVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                i.addView(textView, o6f.r(-2, -2, 1));
                addView(i, o6f.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int max = Math.max(1, Math.round(f / 15.0f));
        float f2 = i2;
        int max2 = Math.max(1, Math.round(f2 / 15.0f));
        Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(max / f, max2 / f2);
        canvas.drawColor(p0c.v0(null, p0c.ye, false));
        Drawable r0 = p0c.r0();
        if (r0 != null) {
            try {
                if (!(r0 instanceof BitmapDrawable) || ((BitmapDrawable) r0).getTileModeX() == Shader.TileMode.REPEAT || r0.getIntrinsicWidth() <= 0 || r0.getIntrinsicHeight() <= 0) {
                    r0.setBounds(0, 0, i, i2);
                } else {
                    float max3 = Math.max(f / r0.getIntrinsicWidth(), f2 / r0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(r0.getIntrinsicWidth() * max3);
                    int ceil2 = (int) Math.ceil(r0.getIntrinsicHeight() * max3);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    r0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                }
                r0.draw(canvas);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(p0c.v0(null, p0c.la, false));
        RectF rectF = new RectF();
        float M = bm.M(16.0f);
        float M2 = (i2 - bm.n) - bm.M(64.0f);
        float M3 = bm.M(56.0f) + bm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = bm.M(d[i5]);
            rectF.set(bm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + bm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + bm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        n98 n98Var = (n98) this.c;
        Drawable drawable = n98Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof cp7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            n98Var.a.draw(canvas);
        } else {
            int max = Math.max(0, n98Var.H);
            float max2 = Math.max(getMeasuredWidth() / n98Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / n98Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(n98Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(n98Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            n98Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            n98Var.a.draw(canvas);
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (Paint) this.b);
    }

    public final /* synthetic */ Boolean c(MotionEvent motionEvent) {
        return Boolean.valueOf(super.dispatchTouchEvent(motionEvent));
    }

    public final /* synthetic */ Boolean d(MotionEvent motionEvent) {
        return Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v7 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k0c k0cVar;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        ?? r12;
        tx9 tx9Var;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = p0c.U6;
                k0cVar = ((e) ((lp0) this.c).d).resourceProvider;
                paint.setColor(p0c.u0(i, k0cVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 4:
                vs0 vs0Var = (vs0) this.c;
                if (vs0Var.s != null && vs0Var.w) {
                    canvas.drawColor(Color.argb((int) (vs0Var.x * 56.0f), 0, 0, 0));
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
            case 7:
            case 10:
            case 11:
            case 12:
            case 15:
            case 17:
            case 18:
            case 20:
            case 21:
            case 22:
            default:
                super.dispatchDraw(canvas);
                break;
            case 6:
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(p0c.u0(p0c.U6, ((ai1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                cd2 cd2Var = (cd2) this.c;
                int measuredWidth = cd2Var.getMeasuredWidth();
                int i2 = cd2Var.f;
                float x = cd2Var.getX();
                float f5 = cd2Var.e;
                wja wjaVar = cd2Var.d;
                wjaVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), wjaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(p0c.u0(p0c.X6, ((vg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = bm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, bm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(xr1.h(4.0f, i3, M), height, bm.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                b54 b54Var = (b54) this.c;
                if (b54Var.H.v0 || b54Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xw7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (b54Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 16:
                t75 t75Var = (t75) this.c;
                t75Var.b(p0c.p1(0.65f, p0c.u0(p0c.X5, (k0c) this.b)));
                t75Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                de5 de5Var = (de5) this.c;
                sd0 sd0Var = de5Var.K;
                TextView textView = de5Var.L;
                float f6 = de5Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    sd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - a73.f.getInterpolation(f6);
                    float left = (de5Var.Q - getLeft()) * interpolation;
                    float left2 = (de5Var.R - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((de5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    sd0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 23:
                ov8 ov8Var = (ov8) this.b;
                ov8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, bm.M(2.0f), getMeasuredWidth(), bm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = ov8Var.f;
                paint5.setAlpha(((lv8) this.c).A1);
                canvas.drawRoundRect(rectF2, bm.M(24.0f) - 1, bm.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.a5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.b5, (ProfileActivity.v2(profileActivity.r) + profileActivity.r.getY()) - (profileActivity.a5 instanceof xxa ? ((xxa) r3).getTextOffsetY() : 0));
                    f3 = 28.0f;
                    r12 = 0;
                    f2 = 255.0f;
                    f = 0.0f;
                    z = true;
                    f4 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.a5.getMeasuredWidth(), profileActivity.a5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                    profileActivity.a5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    f = 0.0f;
                    f2 = 255.0f;
                    f3 = 28.0f;
                    f4 = 24.0f;
                    z = true;
                    r12 = 0;
                }
                xxa xxaVar = profileActivity.c5;
                if (xxaVar != null && xxaVar.getPaint().getTextSize() > f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.c5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.c5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.c5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.c5.getMeasuredWidth(), profileActivity.c5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * f2), 31);
                    profileActivity.c5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.w5 && profileActivity.E6 != f && profileActivity.u5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = bm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (bm.M(f3) - profileActivity.v5)) - M2) - profileActivity.t2();
                    profileActivity.y5.g0(x2, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.y5.setAlpha(profileActivity.E6);
                    canvas.save();
                    float f7 = profileActivity.E6;
                    canvas.scale(f7, f7, profileActivity.y5.q(), profileActivity.y5.r());
                    profileActivity.y5.g(canvas);
                    canvas.restore();
                    float f8 = profileActivity.u5;
                    kc1 kc1Var = (kc1) this.b;
                    if (f8 == f) {
                        if (kc1Var == null) {
                            kc1 kc1Var2 = new kc1(this);
                            this.b = kc1Var2;
                            kc1Var2.h = new zm8(this, (byte) 21);
                        }
                        float M3 = (1.0f - profileActivity.u5) * bm.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.T != null ? profileActivity.T.getVisibilityFactor() * (bm.M(f4) + textWidth + bm.M(4.0f)) : f) + M3;
                        RectF rectF3 = bm.P;
                        rectF3.set(x2 - bm.M(4.0f), measuredHeight - bm.M(14.0f), x2 + max + bm.M(4.0f), measuredHeight + bm.M(14.0f));
                        kc1 kc1Var3 = (kc1) this.b;
                        kc1Var3.i = r12;
                        kc1Var3.c = r12;
                        kc1Var3.a(rectF3);
                        kc1 kc1Var4 = (kc1) this.b;
                        kc1Var4.n = z;
                        int p = fp2.p(-1, 50);
                        kc1Var4.g.setColor((int) r12);
                        tx9 tx9Var2 = kc1Var4.e;
                        if (tx9Var2 != null) {
                            p0c.F1(tx9Var2, p, z);
                        }
                        kc1 kc1Var5 = (kc1) this.b;
                        kc1Var5.c(canvas, kc1Var5.g);
                        tx9 tx9Var3 = kc1Var5.e;
                        if (tx9Var3 != null) {
                            tx9Var3.draw(canvas);
                            break;
                        }
                    } else if (kc1Var != null && (tx9Var = kc1Var.e) != null) {
                        tx9Var.setState(StateSet.NOTHING);
                        tx9Var.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                dxc dxcVar = (dxc) this.b;
                dxcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, bm.M(28.0f), bm.M(28.0f), dxcVar.b());
                super.dispatchDraw(canvas);
                break;
            case 26:
                Paint paint6 = (Paint) this.b;
                hf9 hf9Var = (hf9) this.c;
                k0c k0cVar2 = hf9Var.l0;
                byte b = hf9Var.N0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? fp2.p(-1, 30) : fp2.f(0.7f, p0c.u0(p0c.z8, k0cVar2), p0c.u0(p0c.b5, k0cVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - bm.O(6.0f)) / 2.0f;
                float d2 = hf9Var.d();
                RectF rectF5 = bm.P;
                rectF5.set(measuredWidth2 - measuredWidth3, (measuredHeight2 - measuredWidth3) - d2, measuredWidth2 + measuredWidth3, measuredHeight2 + measuredWidth3 + d2);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth2, measuredHeight2);
                canvas.drawRoundRect(rectF5, measuredWidth3, measuredWidth3, paint6);
                canvas.restore();
                canvas.save();
                canvas.translate(0.0f, d2);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 12:
                if (keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 4) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                u73 u73Var = (u73) this.c;
                if (!u73Var.k) {
                    return true;
                }
                u73Var.d();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                super.dispatchSetPressed(z);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                o oVar = (o) this.c;
                bzb m = oVar.R0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (oVar.R0.w() && oVar.R0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() != 0 || !oVar.R0.w() || (motionEvent.getY() >= linearLayout.getTop() && motionEvent.getY() <= linearLayout.getBottom())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (oVar.R0.m(getContext()).onTouchEvent(obtain)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 16:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                wq5 wq5Var = (wq5) ((ko2) this.c).c;
                return wq5Var != null ? wq5Var.a(motionEvent, new g75(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof y78) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                float f = profileActivity.R1;
                if (f >= 1.0f || view == profileActivity.a0 || view == profileActivity.c0 || view == profileActivity.d0) {
                    return super.drawChild(canvas, view, j);
                }
                if (f <= 0.0f) {
                    return false;
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (profileActivity.R1 * 255.0f), 31);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 27:
                return view != ((SecretMediaViewer) this.b).x && super.drawChild(canvas, view, j);
            case 28:
                if (view != ((jca) this.c).i0 || !op5.b || !op5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((jca) this.c).i0.getChildCount(); i++) {
                    View childAt = ((jca) this.c).i0.getChildAt(i);
                    if (childAt instanceof sba) {
                        sba sbaVar = (sba) childAt;
                        if (sbaVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (sbaVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (sbaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (sbaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((sbaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((sbaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(sbaVar.getAnimatedScale(), sbaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof nba) || (childAt instanceof mba) || (childAt instanceof oba)) {
                        ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                        canvas.save();
                        canvas.clipRect((Rect) this.b);
                        super.drawChild(canvas, view, j);
                        canvas.restore();
                    }
                }
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void f(float f) {
        jo joVar = (jo) this.b;
        joVar.a();
        joVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(u7f.a(f, 0.0f, 1.0f) * 100.0f))), !wi6.a0, true);
        b81 b81Var = (b81) this.c;
        b81Var.c = f;
        b81Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                u73 u73Var = (u73) this.c;
                float f = u73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && u73Var.w) {
                    u73Var.v = f2;
                    k9a k9aVar = u73Var.c;
                    t73 t73Var = u73Var.a;
                    if (!u73Var.r) {
                        float f3 = u73Var.u;
                        int M = bm.M(32.0f);
                        byte b = u73Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = bm.M(24.0f);
                        }
                        float f4 = M;
                        if (t73Var.getMeasuredHeight() + f3 > (k9aVar.getMeasuredHeight() - u73Var.v) - f4) {
                            f3 = ((k9aVar.getMeasuredHeight() - u73Var.v) - t73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        t73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new p73(u73Var, b2)).setInterpolator(a73.f).start();
                    }
                }
                return super.fitSystemWindows(rect);
            default:
                return super.fitSystemWindows(rect);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 15:
                super.invalidate();
                ((hp4) this.c).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                if (((Bitmap) this.c) == null && getWidth() > 0 && getHeight() > 0) {
                    this.c = e(getWidth(), getHeight());
                    break;
                }
                break;
            case 7:
                super.onAttachedToWindow();
                ((ma2) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                fz2 fz2Var = (fz2) this.c;
                fz2Var.A.H();
                fz2Var.B.H();
                break;
            case 12:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (dz) this.b);
                break;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).y5.H();
                break;
            case 27:
                super.onAttachedToWindow();
                ((SecretMediaViewer) this.b).h.H();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c = null;
                    break;
                }
                break;
            case 7:
                super.onDetachedFromWindow();
                ((ma2) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                fz2 fz2Var = (fz2) this.c;
                fz2Var.A.J();
                fz2Var.B.J();
                break;
            case 12:
                super.onDetachedFromWindow();
                setTag(R.id.bulletin_delegate_tag, null);
                break;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).y5.J();
                break;
            case 27:
                super.onDetachedFromWindow();
                ((SecretMediaViewer) this.b).h.J();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                if (((Bitmap) this.c) != null) {
                    canvas.save();
                    canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                    canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas.restore();
                    break;
                } else {
                    canvas.drawColor(p0c.v0(null, p0c.X5, false));
                    break;
                }
            case 11:
                ((fz2) this.b).g(canvas);
                break;
            case 22:
                b(canvas);
                n98 n98Var = (n98) this.c;
                if (n98Var.K != null && n98Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    n98Var.K.eraseColor(0);
                    n98Var.L.save();
                    n98Var.L.scale(n98Var.K.getWidth() / getMeasuredWidth(), n98Var.K.getHeight() / getMeasuredHeight());
                    b(n98Var.L);
                    n98Var.L.restore();
                    n98Var.J.d();
                    break;
                }
                break;
            case 27:
                ((SecretMediaViewer) this.b).g(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        kc1 kc1Var;
        switch (this.a) {
            case 18:
                wq5 wq5Var = (wq5) ((ko2) this.c).d;
                return wq5Var != null ? wq5Var.a(motionEvent, new g75(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 24:
                return (((ProfileActivity) this.c).u5 == 0.0f && (kc1Var = (kc1) this.b) != null && kc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        dxa dxaVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                vs0 vs0Var = (vs0) this.c;
                ws0 ws0Var = vs0Var.d;
                if (ws0Var != null) {
                    dxaVar = ((e) vs0Var).simpleActionBar;
                    ws0Var.setChromeTop(Math.max(0, dxaVar.getBottom() - vs0Var.d.x.top));
                }
                us0 us0Var = vs0Var.e;
                if (us0Var != null) {
                    us0Var.b();
                    break;
                }
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                lj6 lj6Var = (lj6) ((ko2) this.c).e;
                if (lj6Var != null) {
                    lj6Var.run();
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = vu8.E(275.0f, i6, 2);
                wy5 wy5Var = (wy5) this.c;
                FrameLayout frameLayout = wy5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), wy5Var.r.getMeasuredHeight() + E);
                int M = bm.M(139.0f) + bm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - wy5Var.e.getMeasuredWidth()) / 2;
                dy0 dy0Var = wy5Var.e;
                dy0Var.layout(measuredWidth, M, dy0Var.getMeasuredWidth() + measuredWidth, wy5Var.e.getMeasuredHeight() + M);
                yvc yvcVar = wy5Var.d;
                yvcVar.layout(0, 0, yvcVar.getMeasuredWidth(), wy5Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - wy5Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - wy5Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = wy5Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, wy5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - bm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - wy5Var.f.getMeasuredWidth()) / 2;
                TextView textView = wy5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), wy5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = bm.M(4.0f) + (bm.S1() ? 0 : bm.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 21:
                int M4 = bm.M(25.0f) + bm.M(150.0f) + vu8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = bm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = bm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = bm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).X3();
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m;
                    x8a x8aVar = secretMediaViewer.n;
                    x8aVar.layout(x8aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m)) - bm.M(10.0f);
                    in5 in5Var = secretMediaViewer.r;
                    in5Var.layout(in5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
                    tm8 tm8Var = secretMediaViewer.Z;
                    tm8Var.layout(tm8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, bm.n + i7);
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(350.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                break;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                cx2 cx2Var = (cx2) this.c;
                if (!cx2Var.L || !cx2Var.K) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
                    }
                    int M = bm.M(50.0f);
                    int M2 = cx2Var.w != 0 ? 0 : bm.M(30.0f) + M;
                    if (!cx2Var.F && !cx2Var.x) {
                        M2 += M;
                    }
                    int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M2 < paddingTop ? paddingTop - M2 : 0, TLObject.FLAG_30));
                    break;
                } else {
                    super.onMeasure(i, i2);
                    break;
                }
                break;
            case 17:
                a45 a45Var = (a45) this.c;
                ArrayList arrayList = a45Var.x2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(bm.M(14.0f));
                textPaint.setTypeface(bm.o());
                int M3 = bm.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = nu9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - bm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a45Var.w2.getLayoutParams();
                layoutParams.width = bm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - bm.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(2.0f) + ((lv8) this.c).p1, TLObject.FLAG_30));
                break;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                tm8 tm8Var = secretMediaViewer.Z;
                if (tm8Var != null) {
                    tm8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - bm.m) - (secretMediaViewer.T.getVisibility() == 0 ? secretMediaViewer.T.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.n, TLObject.FLAG_30));
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c = null;
                }
                if (i > 0 && i2 > 0) {
                    this.c = e(i, i2);
                    break;
                }
                break;
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                t75 t75Var = (t75) this.c;
                t75Var.setBounds(0, 0, i, i2);
                t75Var.c(0, bm.M(24.0f) + getPaddingBottom());
                break;
            case 22:
                n98 n98Var = (n98) this.c;
                t55 t55Var = n98Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    n98Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    n98Var.L = new Canvas(n98Var.K);
                    t55Var.b(n98Var.K);
                    t55Var.h = i;
                    t55Var.n = i2;
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x027c, code lost:
    
        if (r12 > r1) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0289, code lost:
    
        if (r0 > r1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02dc, code lost:
    
        if (r1 > r2) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02eb, code lost:
    
        if (r1 > r2) goto L141;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ed  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        DisplayMetrics displayMetrics;
        float f;
        kc1 kc1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 15:
                hp4 hp4Var = (hp4) this.c;
                cp4 cp4Var = hp4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((pr4) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    bm.h3(cp4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.r(cp4Var);
                    if (!hp4Var.h) {
                        m1b m1bVar = hp4Var.c.m;
                        if (((float) m1bVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        m1bVar.i = hp4.a(displayMetrics, f);
                        hp4Var.d.m.i = hp4.b(getResources().getDisplayMetrics(), (float) hp4Var.d.m.i);
                        hp4Var.c.h();
                        hp4Var.d.h();
                    }
                    hp4Var.n = false;
                    hp4Var.f = false;
                    hp4Var.h = false;
                }
                return onTouchEvent;
            case 24:
                return (((ProfileActivity) this.c).u5 == 0.0f && (kc1Var = (kc1) this.b) != null && kc1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
            case 27:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                if (secretMediaViewer.l0 == 0 && secretMediaViewer.I0 == 0) {
                    if (motionEvent.getPointerCount() == 1 && secretMediaViewer.K0.onTouchEvent(motionEvent) && secretMediaViewer.a1) {
                        secretMediaViewer.a1 = false;
                        secretMediaViewer.Z0 = false;
                        secretMediaViewer.Y0 = false;
                        secretMediaViewer.b(false);
                    } else if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                        secretMediaViewer.e1 = false;
                        x5a x5aVar = secretMediaViewer.f1;
                        if (!x5aVar.q) {
                            x5aVar.a();
                        }
                        if (!secretMediaViewer.o0) {
                            if (motionEvent.getPointerCount() == 2) {
                                secretMediaViewer.M0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                secretMediaViewer.N0 = secretMediaViewer.x0;
                                secretMediaViewer.O0 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                                secretMediaViewer.P0 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                                secretMediaViewer.Q0 = secretMediaViewer.v0;
                                secretMediaViewer.R0 = secretMediaViewer.w0;
                                secretMediaViewer.Y0 = true;
                                secretMediaViewer.Z0 = false;
                            } else if (motionEvent.getPointerCount() == 1) {
                                secretMediaViewer.S0 = motionEvent.getX();
                                float y = motionEvent.getY();
                                secretMediaViewer.T0 = y;
                                secretMediaViewer.p0 = y;
                                secretMediaViewer.o0 = false;
                                secretMediaViewer.c1 = true;
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 2) {
                        if (motionEvent.getPointerCount() == 2 && !secretMediaViewer.o0 && secretMediaViewer.Y0) {
                            secretMediaViewer.e1 = true;
                            secretMediaViewer.x0 = (((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / secretMediaViewer.M0) * secretMediaViewer.N0;
                            secretMediaViewer.v0 = nu9.x(secretMediaViewer.x0, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0;
                            float f3 = secretMediaViewer.x0;
                            secretMediaViewer.w0 = nu9.x(f3, secretMediaViewer.N0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.S0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.p0);
                            if (abs > bm.M(3.0f) || abs2 > bm.M(3.0f)) {
                                secretMediaViewer.e1 = true;
                            }
                            if (secretMediaViewer.c1 && !secretMediaViewer.o0 && secretMediaViewer.x0 == 1.0f && abs2 >= bm.M(30.0f) && abs2 / 2.0f > abs) {
                                secretMediaViewer.o0 = true;
                                secretMediaViewer.Z0 = false;
                                secretMediaViewer.p0 = motionEvent.getY();
                                if (secretMediaViewer.j0) {
                                    secretMediaViewer.n(false, true);
                                }
                            } else if (secretMediaViewer.o0) {
                                secretMediaViewer.w0 = motionEvent.getY() - secretMediaViewer.p0;
                                secretMediaViewer.e.invalidate();
                            } else if (secretMediaViewer.b1 || secretMediaViewer.I0 != 0) {
                                secretMediaViewer.b1 = false;
                                secretMediaViewer.S0 = motionEvent.getX();
                                secretMediaViewer.T0 = motionEvent.getY();
                            } else {
                                float x = secretMediaViewer.S0 - motionEvent.getX();
                                float y2 = secretMediaViewer.T0 - motionEvent.getY();
                                if (secretMediaViewer.Z0 || ((secretMediaViewer.x0 == 1.0f && Math.abs(y2) + bm.M(12.0f) < Math.abs(x)) || secretMediaViewer.x0 != 1.0f)) {
                                    if (!secretMediaViewer.Z0) {
                                        secretMediaViewer.Z0 = true;
                                        secretMediaViewer.c1 = false;
                                        x = 0.0f;
                                        y2 = 0.0f;
                                    }
                                    secretMediaViewer.S0 = motionEvent.getX();
                                    secretMediaViewer.T0 = motionEvent.getY();
                                    secretMediaViewer.o(secretMediaViewer.x0);
                                    float f4 = secretMediaViewer.v0;
                                    if (f4 < secretMediaViewer.U0 || f4 > secretMediaViewer.V0) {
                                        x /= 3.0f;
                                    }
                                    float f5 = secretMediaViewer.X0;
                                    if (f5 == 0.0f) {
                                        float f6 = secretMediaViewer.W0;
                                        if (f6 == 0.0f) {
                                            float f7 = secretMediaViewer.w0;
                                            float f8 = f7 - y2;
                                            if (f8 < f6) {
                                                secretMediaViewer.w0 = f6;
                                                f5 = f6;
                                            } else if (f8 > f5) {
                                                secretMediaViewer.w0 = f5;
                                            } else {
                                                f5 = f7;
                                                f2 = y2;
                                            }
                                            secretMediaViewer.v0 = f4 - x;
                                            if (secretMediaViewer.x0 != 1.0f) {
                                                secretMediaViewer.w0 = f5 - f2;
                                            }
                                            secretMediaViewer.e.invalidate();
                                        }
                                    }
                                    float f9 = secretMediaViewer.w0;
                                    if (f9 < secretMediaViewer.W0 || f9 > f5) {
                                        y2 /= 3.0f;
                                    }
                                    f5 = f9;
                                    f2 = y2;
                                    secretMediaViewer.v0 = f4 - x;
                                    if (secretMediaViewer.x0 != 1.0f) {
                                    }
                                    secretMediaViewer.e.invalidate();
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        if (secretMediaViewer.Y0) {
                            secretMediaViewer.b1 = true;
                            float f10 = secretMediaViewer.x0;
                            if (f10 < 1.0f) {
                                secretMediaViewer.o(1.0f);
                                secretMediaViewer.a(1.0f, 0.0f, 0.0f, true);
                            } else if (f10 > 3.0f) {
                                float x2 = nu9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = nu9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0, secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2));
                                secretMediaViewer.o(3.0f);
                                float f11 = secretMediaViewer.U0;
                                if (x2 >= f11) {
                                    f11 = secretMediaViewer.V0;
                                    break;
                                }
                                x2 = f11;
                                float f12 = secretMediaViewer.W0;
                                if (x3 >= f12) {
                                    f12 = secretMediaViewer.X0;
                                    break;
                                }
                                x3 = f12;
                                secretMediaViewer.a(3.0f, x2, x3, true);
                            } else {
                                secretMediaViewer.b(true);
                            }
                            secretMediaViewer.Y0 = false;
                        } else if (secretMediaViewer.o0) {
                            if (Math.abs(secretMediaViewer.p0 - motionEvent.getY()) > secretMediaViewer.e.getHeight() / 6.0f) {
                                secretMediaViewer.c(true, false);
                            } else {
                                secretMediaViewer.a(1.0f, 0.0f, 0.0f, false);
                            }
                            secretMediaViewer.o0 = false;
                        } else if (secretMediaViewer.Z0) {
                            float f13 = secretMediaViewer.v0;
                            float f14 = secretMediaViewer.w0;
                            secretMediaViewer.o(secretMediaViewer.x0);
                            secretMediaViewer.Z0 = false;
                            secretMediaViewer.c1 = true;
                            float f15 = secretMediaViewer.v0;
                            float f16 = secretMediaViewer.U0;
                            if (f15 >= f16) {
                                f16 = secretMediaViewer.V0;
                                break;
                            }
                            f13 = f16;
                            float f17 = secretMediaViewer.w0;
                            float f18 = secretMediaViewer.W0;
                            if (f17 >= f18) {
                                f18 = secretMediaViewer.X0;
                                break;
                            }
                            f14 = f18;
                            secretMediaViewer.a(secretMediaViewer.x0, f13, f14, false);
                        }
                    }
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof ws0) {
                    view.setOutlineProvider(new km0(this, (byte) 1));
                    view.setClipToOutline(true);
                    break;
                }
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        switch (this.a) {
            case 22:
                ((Paint) this.b).setColor(i);
                break;
            default:
                super.setBackgroundColor(i);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 15:
                super.setTranslationX(f);
                ((hp4) this.c).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 15:
                super.setTranslationY(f);
                ((hp4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k9a(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k9a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(cd2 cd2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = cd2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(u73 u73Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = u73Var;
        this.b = new dz(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(ai1 ai1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ai1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(lp0 lp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = lp0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = qa2Var;
        this.b = new ma2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = p0c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, o ? 0.04f : 0.25f);
        bm.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(Activity activity, dxc dxcVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = dxcVar;
        dxcVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        ho4.u(15.0f, 2131742727, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(wi6.M0(2131742728, null));
        addView(textView, o6f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, o6f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(ko2 ko2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = ko2Var;
        this.b = new gt2(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(n98 n98Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = n98Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(vs0 vs0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = vs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(jca jcaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = jcaVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k9a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(vg2 vg2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = vg2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(fz2 fz2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = fz2Var;
        this.b = fz2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        ho4.u(16.0f, 2131744819, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, o6f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(hf9 hf9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = hf9Var;
        this.b = new Paint(1);
    }
}
