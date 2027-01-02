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
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ey9 extends FrameLayout {
    public static final int[] d = {jq7.E1, 76, jq7.x2, 96, jq7.V1, 76, jq7.T2, jq7.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(Context context, ave aveVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 17:
                super(context);
                this.c = new j45(8);
                this.b = aveVar;
                break;
            default:
                LinearLayout j = s98.j(context, 1);
                xo xoVar = new xo(context, false, false, false);
                this.b = xoVar;
                int i = eve.A6;
                fwe.U(xoVar, i, aveVar);
                xoVar.setTextSize(pm.M(17.0f));
                xoVar.setTypeface(pm.o());
                j.addView(xoVar, f2i.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                fwe.X(textView, i, aveVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, f2i.r(-2, -2, 1));
                addView(j, f2i.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int f2 = dja.f(f, 15.0f, 1);
        float f3 = i2;
        int f4 = dja.f(f3, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(f2, f4, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(f2 / f, f4 / f3);
        canvas.drawColor(eve.v0(null, eve.ye, false));
        Drawable r0 = eve.r0();
        if (r0 != null) {
            try {
                if (!(r0 instanceof BitmapDrawable) || ((BitmapDrawable) r0).getTileModeX() == Shader.TileMode.REPEAT || r0.getIntrinsicWidth() <= 0 || r0.getIntrinsicHeight() <= 0) {
                    r0.setBounds(0, 0, i, i2);
                } else {
                    float max = Math.max(f / r0.getIntrinsicWidth(), f3 / r0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(r0.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(r0.getIntrinsicHeight() * max);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    r0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                }
                r0.draw(canvas);
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(eve.v0(null, eve.la, false));
        RectF rectF = new RectF();
        float M = pm.M(16.0f);
        float M2 = (i2 - pm.n) - pm.M(64.0f);
        float M3 = pm.M(56.0f) + pm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = pm.M(d[i5]);
            rectF.set(pm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + pm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + pm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        q28 q28Var = (q28) this.c;
        Drawable drawable = q28Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof gi7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            q28Var.a.draw(canvas);
        } else {
            int max = Math.max(0, q28Var.K);
            float max2 = Math.max(getMeasuredWidth() / q28Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / q28Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(q28Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(q28Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            q28Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            q28Var.a.draw(canvas);
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (Paint) this.b);
    }

    public final /* synthetic */ Boolean c(MotionEvent motionEvent) {
        return Boolean.valueOf(super.dispatchTouchEvent(motionEvent));
    }

    public final /* synthetic */ Boolean d(MotionEvent motionEvent) {
        return Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ave aveVar;
        float f;
        float f2;
        float f3;
        float f4;
        ProfileActivity profileActivity;
        km9 km9Var;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = eve.U6;
                aveVar = ((e) ((wp0) ((d83) this.c).e)).resourceProvider;
                paint.setColor(eve.u0(i, aveVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 4:
                ws0 ws0Var = (ws0) this.c;
                if (ws0Var.s != null && ws0Var.w) {
                    canvas.drawColor(Color.argb((int) (ws0Var.x * 56.0f), 0, 0, 0));
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
            case 7:
            case 10:
            case 11:
            case 12:
            case 16:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            default:
                super.dispatchDraw(canvas);
                break;
            case 6:
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(eve.u0(eve.U6, ((kh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                qa2 qa2Var = (qa2) this.c;
                int measuredWidth = qa2Var.getMeasuredWidth();
                int i2 = qa2Var.f;
                float x = qa2Var.getX();
                float f5 = qa2Var.e;
                d8a d8aVar = qa2Var.d;
                d8aVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), d8aVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(eve.u0(eve.X6, ((be2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = pm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, pm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(op1.e(4.0f, i3, M), height, pm.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                Paint paint4 = (Paint) this.b;
                d24 d24Var = (d24) this.c;
                f04 f04Var = d24Var.F0;
                float M2 = pm.M(50.0f) * d24Var.x1.x1();
                if (M2 <= getMeasuredHeight()) {
                    canvas.save();
                    if (M2 != 0.0f) {
                        canvas.clipRect(0.0f, M2, getMeasuredWidth(), getMeasuredHeight());
                    }
                    paint4.setColor(d24Var.x(eve.tf));
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), f04Var.getExpandedOffset() + pm.M(36.0f), paint4);
                    super.dispatchDraw(canvas);
                    if (f04Var.s != null) {
                        canvas.save();
                        float f6 = f04Var.g0 - f04Var.h0;
                        float f7 = f04Var.w;
                        if (f7 > 0.0f) {
                            f6 = ((f04Var.s.getX() - f04Var.getScrollX()) * f04Var.w) + ((1.0f - f7) * f6);
                        }
                        canvas.translate(f6, 0.0f);
                        f04Var.s.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 15:
                yz3 yz3Var = (yz3) this.c;
                if (yz3Var.K.y0 || yz3Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint5 = new Paint();
                        this.b = paint5;
                        paint5.setShader(new LinearGradient(0.0f, 0.0f, pm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jq7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (yz3Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, pm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 17:
                j45 j45Var = (j45) this.c;
                j45Var.b(eve.q1(0.65f, eve.u0(eve.X5, (ave) this.b)));
                j45Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 18:
                RectF rectF2 = (RectF) this.b;
                super.dispatchDraw(canvas);
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                e eVar = fragmentContextView.h;
                wo woVar = fragmentContextView.m0;
                if (fragmentContextView.a0 == 4 && fragmentContextView.k0) {
                    int M3 = pm.M(24.0f) + ((int) Math.ceil(woVar.c()));
                    if (M3 != fragmentContextView.i0) {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M3, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        fragmentContextView.g0 = linearGradient;
                        fragmentContextView.f0.setShader(linearGradient);
                        fragmentContextView.i0 = M3;
                    }
                    jc2 groupCall = fragmentContextView.n.getGroupCall();
                    if (eVar == null || groupCall == null || !groupCall.k()) {
                        f = 0.0f;
                    } else {
                        long currentTimeMillis = (groupCall.b.schedule_date * 1000) - eVar.getConnectionsManager().getCurrentTimeMillis();
                        f = currentTimeMillis < 0 ? 1.0f : currentTimeMillis < 5000 ? 1.0f - (currentTimeMillis / 5000.0f) : 0.0f;
                        if (currentTimeMillis < 6000) {
                            invalidate();
                        }
                    }
                    fragmentContextView.h0.reset();
                    fragmentContextView.h0.postTranslate((-fragmentContextView.i0) * 0.7f * f, 0.0f);
                    fragmentContextView.g0.setLocalMatrix(fragmentContextView.h0);
                    int measuredWidth2 = (getMeasuredWidth() - M3) - pm.M(10.0f);
                    float f8 = measuredWidth2;
                    float M4 = pm.M(10.0f);
                    rectF2.set(f8, M4, measuredWidth2 + M3, pm.M(28.0f) + r4);
                    canvas.save();
                    float a = fragmentContextView.n0.a(0.1f);
                    canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
                    canvas.translate(f8, M4);
                    RectF rectF3 = pm.P;
                    rectF3.set(0.0f, 0.0f, M3, pm.M(28.0f));
                    canvas.drawRoundRect(rectF3, pm.M(16.0f), pm.M(16.0f), fragmentContextView.f0);
                    canvas.translate(pm.M(12.0f), pm.M(6.0f));
                    woVar.setBounds(0, 0, pm.q.x, pm.M(16.0f));
                    woVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 21:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ha5 ha5Var = (ha5) this.c;
                ce0 ce0Var = ha5Var.N;
                TextView textView = ha5Var.O;
                float f9 = ha5Var.S;
                if (f9 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    ce0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - q33.f.getInterpolation(f9);
                    float left = (ha5Var.T - getLeft()) * interpolation;
                    float left2 = (ha5Var.U - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ha5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    ce0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 25:
                jn8 jn8Var = (jn8) this.b;
                jn8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF4 = pm.P;
                rectF4.set(0.0f, pm.M(2.0f), getMeasuredWidth(), pm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint6 = jn8Var.f;
                paint6.setAlpha(((gn8) this.c).D1);
                canvas.drawRoundRect(rectF4, pm.M(24.0f) - 1, pm.M(24.0f) - 1, paint6);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 26:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                if (profileActivity2.i5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity2.r.getX() + profileActivity2.j5, (ProfileActivity.D2(profileActivity2.r) + profileActivity2.r.getY()) - (profileActivity2.i5 instanceof nka ? ((nka) r4).getTextOffsetY() : 0));
                    f2 = 1.0f;
                    f4 = 24.0f;
                    f3 = 28.0f;
                    profileActivity = profileActivity2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity2.i5.getMeasuredWidth(), profileActivity2.i5.getMeasuredHeight(), (int) ((1.0f - profileActivity2.W1) * 255.0f), 31);
                    profileActivity.i5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    f2 = 1.0f;
                    f3 = 28.0f;
                    f4 = 24.0f;
                    profileActivity = profileActivity2;
                }
                nka nkaVar = profileActivity.k5;
                if (nkaVar != null && nkaVar.getPaint().getTextSize() > 0.0f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.k5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.k5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.k5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.k5.getMeasuredWidth(), profileActivity.k5.getMeasuredHeight(), (int) ((f2 - profileActivity.W1) * 255.0f), 31);
                    profileActivity.k5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.E5 && profileActivity.M6 != 0.0f && profileActivity.C5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M5 = pm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (pm.M(f3) - profileActivity.D5)) - M5) - profileActivity.B2();
                    profileActivity.G5.g0(x2, measuredHeight - (M5 / 2.0f), M5, M5);
                    profileActivity.G5.setAlpha(profileActivity.M6);
                    canvas.save();
                    float f10 = profileActivity.M6;
                    canvas.scale(f10, f10, profileActivity.G5.q(), profileActivity.G5.r());
                    profileActivity.G5.g(canvas);
                    canvas.restore();
                    float f11 = profileActivity.C5;
                    vb1 vb1Var = (vb1) this.b;
                    if (f11 == 0.0f) {
                        if (vb1Var == null) {
                            vb1 vb1Var2 = new vb1(this);
                            this.b = vb1Var2;
                            vb1Var2.h = new rb8(this, (byte) 29);
                        }
                        float M6 = (f2 - profileActivity.C5) * pm.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.W != null ? profileActivity.W.getVisibilityFactor() * (pm.M(f4) + textWidth + pm.M(4.0f)) : 0.0f) + M6;
                        RectF rectF5 = pm.P;
                        rectF5.set(x2 - pm.M(4.0f), measuredHeight - pm.M(14.0f), x2 + max + pm.M(4.0f), measuredHeight + pm.M(14.0f));
                        vb1 vb1Var3 = (vb1) this.b;
                        vb1Var3.i = false;
                        vb1Var3.c = 0;
                        vb1Var3.a(rectF5);
                        vb1 vb1Var4 = (vb1) this.b;
                        vb1Var4.n = true;
                        int p = im2.p(-1, 50);
                        vb1Var4.g.setColor(0);
                        km9 km9Var2 = vb1Var4.e;
                        if (km9Var2 != null) {
                            eve.G1(km9Var2, p, true);
                        }
                        vb1 vb1Var5 = (vb1) this.b;
                        vb1Var5.c(canvas, vb1Var5.g);
                        km9 km9Var3 = vb1Var5.e;
                        if (km9Var3 != null) {
                            km9Var3.draw(canvas);
                            break;
                        }
                    } else if (vb1Var != null && (km9Var = vb1Var.e) != null) {
                        km9Var.setState(StateSet.NOTHING);
                        km9Var.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 27:
                RectF rectF6 = (RectF) this.c;
                rectF6.set(0.0f, 0.0f, getWidth(), getHeight());
                isf isfVar = (isf) this.b;
                isfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF6, pm.M(28.0f), pm.M(28.0f), isfVar.b());
                super.dispatchDraw(canvas);
                break;
            case 28:
                Paint paint7 = (Paint) this.b;
                o59 o59Var = (o59) this.c;
                ave aveVar2 = o59Var.o0;
                byte b = o59Var.Q0;
                paint7.setColor((b == 1 || b == 2 || b == 4) ? im2.p(-1, 30) : im2.f(0.7f, eve.u0(eve.z8, aveVar2), eve.u0(eve.b5, aveVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth3 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth4 = (getMeasuredWidth() - pm.O(6.0f)) / 2.0f;
                float d2 = o59Var.d();
                RectF rectF7 = pm.P;
                rectF7.set(measuredWidth3 - measuredWidth4, (measuredHeight2 - measuredWidth4) - d2, measuredWidth3 + measuredWidth4, measuredHeight2 + measuredWidth4 + d2);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth3, measuredHeight2);
                canvas.drawRoundRect(rectF7, measuredWidth4, measuredWidth4, paint7);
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
                j43 j43Var = (j43) this.c;
                if (!j43Var.k) {
                    return true;
                }
                j43Var.d();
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
        yy1 yy1Var;
        jc2 groupCall;
        int i;
        int i2;
        switch (this.a) {
            case 1:
                l lVar = (l) this.c;
                pte m = lVar.U0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (lVar.U0.w() && lVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() != 0 || !lVar.U0.w() || (motionEvent.getY() >= linearLayout.getTop() && motionEvent.getY() <= linearLayout.getBottom())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (lVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 17:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                if (fragmentContextView.a0 == 4 && fragmentContextView.k0 && fragmentContextView.n0 != null) {
                    boolean contains = ((RectF) this.b).contains(motionEvent.getX(), motionEvent.getY());
                    if (motionEvent.getAction() == 0) {
                        fragmentContextView.n0.c(contains);
                    } else if (motionEvent.getAction() == 2) {
                        if (!contains) {
                            fragmentContextView.n0.c(false);
                        }
                    } else if (motionEvent.getAction() == 1) {
                        if (contains) {
                            cq4 cq4Var = fragmentContextView.p0;
                            e eVar = fragmentContextView.h;
                            if (eVar != null && (yy1Var = fragmentContextView.n) != null && (groupCall = yy1Var.getGroupCall()) != null && groupCall.b != null) {
                                if (fragmentContextView.V0 != 0) {
                                    eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                                    fragmentContextView.V0 = 0;
                                }
                                fle fleVar = new fle();
                                fleVar.call = groupCall.h(groupCall.a);
                                lwb lwbVar = groupCall.b;
                                boolean z = !fragmentContextView.l0;
                                fragmentContextView.l0 = z;
                                lwbVar.schedule_start_subscribed = z;
                                fleVar.subscribed = z;
                                fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(fleVar, null);
                                if (fragmentContextView.o0) {
                                    pm.r(cq4Var);
                                    fragmentContextView.o0 = false;
                                }
                                cq4Var.run();
                                d41 b0 = d41.b0(eVar);
                                if (fragmentContextView.l0) {
                                    i = R.raw.silent_unmute;
                                    i2 = 2131748416;
                                } else {
                                    i = R.raw.silent_mute;
                                    i2 = 2131748417;
                                }
                                sr2.u(null, i2, b0, i, 36);
                            }
                        }
                        fragmentContextView.n0.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        fragmentContextView.n0.c(false);
                    }
                } else {
                    u51 u51Var = fragmentContextView.n0;
                    if (u51Var != null) {
                        u51Var.c(false);
                    }
                }
                u51 u51Var2 = fragmentContextView.n0;
                return (u51Var2 != null && u51Var2.i) || super.dispatchTouchEvent(motionEvent);
            case 20:
                kl5 kl5Var = (kl5) ((ll2) this.c).c;
                return kl5Var != null ? kl5Var.a(motionEvent, new w35(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof d18) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 26:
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
            case 29:
                return view != ((SecretMediaViewer) this.b).x && super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void f(float f) {
        xo xoVar = (xo) this.b;
        xoVar.a();
        xoVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(s3i.a(f, 0.0f, 1.0f) * 100.0f))), !md6.a0, true);
        t71 t71Var = (t71) this.c;
        t71Var.c = f;
        t71Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                j43 j43Var = (j43) this.c;
                float f = j43Var.v;
                float f2 = rect.bottom;
                if (f != f2 && j43Var.w) {
                    j43Var.v = f2;
                    ey9 ey9Var = j43Var.c;
                    i43 i43Var = j43Var.a;
                    if (!j43Var.r) {
                        float f3 = j43Var.u;
                        int M = pm.M(32.0f);
                        byte b = j43Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = pm.M(24.0f);
                        }
                        float f4 = M;
                        if (i43Var.getMeasuredHeight() + f3 > (ey9Var.getMeasuredHeight() - j43Var.v) - f4) {
                            f3 = ((ey9Var.getMeasuredHeight() - j43Var.v) - i43Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        i43Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new f43(j43Var, b2)).setInterpolator(q33.f).start();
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
            case 16:
                super.invalidate();
                ((xl4) this.c).invalidate();
                break;
            case 17:
            default:
                super.invalidate();
                break;
            case 18:
                super.invalidate();
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                ce0 ce0Var = fragmentContextView.e0;
                if (ce0Var != null && ce0Var.getVisibility() == 0) {
                    fragmentContextView.e0.invalidate();
                    break;
                }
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
                ((k82) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                aw2 aw2Var = (aw2) this.c;
                aw2Var.A.H();
                aw2Var.B.H();
                break;
            case 12:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (oz) this.b);
                break;
            case 26:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).G5.H();
                break;
            case 29:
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
                ((k82) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                aw2 aw2Var = (aw2) this.c;
                aw2Var.A.J();
                aw2Var.B.J();
                break;
            case 12:
                super.onDetachedFromWindow();
                setTag(R.id.bulletin_delegate_tag, null);
                break;
            case 26:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).G5.J();
                break;
            case 29:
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
                    canvas.drawColor(eve.v0(null, eve.X5, false));
                    break;
                }
            case 11:
                ((aw2) this.b).g(canvas);
                break;
            case 24:
                b(canvas);
                q28 q28Var = (q28) this.c;
                if (q28Var.N != null && q28Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    q28Var.N.eraseColor(0);
                    q28Var.O.save();
                    q28Var.O.scale(q28Var.N.getWidth() / getMeasuredWidth(), q28Var.N.getHeight() / getMeasuredHeight());
                    b(q28Var.O);
                    q28Var.O.restore();
                    q28Var.M.d();
                    break;
                }
                break;
            case 29:
                ((SecretMediaViewer) this.b).g(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vb1 vb1Var;
        switch (this.a) {
            case 20:
                kl5 kl5Var = (kl5) ((ll2) this.c).d;
                return kl5Var != null ? kl5Var.a(motionEvent, new w35(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 26:
                return (((ProfileActivity) this.c).C5 == 0.0f && (vb1Var = (vb1) this.b) != null && vb1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sja sjaVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ws0 ws0Var = (ws0) this.c;
                xs0 xs0Var = ws0Var.d;
                if (xs0Var != null) {
                    sjaVar = ((e) ws0Var).simpleActionBar;
                    xs0Var.setChromeTop(Math.max(0, sjaVar.getBottom() - ws0Var.d.x.top));
                }
                vs0 vs0Var = ws0Var.e;
                if (vs0Var != null) {
                    vs0Var.b();
                    break;
                }
                break;
            case 14:
                super.onLayout(z, i, i2, i3, i4);
                ((d24) this.c).Y();
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ce6 ce6Var = (ce6) ((ll2) this.c).e;
                if (ce6Var != null) {
                    ce6Var.run();
                    break;
                }
                break;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = qm8.E(275.0f, i6, 2);
                qt5 qt5Var = (qt5) this.c;
                FrameLayout frameLayout = qt5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), qt5Var.r.getMeasuredHeight() + E);
                int M = pm.M(139.0f) + pm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - qt5Var.e.getMeasuredWidth()) / 2;
                zx0 zx0Var = qt5Var.e;
                zx0Var.layout(measuredWidth, M, zx0Var.getMeasuredWidth() + measuredWidth, qt5Var.e.getMeasuredHeight() + M);
                drf drfVar = qt5Var.d;
                drfVar.layout(0, 0, drfVar.getMeasuredWidth(), qt5Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - qt5Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - qt5Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = qt5Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, qt5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - pm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - qt5Var.f.getMeasuredWidth()) / 2;
                TextView textView = qt5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), qt5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = pm.M(4.0f) + (pm.S1() ? 0 : pm.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 23:
                int M4 = pm.M(25.0f) + pm.M(150.0f) + qm8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = pm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = pm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = pm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).h4();
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + pm.m;
                    qx9 qx9Var = secretMediaViewer.n;
                    qx9Var.layout(qx9Var.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + pm.m)) - pm.M(10.0f);
                    yh5 yh5Var = secretMediaViewer.r;
                    yh5Var.layout(yh5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + pm.m;
                    ve8 ve8Var = secretMediaViewer.c0;
                    ve8Var.layout(ve8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, pm.n + i7);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(350.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                break;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                vt2 vt2Var = (vt2) this.c;
                if (!vt2Var.O || !vt2Var.N) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (pm.q.y - a.getCurrentActionBarHeight()) - pm.m;
                    }
                    int M = pm.M(50.0f);
                    int M2 = vt2Var.w != 0 ? 0 : pm.M(30.0f) + M;
                    if (!vt2Var.I && !vt2Var.x) {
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
            case 19:
                h05 h05Var = (h05) this.c;
                ArrayList arrayList = h05Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(pm.M(14.0f));
                textPaint.setTypeface(pm.o());
                int M3 = pm.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = s98.u(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - pm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h05Var.z2.getLayoutParams();
                layoutParams.width = pm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - pm.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 25:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(2.0f) + ((gn8) this.c).s1, TLObject.FLAG_30));
                break;
            case 29:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                ve8 ve8Var = secretMediaViewer.c0;
                if (ve8Var != null) {
                    ve8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - pm.m) - (secretMediaViewer.W.getVisibility() == 0 ? secretMediaViewer.W.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.n, TLObject.FLAG_30));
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                j45 j45Var = (j45) this.c;
                j45Var.setBounds(0, 0, i, i2);
                j45Var.c(0, pm.M(24.0f) + getPaddingBottom());
                break;
            case 24:
                q28 q28Var = (q28) this.c;
                j25 j25Var = q28Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    q28Var.N = Bitmap.createBitmap(54, dja.f(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    q28Var.O = new Canvas(q28Var.N);
                    j25Var.b(q28Var.N);
                    j25Var.h = i;
                    j25Var.n = i2;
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
        vb1 vb1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 16:
                xl4 xl4Var = (xl4) this.c;
                sl4 sl4Var = xl4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((ya3) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    pm.i3(sl4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pm.r(sl4Var);
                    if (!xl4Var.h) {
                        foa foaVar = xl4Var.c.m;
                        if (((float) foaVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        foaVar.i = xl4.a(displayMetrics, f);
                        xl4Var.d.m.i = xl4.b(getResources().getDisplayMetrics(), (float) xl4Var.d.m.i);
                        xl4Var.c.h();
                        xl4Var.d.h();
                    }
                    xl4Var.n = false;
                    xl4Var.f = false;
                    xl4Var.h = false;
                }
                return onTouchEvent;
            case 26:
                return (((ProfileActivity) this.c).C5 == 0.0f && (vb1Var = (vb1) this.b) != null && vb1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
            case 29:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                if (secretMediaViewer.o0 == 0 && secretMediaViewer.L0 == 0) {
                    if (motionEvent.getPointerCount() == 1 && secretMediaViewer.N0.onTouchEvent(motionEvent) && secretMediaViewer.d1) {
                        secretMediaViewer.d1 = false;
                        secretMediaViewer.c1 = false;
                        secretMediaViewer.b1 = false;
                        secretMediaViewer.b(false);
                    } else if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                        secretMediaViewer.h1 = false;
                        wu9 wu9Var = secretMediaViewer.i1;
                        if (!wu9Var.q) {
                            wu9Var.a();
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
                            secretMediaViewer.y0 = dja.w(secretMediaViewer.A0, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0;
                            float f3 = secretMediaViewer.A0;
                            secretMediaViewer.z0 = dja.w(f3, secretMediaViewer.Q0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.V0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.s0);
                            if (abs > pm.M(3.0f) || abs2 > pm.M(3.0f)) {
                                secretMediaViewer.h1 = true;
                            }
                            if (secretMediaViewer.f1 && !secretMediaViewer.r0 && secretMediaViewer.A0 == 1.0f && abs2 >= pm.M(30.0f) && abs2 / 2.0f > abs) {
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
                                if (secretMediaViewer.c1 || ((secretMediaViewer.A0 == 1.0f && Math.abs(y2) + pm.M(12.0f) < Math.abs(x)) || secretMediaViewer.A0 != 1.0f)) {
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
                                float w = dja.w(3.0f, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                                float w2 = dja.w(3.0f, secretMediaViewer.Q0, (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0, secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2));
                                secretMediaViewer.o(3.0f);
                                float f11 = secretMediaViewer.X0;
                                if (w >= f11) {
                                    f11 = secretMediaViewer.Y0;
                                    break;
                                }
                                w = f11;
                                float f12 = secretMediaViewer.Z0;
                                if (w2 >= f12) {
                                    f12 = secretMediaViewer.a1;
                                    break;
                                }
                                w2 = f12;
                                secretMediaViewer.a(3.0f, w, w2, true);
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
                if (view instanceof xs0) {
                    view.setOutlineProvider(new tm0(this, (byte) 1));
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
            case 24:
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
            case 16:
                super.setTranslationX(f);
                ((xl4) this.c).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 16:
                super.setTranslationY(f);
                ((xl4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 18:
                return drawable == ((FragmentContextView) this.c).m0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey9(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = qa2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(j43 j43Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = j43Var;
        this.b = new oz(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(kh1 kh1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = kh1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(d83 d83Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = d83Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(m82 m82Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = m82Var;
        this.b = new k82(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                break;
            default:
                Paint paint = new Paint(2);
                this.b = paint;
                setWillNotDraw(false);
                boolean o = eve.I.o();
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, o ? 0.04f : 0.25f);
                pm.h(colorMatrix, o ? -0.04f : -0.07f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(Activity activity, isf isfVar) {
        super(activity);
        this.a = (byte) 27;
        this.c = new RectF();
        this.b = isfVar;
        isfVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        vd4.v(15.0f, 2131742600, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(pm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(md6.M0(2131742601, null));
        addView(textView, f2i.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, f2i.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = fragmentContextView;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(ll2 ll2Var, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = ll2Var;
        this.b = new iq2(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(q28 q28Var, Context context) {
        super(context);
        this.a = (byte) 24;
        this.c = q28Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 23;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(ws0 ws0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = ws0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 29;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey9(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(be2 be2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = be2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(aw2 aw2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = aw2Var;
        this.b = aw2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        vd4.v(16.0f, 2131744755, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, f2i.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(d24 d24Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.c = d24Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(o59 o59Var, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = o59Var;
        this.b = new Paint(1);
    }
}
