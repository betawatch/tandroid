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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pga extends FrameLayout {
    public static final int[] d = {e38.E1, 76, e38.x2, 96, e38.V1, 76, e38.T2, e38.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(Context context, krd krdVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new cd5(8);
                this.b = krdVar;
                break;
            default:
                LinearLayout j = de9.j(context, 1);
                ip ipVar = new ip(context, false, false, false);
                this.b = ipVar;
                int i = ord.A6;
                qsd.U(ipVar, i, krdVar);
                ipVar.setTextSize(an.M(17.0f));
                ipVar.setTypeface(an.o());
                j.addView(ipVar, tzg.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                qsd.X(textView, i, krdVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, tzg.r(-2, -2, 1));
                addView(j, tzg.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int e2 = de9.e(f, 15.0f, 1);
        float f2 = i2;
        int e3 = de9.e(f2, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(e2, e3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(e2 / f, e3 / f2);
        canvas.drawColor(ord.v0(null, ord.ye, false));
        Drawable r0 = ord.r0();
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
                mk4.g(e4, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(ord.v0(null, ord.la, false));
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
        vf8 vf8Var = (vf8) this.c;
        Drawable drawable = vf8Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof zu7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            vf8Var.a.draw(canvas);
        } else {
            int max = Math.max(0, vf8Var.K);
            float max2 = Math.max(getMeasuredWidth() / vf8Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / vf8Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(vf8Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(vf8Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            vf8Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            vf8Var.a.draw(canvas);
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
        krd krdVar;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        ?? r12;
        e4a e4aVar;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = ord.U6;
                krdVar = ((e) ((zq0) this.c).d).resourceProvider;
                paint.setColor(ord.u0(i, krdVar));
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
                paint2.setColor(ord.u0(ord.U6, ((pj1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ze2 ze2Var = (ze2) this.c;
                int measuredWidth = ze2Var.getMeasuredWidth();
                int i2 = ze2Var.f;
                float x = ze2Var.getX();
                float f5 = ze2Var.e;
                gra graVar = ze2Var.d;
                graVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), graVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(ord.u0(ord.X6, ((ti2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = an.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, an.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(xr1.e(4.0f, i3, M), height, an.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                x84 x84Var = (x84) this.c;
                if (x84Var.K.y0 || x84Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, an.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e38.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (x84Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, an.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 16:
                cd5 cd5Var = (cd5) this.c;
                cd5Var.b(ord.q1(0.65f, ord.u0(ord.X5, (krd) this.b)));
                cd5Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                kj5 kj5Var = (kj5) this.c;
                bf0 bf0Var = kj5Var.N;
                TextView textView = kj5Var.O;
                float f6 = kj5Var.S;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    bf0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - d93.f.getInterpolation(f6);
                    float left = (kj5Var.T - getLeft()) * interpolation;
                    float left2 = (kj5Var.U - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((kj5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    bf0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 23:
                z19 z19Var = (z19) this.b;
                z19Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = an.P;
                rectF2.set(0.0f, an.M(2.0f), getMeasuredWidth(), an.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = z19Var.f;
                paint5.setAlpha(((w19) this.c).D1);
                canvas.drawRoundRect(rectF2, an.M(24.0f) - 1, an.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.i5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.j5, (ProfileActivity.D2(profileActivity.r) + profileActivity.r.getY()) - (profileActivity.i5 instanceof i5b ? ((i5b) r3).getTextOffsetY() : 0));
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
                i5b i5bVar = profileActivity.k5;
                if (i5bVar != null && i5bVar.getPaint().getTextSize() > f) {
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
                    xd1 xd1Var = (xd1) this.b;
                    if (f8 == f) {
                        if (xd1Var == null) {
                            xd1 xd1Var2 = new xd1(this);
                            this.b = xd1Var2;
                            xd1Var2.h = new vp8(this, (byte) 28);
                        }
                        float M3 = (1.0f - profileActivity.C5) * an.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.W != null ? profileActivity.W.getVisibilityFactor() * (an.M(f4) + textWidth + an.M(4.0f)) : f) + M3;
                        RectF rectF3 = an.P;
                        rectF3.set(x2 - an.M(4.0f), measuredHeight - an.M(14.0f), x2 + max + an.M(4.0f), measuredHeight + an.M(14.0f));
                        xd1 xd1Var3 = (xd1) this.b;
                        xd1Var3.i = r12;
                        xd1Var3.c = r12;
                        xd1Var3.a(rectF3);
                        xd1 xd1Var4 = (xd1) this.b;
                        xd1Var4.n = z;
                        int p = gr2.p(-1, 50);
                        xd1Var4.g.setColor((int) r12);
                        e4a e4aVar2 = xd1Var4.e;
                        if (e4aVar2 != null) {
                            ord.G1(e4aVar2, p, z);
                        }
                        xd1 xd1Var5 = (xd1) this.b;
                        xd1Var5.c(canvas, xd1Var5.g);
                        e4a e4aVar3 = xd1Var5.e;
                        if (e4aVar3 != null) {
                            e4aVar3.draw(canvas);
                            break;
                        }
                    } else if (xd1Var != null && (e4aVar = xd1Var.e) != null) {
                        e4aVar.setState(StateSet.NOTHING);
                        e4aVar.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                upe upeVar = (upe) this.b;
                upeVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, an.M(28.0f), an.M(28.0f), upeVar.b());
                super.dispatchDraw(canvas);
                break;
            case 26:
                Paint paint6 = (Paint) this.b;
                vl9 vl9Var = (vl9) this.c;
                krd krdVar2 = vl9Var.o0;
                byte b = vl9Var.Q0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? gr2.p(-1, 30) : gr2.f(0.7f, ord.u0(ord.z8, krdVar2), ord.u0(ord.b5, krdVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - an.O(6.0f)) / 2.0f;
                float d2 = vl9Var.d();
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
                x93 x93Var = (x93) this.c;
                if (!x93Var.k) {
                    return true;
                }
                x93Var.d();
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
                bqd m = oVar.U0.m(getContext());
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
                bw5 bw5Var = (bw5) ((jq2) this.c).c;
                return bw5Var != null ? bw5Var.a(motionEvent, new pc5(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof fe8) {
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
                if (view != ((pja) this.c).l0 || !tu5.b || !tu5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((pja) this.c).l0.getChildCount(); i++) {
                    View childAt = ((pja) this.c).l0.getChildAt(i);
                    if (childAt instanceof zia) {
                        zia ziaVar = (zia) childAt;
                        if (ziaVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (ziaVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (ziaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (ziaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((ziaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((ziaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(ziaVar.getAnimatedScale(), ziaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof uia) || (childAt instanceof tia) || (childAt instanceof via)) {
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
        ipVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(x0h.a(f, 0.0f, 1.0f) * 100.0f))), !qo6.a0, true);
        p91 p91Var = (p91) this.c;
        p91Var.c = f;
        p91Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                x93 x93Var = (x93) this.c;
                float f = x93Var.v;
                float f2 = rect.bottom;
                if (f != f2 && x93Var.w) {
                    x93Var.v = f2;
                    pga pgaVar = x93Var.c;
                    w93 w93Var = x93Var.a;
                    if (!x93Var.r) {
                        float f3 = x93Var.u;
                        int M = an.M(32.0f);
                        byte b = x93Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = an.M(24.0f);
                        }
                        float f4 = M;
                        if (w93Var.getMeasuredHeight() + f3 > (pgaVar.getMeasuredHeight() - x93Var.v) - f4) {
                            f3 = ((pgaVar.getMeasuredHeight() - x93Var.v) - w93Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        w93Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new s93(x93Var, b2)).setInterpolator(d93.f).start();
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
                ((au4) this.c).invalidate();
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
                ((jc2) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                h13 h13Var = (h13) this.c;
                h13Var.A.H();
                h13Var.B.H();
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
                ((jc2) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                h13 h13Var = (h13) this.c;
                h13Var.A.J();
                h13Var.B.J();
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
                    canvas.drawColor(ord.v0(null, ord.X5, false));
                    break;
                }
            case 11:
                ((h13) this.b).g(canvas);
                break;
            case 22:
                b(canvas);
                vf8 vf8Var = (vf8) this.c;
                if (vf8Var.N != null && vf8Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    vf8Var.N.eraseColor(0);
                    vf8Var.O.save();
                    vf8Var.O.scale(vf8Var.N.getWidth() / getMeasuredWidth(), vf8Var.N.getHeight() / getMeasuredHeight());
                    b(vf8Var.O);
                    vf8Var.O.restore();
                    vf8Var.M.d();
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
        xd1 xd1Var;
        switch (this.a) {
            case 18:
                bw5 bw5Var = (bw5) ((jq2) this.c).d;
                return bw5Var != null ? bw5Var.a(motionEvent, new pc5(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 24:
                return (((ProfileActivity) this.c).C5 == 0.0f && (xd1Var = (xd1) this.b) != null && xd1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n4b n4bVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                iu0 iu0Var = (iu0) this.c;
                ju0 ju0Var = iu0Var.d;
                if (ju0Var != null) {
                    n4bVar = ((e) iu0Var).simpleActionBar;
                    ju0Var.setChromeTop(Math.max(0, n4bVar.getBottom() - iu0Var.d.x.top));
                }
                hu0 hu0Var = iu0Var.e;
                if (hu0Var != null) {
                    hu0Var.b();
                    break;
                }
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                gp6 gp6Var = (gp6) ((jq2) this.c).e;
                if (gp6Var != null) {
                    gp6Var.run();
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = g19.E(275.0f, i6, 2);
                o46 o46Var = (o46) this.c;
                FrameLayout frameLayout = o46Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), o46Var.r.getMeasuredHeight() + E);
                int M = an.M(139.0f) + an.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - o46Var.e.getMeasuredWidth()) / 2;
                pz0 pz0Var = o46Var.e;
                pz0Var.layout(measuredWidth, M, pz0Var.getMeasuredWidth() + measuredWidth, o46Var.e.getMeasuredHeight() + M);
                poe poeVar = o46Var.d;
                poeVar.layout(0, 0, poeVar.getMeasuredWidth(), o46Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - o46Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - o46Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = o46Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, o46Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - an.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - o46Var.f.getMeasuredWidth()) / 2;
                TextView textView = o46Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), o46Var.f.getMeasuredWidth() + measuredWidth3, M2);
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
                int M4 = an.M(25.0f) + an.M(150.0f) + g19.E(275.0f, ((i4 - i2) / 4) * 3, 2);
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
                    aga agaVar = secretMediaViewer.n;
                    agaVar.layout(agaVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + an.m)) - an.M(10.0f);
                    ns5 ns5Var = secretMediaViewer.r;
                    ns5Var.layout(ns5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + an.m;
                    ct8 ct8Var = secretMediaViewer.c0;
                    ct8Var.layout(ct8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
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
                ez2 ez2Var = (ez2) this.c;
                if (!ez2Var.O || !ez2Var.N) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (an.q.y - a.getCurrentActionBarHeight()) - an.m;
                    }
                    int M = an.M(50.0f);
                    int M2 = ez2Var.w != 0 ? 0 : an.M(30.0f) + M;
                    if (!ez2Var.I && !ez2Var.x) {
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
                x85 x85Var = (x85) this.c;
                ArrayList arrayList = x85Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(an.M(14.0f));
                textPaint.setTypeface(an.o());
                int M3 = an.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = de9.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - an.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x85Var.z2.getLayoutParams();
                layoutParams.width = an.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - an.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(2.0f) + ((w19) this.c).s1, TLObject.FLAG_30));
                break;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                ct8 ct8Var = secretMediaViewer.c0;
                if (ct8Var != null) {
                    ct8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - an.m) - (secretMediaViewer.W.getVisibility() == 0 ? secretMediaViewer.W.getMeasuredHeight() : 0), TLObject.FLAG_30));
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
                cd5 cd5Var = (cd5) this.c;
                cd5Var.setBounds(0, 0, i, i2);
                cd5Var.c(0, an.M(24.0f) + getPaddingBottom());
                break;
            case 22:
                vf8 vf8Var = (vf8) this.c;
                ab5 ab5Var = vf8Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    vf8Var.N = Bitmap.createBitmap(54, de9.e(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    vf8Var.O = new Canvas(vf8Var.N);
                    ab5Var.b(vf8Var.N);
                    ab5Var.h = i;
                    ab5Var.n = i2;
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
        xd1 xd1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 15:
                au4 au4Var = (au4) this.c;
                vt4 vt4Var = au4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((hk3) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    an.i3(vt4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    an.r(vt4Var);
                    if (!au4Var.h) {
                        a9b a9bVar = au4Var.c.m;
                        if (((float) a9bVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        a9bVar.i = au4.a(displayMetrics, f);
                        au4Var.d.m.i = au4.b(getResources().getDisplayMetrics(), (float) au4Var.d.m.i);
                        au4Var.c.h();
                        au4Var.d.h();
                    }
                    au4Var.n = false;
                    au4Var.f = false;
                    au4Var.h = false;
                }
                return onTouchEvent;
            case 24:
                return (((ProfileActivity) this.c).C5 == 0.0f && (xd1Var = (xd1) this.b) != null && xd1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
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
                        zca zcaVar = secretMediaViewer.i1;
                        if (!zcaVar.q) {
                            zcaVar.a();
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
                            secretMediaViewer.y0 = ayb.x(secretMediaViewer.A0, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0;
                            float f3 = secretMediaViewer.A0;
                            secretMediaViewer.z0 = ayb.x(f3, secretMediaViewer.Q0, height2, height);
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
                                float x2 = ayb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = ayb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0, secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2));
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
                ((au4) this.c).invalidate();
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
                ((au4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pga(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pga(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(ze2 ze2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ze2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(x93 x93Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = x93Var;
        this.b = new i00(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(pj1 pj1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = pj1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(zq0 zq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = zq0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(nc2 nc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = nc2Var;
        this.b = new jc2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = ord.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, o ? 0.04f : 0.25f);
        an.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(Activity activity, upe upeVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = upeVar;
        upeVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        kl4.u(15.0f, 2131742699, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(an.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(qo6.M0(2131742700, null));
        addView(textView, tzg.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, tzg.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(jq2 jq2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = jq2Var;
        this.b = new iv2(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(vf8 vf8Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = vf8Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(iu0 iu0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = iu0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(pja pjaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = pjaVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pga(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(ti2 ti2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = ti2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(h13 h13Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = h13Var;
        this.b = h13Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        kl4.u(16.0f, 2131744791, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, tzg.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(vl9 vl9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = vl9Var;
        this.b = new Paint(1);
    }
}
