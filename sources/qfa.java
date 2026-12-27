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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qfa extends FrameLayout {
    public static final int[] d = {q28.E1, 76, q28.x2, 96, q28.V1, 76, q28.T2, q28.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(Context context, bqd bqdVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new bd5(8);
                this.b = bqdVar;
                break;
            default:
                LinearLayout j = dd9.j(context, 1);
                ip ipVar = new ip(context, false, false, false);
                this.b = ipVar;
                int i = fqd.A6;
                hrd.U(ipVar, i, bqdVar);
                ipVar.setTextSize(an.M(17.0f));
                ipVar.setTypeface(an.o());
                j.addView(ipVar, hyg.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                hrd.X(textView, i, bqdVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, hyg.r(-2, -2, 1));
                addView(j, hyg.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int e2 = dd9.e(f, 15.0f, 1);
        float f2 = i2;
        int e3 = dd9.e(f2, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(e2, e3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(e2 / f, e3 / f2);
        canvas.drawColor(fqd.v0(null, fqd.ye, false));
        Drawable r0 = fqd.r0();
        if (r0 != null) {
            try {
                if (!(r0 instanceof BitmapDrawable) || ((BitmapDrawable) r0).getTileModeX() == Shader.TileMode.REPEAT || r0.getIntrinsicWidth() <= 0 || r0.getIntrinsicHeight() <= 0) {
                    r0.setBounds(0, 0, i, i2);
                } else {
                    float max = Math.max(f / r0.getIntrinsicWidth(), f2 / r0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(r0.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(r0.getIntrinsicHeight() * max);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    r0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                }
                r0.draw(canvas);
            } catch (Exception e4) {
                lk4.g(e4, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(fqd.v0(null, fqd.la, false));
        RectF rectF = new RectF();
        float M = an.M(16.0f);
        float M2 = (i2 - an.n) - an.M(64.0f);
        float M3 = an.M(56.0f) + an.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = an.M(d[i5]);
            rectF.set(an.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + an.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + an.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        ve8 ve8Var = (ve8) this.c;
        Drawable drawable = ve8Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof lu7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            ve8Var.a.draw(canvas);
        } else {
            int max = Math.max(0, ve8Var.K);
            float max2 = Math.max(getMeasuredWidth() / ve8Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / ve8Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(ve8Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(ve8Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            ve8Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            ve8Var.a.draw(canvas);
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
        bqd bqdVar;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        ?? r12;
        f3a f3aVar;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = fqd.U6;
                bqdVar = ((e) ((zq0) this.c).d).resourceProvider;
                paint.setColor(fqd.u0(i, bqdVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 4:
                iu0 iu0Var = (iu0) this.c;
                if (iu0Var.s != null && iu0Var.w) {
                    canvas.drawColor(Color.argb((int) (iu0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(fqd.u0(fqd.U6, ((oj1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ye2 ye2Var = (ye2) this.c;
                int measuredWidth = ye2Var.getMeasuredWidth();
                int i2 = ye2Var.f;
                float x = ye2Var.getX();
                float f5 = ye2Var.e;
                hqa hqaVar = ye2Var.d;
                hqaVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), hqaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(fqd.u0(fqd.X6, ((si2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = an.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, an.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(wr1.e(4.0f, i3, M), height, an.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                w84 w84Var = (w84) this.c;
                if (w84Var.K.y0 || w84Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, an.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), q28.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (w84Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, an.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 16:
                bd5 bd5Var = (bd5) this.c;
                bd5Var.b(fqd.q1(0.65f, fqd.u0(fqd.X5, (bqd) this.b)));
                bd5Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ij5 ij5Var = (ij5) this.c;
                bf0 bf0Var = ij5Var.N;
                TextView textView = ij5Var.O;
                float f6 = ij5Var.S;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    bf0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - c93.f.getInterpolation(f6);
                    float left = (ij5Var.T - getLeft()) * interpolation;
                    float left2 = (ij5Var.U - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ij5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    bf0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 23:
                z09 z09Var = (z09) this.b;
                z09Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = an.P;
                rectF2.set(0.0f, an.M(2.0f), getMeasuredWidth(), an.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = z09Var.f;
                paint5.setAlpha(((w09) this.c).D1);
                canvas.drawRoundRect(rectF2, an.M(24.0f) - 1, an.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.i5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.j5, (ProfileActivity.D2(profileActivity.r) + profileActivity.r.getY()) - (profileActivity.i5 instanceof j4b ? ((j4b) r3).getTextOffsetY() : 0));
                    f3 = 28.0f;
                    r12 = 0;
                    f2 = 255.0f;
                    f = 0.0f;
                    z = true;
                    f4 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.i5.getMeasuredWidth(), profileActivity.i5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * 255.0f), 31);
                    profileActivity.i5.draw(canvas);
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
                j4b j4bVar = profileActivity.k5;
                if (j4bVar != null && j4bVar.getPaint().getTextSize() > f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.k5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.k5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.k5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.k5.getMeasuredWidth(), profileActivity.k5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * f2), 31);
                    profileActivity.k5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.E5 && profileActivity.M6 != f && profileActivity.C5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = an.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (an.M(f3) - profileActivity.D5)) - M2) - profileActivity.B2();
                    profileActivity.G5.h0(x2, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.G5.setAlpha(profileActivity.M6);
                    canvas.save();
                    float f7 = profileActivity.M6;
                    canvas.scale(f7, f7, profileActivity.G5.q(), profileActivity.G5.r());
                    profileActivity.G5.g(canvas);
                    canvas.restore();
                    float f8 = profileActivity.C5;
                    wd1 wd1Var = (wd1) this.b;
                    if (f8 == f) {
                        if (wd1Var == null) {
                            wd1 wd1Var2 = new wd1(this);
                            this.b = wd1Var2;
                            wd1Var2.h = new vo8(this, (byte) 28);
                        }
                        float M3 = (1.0f - profileActivity.C5) * an.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.W != null ? profileActivity.W.getVisibilityFactor() * (an.M(f4) + textWidth + an.M(4.0f)) : f) + M3;
                        RectF rectF3 = an.P;
                        rectF3.set(x2 - an.M(4.0f), measuredHeight - an.M(14.0f), x2 + max + an.M(4.0f), measuredHeight + an.M(14.0f));
                        wd1 wd1Var3 = (wd1) this.b;
                        wd1Var3.i = r12;
                        wd1Var3.c = r12;
                        wd1Var3.a(rectF3);
                        wd1 wd1Var4 = (wd1) this.b;
                        wd1Var4.n = z;
                        int p = fr2.p(-1, 50);
                        wd1Var4.g.setColor((int) r12);
                        f3a f3aVar2 = wd1Var4.e;
                        if (f3aVar2 != null) {
                            fqd.G1(f3aVar2, p, z);
                        }
                        wd1 wd1Var5 = (wd1) this.b;
                        wd1Var5.c(canvas, wd1Var5.g);
                        f3a f3aVar3 = wd1Var5.e;
                        if (f3aVar3 != null) {
                            f3aVar3.draw(canvas);
                            break;
                        }
                    } else if (wd1Var != null && (f3aVar = wd1Var.e) != null) {
                        f3aVar.setState(StateSet.NOTHING);
                        f3aVar.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                foe foeVar = (foe) this.b;
                foeVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, an.M(28.0f), an.M(28.0f), foeVar.b());
                super.dispatchDraw(canvas);
                break;
            case 26:
                Paint paint6 = (Paint) this.b;
                wk9 wk9Var = (wk9) this.c;
                bqd bqdVar2 = wk9Var.o0;
                byte b = wk9Var.Q0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? fr2.p(-1, 30) : fr2.f(0.7f, fqd.u0(fqd.z8, bqdVar2), fqd.u0(fqd.b5, bqdVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - an.O(6.0f)) / 2.0f;
                float d2 = wk9Var.d();
                RectF rectF5 = an.P;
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
                w93 w93Var = (w93) this.c;
                if (!w93Var.k) {
                    return true;
                }
                w93Var.d();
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
                sod m = oVar.U0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (oVar.U0.w() && oVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() != 0 || !oVar.U0.w() || (motionEvent.getY() >= linearLayout.getTop() && motionEvent.getY() <= linearLayout.getBottom())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (oVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 16:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                zv5 zv5Var = (zv5) ((iq2) this.c).c;
                return zv5Var != null ? zv5Var.a(motionEvent, new oc5(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof fd8) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                float f = profileActivity.U1;
                if (f >= 1.0f || view == profileActivity.d0 || view == profileActivity.f0 || view == profileActivity.g0) {
                    return super.drawChild(canvas, view, j);
                }
                if (f <= 0.0f) {
                    return false;
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (profileActivity.U1 * 255.0f), 31);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 27:
                return view != ((SecretMediaViewer) this.b).x && super.drawChild(canvas, view, j);
            case 28:
                if (view != ((pia) this.c).l0 || !ru5.b || !ru5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((pia) this.c).l0.getChildCount(); i++) {
                    View childAt = ((pia) this.c).l0.getChildAt(i);
                    if (childAt instanceof zha) {
                        zha zhaVar = (zha) childAt;
                        if (zhaVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (zhaVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (zhaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (zhaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((zhaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((zhaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(zhaVar.getAnimatedScale(), zhaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof uha) || (childAt instanceof tha) || (childAt instanceof vha)) {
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
        ip ipVar = (ip) this.b;
        ipVar.a();
        ipVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(lzg.a(f, 0.0f, 1.0f) * 100.0f))), !oo6.a0, true);
        o91 o91Var = (o91) this.c;
        o91Var.c = f;
        o91Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                w93 w93Var = (w93) this.c;
                float f = w93Var.v;
                float f2 = rect.bottom;
                if (f != f2 && w93Var.w) {
                    w93Var.v = f2;
                    qfa qfaVar = w93Var.c;
                    v93 v93Var = w93Var.a;
                    if (!w93Var.r) {
                        float f3 = w93Var.u;
                        int M = an.M(32.0f);
                        byte b = w93Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = an.M(24.0f);
                        }
                        float f4 = M;
                        if (v93Var.getMeasuredHeight() + f3 > (qfaVar.getMeasuredHeight() - w93Var.v) - f4) {
                            f3 = ((qfaVar.getMeasuredHeight() - w93Var.v) - v93Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        v93Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new r93(w93Var, b2)).setInterpolator(c93.f).start();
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
                ((zt4) this.c).invalidate();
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
                ((ic2) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                g13 g13Var = (g13) this.c;
                g13Var.A.H();
                g13Var.B.H();
                break;
            case 12:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (i00) this.b);
                break;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).G5.H();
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
                ((ic2) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                g13 g13Var = (g13) this.c;
                g13Var.A.J();
                g13Var.B.J();
                break;
            case 12:
                super.onDetachedFromWindow();
                setTag(R.id.bulletin_delegate_tag, null);
                break;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).G5.J();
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
                    canvas.drawColor(fqd.v0(null, fqd.X5, false));
                    break;
                }
            case 11:
                ((g13) this.b).g(canvas);
                break;
            case 22:
                b(canvas);
                ve8 ve8Var = (ve8) this.c;
                if (ve8Var.N != null && ve8Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    ve8Var.N.eraseColor(0);
                    ve8Var.O.save();
                    ve8Var.O.scale(ve8Var.N.getWidth() / getMeasuredWidth(), ve8Var.N.getHeight() / getMeasuredHeight());
                    b(ve8Var.O);
                    ve8Var.O.restore();
                    ve8Var.M.d();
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
        wd1 wd1Var;
        switch (this.a) {
            case 18:
                zv5 zv5Var = (zv5) ((iq2) this.c).d;
                return zv5Var != null ? zv5Var.a(motionEvent, new oc5(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 24:
                return (((ProfileActivity) this.c).C5 == 0.0f && (wd1Var = (wd1) this.b) != null && wd1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o3b o3bVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                iu0 iu0Var = (iu0) this.c;
                ju0 ju0Var = iu0Var.d;
                if (ju0Var != null) {
                    o3bVar = ((e) iu0Var).simpleActionBar;
                    ju0Var.setChromeTop(Math.max(0, o3bVar.getBottom() - iu0Var.d.x.top));
                }
                hu0 hu0Var = iu0Var.e;
                if (hu0Var != null) {
                    hu0Var.b();
                    break;
                }
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                ep6 ep6Var = (ep6) ((iq2) this.c).e;
                if (ep6Var != null) {
                    ep6Var.run();
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = g09.E(275.0f, i6, 2);
                m46 m46Var = (m46) this.c;
                FrameLayout frameLayout = m46Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), m46Var.r.getMeasuredHeight() + E);
                int M = an.M(139.0f) + an.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - m46Var.e.getMeasuredWidth()) / 2;
                pz0 pz0Var = m46Var.e;
                pz0Var.layout(measuredWidth, M, pz0Var.getMeasuredWidth() + measuredWidth, m46Var.e.getMeasuredHeight() + M);
                ane aneVar = m46Var.d;
                aneVar.layout(0, 0, aneVar.getMeasuredWidth(), m46Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - m46Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - m46Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = m46Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, m46Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - an.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - m46Var.f.getMeasuredWidth()) / 2;
                TextView textView = m46Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), m46Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = an.M(4.0f) + (an.S1() ? 0 : an.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 21:
                int M4 = an.M(25.0f) + an.M(150.0f) + g09.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = an.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = an.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = an.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).h4();
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + an.m;
                    bfa bfaVar = secretMediaViewer.n;
                    bfaVar.layout(bfaVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + an.m)) - an.M(10.0f);
                    ls5 ls5Var = secretMediaViewer.r;
                    ls5Var.layout(ls5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + an.m;
                    cs8 cs8Var = secretMediaViewer.c0;
                    cs8Var.layout(cs8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, an.n + i7);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(350.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                break;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                dz2 dz2Var = (dz2) this.c;
                if (!dz2Var.O || !dz2Var.N) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (an.q.y - a.getCurrentActionBarHeight()) - an.m;
                    }
                    int M = an.M(50.0f);
                    int M2 = dz2Var.w != 0 ? 0 : an.M(30.0f) + M;
                    if (!dz2Var.I && !dz2Var.x) {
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
                w85 w85Var = (w85) this.c;
                ArrayList arrayList = w85Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(an.M(14.0f));
                textPaint.setTypeface(an.o());
                int M3 = an.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = dd9.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - an.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w85Var.z2.getLayoutParams();
                layoutParams.width = an.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - an.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(2.0f) + ((w09) this.c).s1, TLObject.FLAG_30));
                break;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                cs8 cs8Var = secretMediaViewer.c0;
                if (cs8Var != null) {
                    cs8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - an.m) - (secretMediaViewer.W.getVisibility() == 0 ? secretMediaViewer.W.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.n, TLObject.FLAG_30));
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
                bd5 bd5Var = (bd5) this.c;
                bd5Var.setBounds(0, 0, i, i2);
                bd5Var.c(0, an.M(24.0f) + getPaddingBottom());
                break;
            case 22:
                ve8 ve8Var = (ve8) this.c;
                za5 za5Var = ve8Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    ve8Var.N = Bitmap.createBitmap(54, dd9.e(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    ve8Var.O = new Canvas(ve8Var.N);
                    za5Var.b(ve8Var.N);
                    za5Var.h = i;
                    za5Var.n = i2;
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
        wd1 wd1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 15:
                zt4 zt4Var = (zt4) this.c;
                ut4 ut4Var = zt4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((gk3) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    an.i3(ut4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    an.r(ut4Var);
                    if (!zt4Var.h) {
                        b8b b8bVar = zt4Var.c.m;
                        if (((float) b8bVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        b8bVar.i = zt4.a(displayMetrics, f);
                        zt4Var.d.m.i = zt4.b(getResources().getDisplayMetrics(), (float) zt4Var.d.m.i);
                        zt4Var.c.h();
                        zt4Var.d.h();
                    }
                    zt4Var.n = false;
                    zt4Var.f = false;
                    zt4Var.h = false;
                }
                return onTouchEvent;
            case 24:
                return (((ProfileActivity) this.c).C5 == 0.0f && (wd1Var = (wd1) this.b) != null && wd1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
            case 27:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                if (secretMediaViewer.o0 == 0 && secretMediaViewer.L0 == 0) {
                    if (motionEvent.getPointerCount() == 1 && secretMediaViewer.N0.onTouchEvent(motionEvent) && secretMediaViewer.d1) {
                        secretMediaViewer.d1 = false;
                        secretMediaViewer.c1 = false;
                        secretMediaViewer.b1 = false;
                        secretMediaViewer.b(false);
                    } else if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                        secretMediaViewer.h1 = false;
                        aca acaVar = secretMediaViewer.i1;
                        if (!acaVar.q) {
                            acaVar.a();
                        }
                        if (!secretMediaViewer.r0) {
                            if (motionEvent.getPointerCount() == 2) {
                                secretMediaViewer.P0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                secretMediaViewer.Q0 = secretMediaViewer.A0;
                                secretMediaViewer.R0 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                                secretMediaViewer.S0 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                                secretMediaViewer.T0 = secretMediaViewer.y0;
                                secretMediaViewer.U0 = secretMediaViewer.z0;
                                secretMediaViewer.b1 = true;
                                secretMediaViewer.c1 = false;
                            } else if (motionEvent.getPointerCount() == 1) {
                                secretMediaViewer.V0 = motionEvent.getX();
                                float y = motionEvent.getY();
                                secretMediaViewer.W0 = y;
                                secretMediaViewer.s0 = y;
                                secretMediaViewer.r0 = false;
                                secretMediaViewer.f1 = true;
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 2) {
                        if (motionEvent.getPointerCount() == 2 && !secretMediaViewer.r0 && secretMediaViewer.b1) {
                            secretMediaViewer.h1 = true;
                            secretMediaViewer.A0 = (((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / secretMediaViewer.P0) * secretMediaViewer.Q0;
                            secretMediaViewer.y0 = uwb.x(secretMediaViewer.A0, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0;
                            float f3 = secretMediaViewer.A0;
                            secretMediaViewer.z0 = uwb.x(f3, secretMediaViewer.Q0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.V0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.s0);
                            if (abs > an.M(3.0f) || abs2 > an.M(3.0f)) {
                                secretMediaViewer.h1 = true;
                            }
                            if (secretMediaViewer.f1 && !secretMediaViewer.r0 && secretMediaViewer.A0 == 1.0f && abs2 >= an.M(30.0f) && abs2 / 2.0f > abs) {
                                secretMediaViewer.r0 = true;
                                secretMediaViewer.c1 = false;
                                secretMediaViewer.s0 = motionEvent.getY();
                                if (secretMediaViewer.m0) {
                                    secretMediaViewer.n(false, true);
                                }
                            } else if (secretMediaViewer.r0) {
                                secretMediaViewer.z0 = motionEvent.getY() - secretMediaViewer.s0;
                                secretMediaViewer.e.invalidate();
                            } else if (secretMediaViewer.e1 || secretMediaViewer.L0 != 0) {
                                secretMediaViewer.e1 = false;
                                secretMediaViewer.V0 = motionEvent.getX();
                                secretMediaViewer.W0 = motionEvent.getY();
                            } else {
                                float x = secretMediaViewer.V0 - motionEvent.getX();
                                float y2 = secretMediaViewer.W0 - motionEvent.getY();
                                if (secretMediaViewer.c1 || ((secretMediaViewer.A0 == 1.0f && Math.abs(y2) + an.M(12.0f) < Math.abs(x)) || secretMediaViewer.A0 != 1.0f)) {
                                    if (!secretMediaViewer.c1) {
                                        secretMediaViewer.c1 = true;
                                        secretMediaViewer.f1 = false;
                                        x = 0.0f;
                                        y2 = 0.0f;
                                    }
                                    secretMediaViewer.V0 = motionEvent.getX();
                                    secretMediaViewer.W0 = motionEvent.getY();
                                    secretMediaViewer.o(secretMediaViewer.A0);
                                    float f4 = secretMediaViewer.y0;
                                    if (f4 < secretMediaViewer.X0 || f4 > secretMediaViewer.Y0) {
                                        x /= 3.0f;
                                    }
                                    float f5 = secretMediaViewer.a1;
                                    if (f5 == 0.0f) {
                                        float f6 = secretMediaViewer.Z0;
                                        if (f6 == 0.0f) {
                                            float f7 = secretMediaViewer.z0;
                                            float f8 = f7 - y2;
                                            if (f8 < f6) {
                                                secretMediaViewer.z0 = f6;
                                                f5 = f6;
                                            } else if (f8 > f5) {
                                                secretMediaViewer.z0 = f5;
                                            } else {
                                                f5 = f7;
                                                f2 = y2;
                                            }
                                            secretMediaViewer.y0 = f4 - x;
                                            if (secretMediaViewer.A0 != 1.0f) {
                                                secretMediaViewer.z0 = f5 - f2;
                                            }
                                            secretMediaViewer.e.invalidate();
                                        }
                                    }
                                    float f9 = secretMediaViewer.z0;
                                    if (f9 < secretMediaViewer.Z0 || f9 > f5) {
                                        y2 /= 3.0f;
                                    }
                                    f5 = f9;
                                    f2 = y2;
                                    secretMediaViewer.y0 = f4 - x;
                                    if (secretMediaViewer.A0 != 1.0f) {
                                    }
                                    secretMediaViewer.e.invalidate();
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        if (secretMediaViewer.b1) {
                            secretMediaViewer.e1 = true;
                            float f10 = secretMediaViewer.A0;
                            if (f10 < 1.0f) {
                                secretMediaViewer.o(1.0f);
                                secretMediaViewer.a(1.0f, 0.0f, 0.0f, true);
                            } else if (f10 > 3.0f) {
                                float x2 = uwb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = uwb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0, secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2));
                                secretMediaViewer.o(3.0f);
                                float f11 = secretMediaViewer.X0;
                                if (x2 >= f11) {
                                    f11 = secretMediaViewer.Y0;
                                    break;
                                }
                                x2 = f11;
                                float f12 = secretMediaViewer.Z0;
                                if (x3 >= f12) {
                                    f12 = secretMediaViewer.a1;
                                    break;
                                }
                                x3 = f12;
                                secretMediaViewer.a(3.0f, x2, x3, true);
                            } else {
                                secretMediaViewer.b(true);
                            }
                            secretMediaViewer.b1 = false;
                        } else if (secretMediaViewer.r0) {
                            if (Math.abs(secretMediaViewer.s0 - motionEvent.getY()) > secretMediaViewer.e.getHeight() / 6.0f) {
                                secretMediaViewer.c(true, false);
                            } else {
                                secretMediaViewer.a(1.0f, 0.0f, 0.0f, false);
                            }
                            secretMediaViewer.r0 = false;
                        } else if (secretMediaViewer.c1) {
                            float f13 = secretMediaViewer.y0;
                            float f14 = secretMediaViewer.z0;
                            secretMediaViewer.o(secretMediaViewer.A0);
                            secretMediaViewer.c1 = false;
                            secretMediaViewer.f1 = true;
                            float f15 = secretMediaViewer.y0;
                            float f16 = secretMediaViewer.X0;
                            if (f15 >= f16) {
                                f16 = secretMediaViewer.Y0;
                                break;
                            }
                            f13 = f16;
                            float f17 = secretMediaViewer.z0;
                            float f18 = secretMediaViewer.Z0;
                            if (f17 >= f18) {
                                f18 = secretMediaViewer.a1;
                                break;
                            }
                            f14 = f18;
                            secretMediaViewer.a(secretMediaViewer.A0, f13, f14, false);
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
                if (view instanceof ju0) {
                    view.setOutlineProvider(new yn0(this, (byte) 1));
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
                ((zt4) this.c).invalidate();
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
                ((zt4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qfa(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qfa(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(ye2 ye2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ye2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(w93 w93Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = w93Var;
        this.b = new i00(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(oj1 oj1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = oj1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(zq0 zq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = zq0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(mc2 mc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = mc2Var;
        this.b = new ic2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = fqd.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, o ? 0.04f : 0.25f);
        an.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(Activity activity, foe foeVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = foeVar;
        foeVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        jl4.u(15.0f, 2131742699, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(an.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(oo6.M0(2131742700, null));
        addView(textView, hyg.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, hyg.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(iq2 iq2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = iq2Var;
        this.b = new hv2(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(ve8 ve8Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = ve8Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(iu0 iu0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = iu0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(pia piaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = piaVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qfa(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(si2 si2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = si2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(g13 g13Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = g13Var;
        this.b = g13Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        jl4.u(16.0f, 2131744791, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, hyg.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfa(wk9 wk9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = wk9Var;
        this.b = new Paint(1);
    }
}
