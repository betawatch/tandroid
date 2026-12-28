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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u6a extends FrameLayout {
    public static final int[] d = {yv7.E1, 76, yv7.x2, 96, yv7.V1, 76, yv7.T2, yv7.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(Context context, wie wieVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 17:
                super(context);
                this.c = new z85(8);
                this.b = wieVar;
                break;
            default:
                LinearLayout j = g59.j(context, 1);
                vo voVar = new vo(context, false, false, false);
                this.b = voVar;
                int i = aje.A6;
                cke.U(voVar, i, wieVar);
                voVar.setTextSize(nm.M(17.0f));
                voVar.setTypeface(nm.o());
                j.addView(voVar, nqh.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                cke.X(textView, i, wieVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, nqh.r(-2, -2, 1));
                addView(j, nqh.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int e2 = g59.e(f, 15.0f, 1);
        float f2 = i2;
        int e3 = g59.e(f2, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(e2, e3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(e2 / f, e3 / f2);
        canvas.drawColor(aje.v0(null, aje.ye, false));
        Drawable r0 = aje.r0();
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
                tg4.g(e4, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(aje.v0(null, aje.la, false));
        RectF rectF = new RectF();
        float M = nm.M(16.0f);
        float M2 = (i2 - nm.n) - nm.M(64.0f);
        float M3 = nm.M(56.0f) + nm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = nm.M(d[i5]);
            rectF.set(nm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + nm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + nm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        a88 a88Var = (a88) this.c;
        Drawable drawable = a88Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof wn7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            a88Var.a.draw(canvas);
        } else {
            int max = Math.max(0, a88Var.K);
            float max2 = Math.max(getMeasuredWidth() / a88Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / a88Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(a88Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(a88Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            a88Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            a88Var.a.draw(canvas);
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (Paint) this.b);
    }

    public final /* synthetic */ Boolean c(MotionEvent motionEvent) {
        return Boolean.valueOf(super.dispatchTouchEvent(motionEvent));
    }

    public final /* synthetic */ Boolean d(MotionEvent motionEvent) {
        return Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
    }

    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wie wieVar;
        float f;
        ProfileActivity profileActivity;
        float f2;
        float f3;
        ?? r12;
        wu9 wu9Var;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = aje.U6;
                wieVar = ((e) ((cq0) this.c).d).resourceProvider;
                paint.setColor(aje.u0(i, wieVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 4:
                kt0 kt0Var = (kt0) this.c;
                if (kt0Var.s != null && kt0Var.w) {
                    canvas.drawColor(Color.argb((int) (kt0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(aje.u0(aje.U6, ((ei1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rc2 rc2Var = (rc2) this.c;
                int measuredWidth = rc2Var.getMeasuredWidth();
                int i2 = rc2Var.f;
                float x = rc2Var.getX();
                float f4 = rc2Var.e;
                dha dhaVar = rc2Var.d;
                dhaVar.c(measuredWidth, i2, x, f4);
                canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), dhaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(aje.u0(aje.X6, ((hg2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = nm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, nm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(mq1.e(4.0f, i3, M), height, nm.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                Paint paint4 = (Paint) this.b;
                t54 t54Var = (t54) this.c;
                o34 o34Var = t54Var.F0;
                float M2 = nm.M(50.0f) * t54Var.x1.o();
                if (M2 <= getMeasuredHeight()) {
                    canvas.save();
                    if (M2 != 0.0f) {
                        canvas.clipRect(0.0f, M2, getMeasuredWidth(), getMeasuredHeight());
                    }
                    paint4.setColor(t54Var.x(aje.tf));
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), o34Var.getExpandedOffset() + nm.M(36.0f), paint4);
                    super.dispatchDraw(canvas);
                    if (o34Var.s != null) {
                        canvas.save();
                        float f5 = o34Var.g0 - o34Var.h0;
                        float f6 = o34Var.w;
                        if (f6 > 0.0f) {
                            f5 = ((o34Var.s.getX() - o34Var.getScrollX()) * o34Var.w) + ((1.0f - f6) * f5);
                        }
                        canvas.translate(f5, 0.0f);
                        o34Var.s.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 15:
                h34 h34Var = (h34) this.c;
                if (h34Var.K.y0 || h34Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint5 = new Paint();
                        this.b = paint5;
                        paint5.setShader(new LinearGradient(0.0f, 0.0f, nm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yv7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (h34Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, nm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 17:
                z85 z85Var = (z85) this.c;
                z85Var.b(aje.q1(0.65f, aje.u0(aje.X5, (wie) this.b)));
                z85Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 18:
                RectF rectF2 = (RectF) this.b;
                super.dispatchDraw(canvas);
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                e eVar = fragmentContextView.h;
                uo uoVar = fragmentContextView.m0;
                if (fragmentContextView.a0 == 4 && fragmentContextView.k0) {
                    int M3 = nm.M(24.0f) + ((int) Math.ceil(uoVar.c()));
                    if (M3 != fragmentContextView.i0) {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M3, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        fragmentContextView.g0 = linearGradient;
                        fragmentContextView.f0.setShader(linearGradient);
                        fragmentContextView.i0 = M3;
                    }
                    ne2 groupCall = fragmentContextView.n.getGroupCall();
                    if (eVar == null || groupCall == null || !groupCall.k()) {
                        f = 0.0f;
                    } else {
                        long currentTimeMillis = (groupCall.b.schedule_date * 1000) - eVar.getConnectionsManager().getCurrentTimeMillis();
                        f = currentTimeMillis >= 0 ? currentTimeMillis < 5000 ? 1.0f - (currentTimeMillis / 5000.0f) : 0.0f : 1.0f;
                        if (currentTimeMillis < 6000) {
                            invalidate();
                        }
                    }
                    fragmentContextView.h0.reset();
                    fragmentContextView.h0.postTranslate((-fragmentContextView.i0) * 0.7f * f, 0.0f);
                    fragmentContextView.g0.setLocalMatrix(fragmentContextView.h0);
                    int measuredWidth2 = (getMeasuredWidth() - M3) - nm.M(10.0f);
                    float f7 = measuredWidth2;
                    float M4 = nm.M(10.0f);
                    rectF2.set(f7, M4, measuredWidth2 + M3, nm.M(28.0f) + r4);
                    canvas.save();
                    float a = fragmentContextView.n0.a(0.1f);
                    canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
                    canvas.translate(f7, M4);
                    RectF rectF3 = nm.P;
                    rectF3.set(0.0f, 0.0f, M3, nm.M(28.0f));
                    canvas.drawRoundRect(rectF3, nm.M(16.0f), nm.M(16.0f), fragmentContextView.f0);
                    canvas.translate(nm.M(12.0f), nm.M(6.0f));
                    uoVar.setBounds(0, 0, nm.q.x, nm.M(16.0f));
                    uoVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 21:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                we5 we5Var = (we5) this.c;
                ie0 ie0Var = we5Var.N;
                TextView textView = we5Var.O;
                float f8 = we5Var.S;
                if (f8 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    ie0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - h63.f.getInterpolation(f8);
                    float left = (we5Var.T - getLeft()) * interpolation;
                    float left2 = (we5Var.U - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((we5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    ie0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 25:
                ot8 ot8Var = (ot8) this.b;
                ot8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF4 = nm.P;
                rectF4.set(0.0f, nm.M(2.0f), getMeasuredWidth(), nm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint6 = ot8Var.f;
                paint6.setAlpha(((lt8) this.c).D1);
                canvas.drawRoundRect(rectF4, nm.M(24.0f) - 1, nm.M(24.0f) - 1, paint6);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 26:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                if (profileActivity2.i5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity2.r.getX() + profileActivity2.j5, (ProfileActivity.D2(profileActivity2.r) + profileActivity2.r.getY()) - (profileActivity2.i5 instanceof hua ? ((hua) r4).getTextOffsetY() : 0));
                    f2 = 28.0f;
                    r12 = 1;
                    profileActivity = profileActivity2;
                    f3 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity2.i5.getMeasuredWidth(), profileActivity2.i5.getMeasuredHeight(), (int) ((1.0f - profileActivity2.W1) * 255.0f), 31);
                    profileActivity.i5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    profileActivity = profileActivity2;
                    f2 = 28.0f;
                    f3 = 24.0f;
                    r12 = 1;
                }
                hua huaVar = profileActivity.k5;
                if (huaVar != null && huaVar.getPaint().getTextSize() > 0.0f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.k5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.k5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.k5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.k5.getMeasuredWidth(), profileActivity.k5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * 255.0f), 31);
                    profileActivity.k5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.E5 && profileActivity.M6 != 0.0f && profileActivity.C5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M5 = nm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (nm.M(f2) - profileActivity.D5)) - M5) - profileActivity.B2();
                    profileActivity.G5.g0(x2, measuredHeight - (M5 / 2.0f), M5, M5);
                    profileActivity.G5.setAlpha(profileActivity.M6);
                    canvas.save();
                    float f9 = profileActivity.M6;
                    canvas.scale(f9, f9, profileActivity.G5.q(), profileActivity.G5.r());
                    profileActivity.G5.g(canvas);
                    canvas.restore();
                    float f10 = profileActivity.C5;
                    pc1 pc1Var = (pc1) this.b;
                    if (f10 == 0.0f) {
                        if (pc1Var == null) {
                            pc1 pc1Var2 = new pc1(this);
                            this.b = pc1Var2;
                            pc1Var2.h = new qy8(this, r12);
                        }
                        float M6 = (1.0f - profileActivity.C5) * nm.M(f2);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.W != null ? profileActivity.W.getVisibilityFactor() * (nm.M(f3) + textWidth + nm.M(4.0f)) : 0.0f) + M6;
                        RectF rectF5 = nm.P;
                        rectF5.set(x2 - nm.M(4.0f), measuredHeight - nm.M(14.0f), x2 + max + nm.M(4.0f), measuredHeight + nm.M(14.0f));
                        pc1 pc1Var3 = (pc1) this.b;
                        pc1Var3.i = false;
                        pc1Var3.c = 0;
                        pc1Var3.a(rectF5);
                        pc1 pc1Var4 = (pc1) this.b;
                        pc1Var4.n = r12;
                        int p = ro2.p(-1, 50);
                        pc1Var4.g.setColor(0);
                        wu9 wu9Var2 = pc1Var4.e;
                        if (wu9Var2 != null) {
                            aje.G1(wu9Var2, p, r12);
                        }
                        pc1 pc1Var5 = (pc1) this.b;
                        pc1Var5.c(canvas, pc1Var5.g);
                        wu9 wu9Var3 = pc1Var5.e;
                        if (wu9Var3 != null) {
                            wu9Var3.draw(canvas);
                            break;
                        }
                    } else if (pc1Var != null && (wu9Var = pc1Var.e) != null) {
                        wu9Var.setState(StateSet.NOTHING);
                        wu9Var.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 27:
                RectF rectF6 = (RectF) this.c;
                rectF6.set(0.0f, 0.0f, getWidth(), getHeight());
                jgf jgfVar = (jgf) this.b;
                jgfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF6, nm.M(28.0f), nm.M(28.0f), jgfVar.b());
                super.dispatchDraw(canvas);
                break;
            case 28:
                Paint paint7 = (Paint) this.b;
                vc9 vc9Var = (vc9) this.c;
                wie wieVar2 = vc9Var.o0;
                byte b = vc9Var.Q0;
                paint7.setColor((b == 1 || b == 2 || b == 4) ? ro2.p(-1, 30) : ro2.f(0.7f, aje.u0(aje.z8, wieVar2), aje.u0(aje.b5, wieVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth3 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth4 = (getMeasuredWidth() - nm.O(6.0f)) / 2.0f;
                float d2 = vc9Var.d();
                RectF rectF7 = nm.P;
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
                b73 b73Var = (b73) this.c;
                if (!b73Var.k) {
                    return true;
                }
                b73Var.d();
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
        o02 o02Var;
        ne2 groupCall;
        int i;
        int i2;
        switch (this.a) {
            case 1:
                l lVar = (l) this.c;
                nhe m = lVar.U0.m(getContext());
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
                            ju4 ju4Var = fragmentContextView.p0;
                            e eVar = fragmentContextView.h;
                            if (eVar != null && (o02Var = fragmentContextView.n) != null && (groupCall = o02Var.getGroupCall()) != null && groupCall.b != null) {
                                if (fragmentContextView.V0 != 0) {
                                    eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                                    fragmentContextView.V0 = 0;
                                }
                                z8e z8eVar = new z8e();
                                z8eVar.call = groupCall.h(groupCall.a);
                                a1c a1cVar = groupCall.b;
                                boolean z = !fragmentContextView.l0;
                                fragmentContextView.l0 = z;
                                a1cVar.schedule_start_subscribed = z;
                                z8eVar.subscribed = z;
                                fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(z8eVar, null);
                                if (fragmentContextView.o0) {
                                    nm.r(ju4Var);
                                    fragmentContextView.o0 = false;
                                }
                                ju4Var.run();
                                u41 b0 = u41.b0(eVar);
                                if (fragmentContextView.l0) {
                                    i = R.raw.silent_unmute;
                                    i2 = 2131748419;
                                } else {
                                    i = R.raw.silent_mute;
                                    i2 = 2131748420;
                                }
                                du2.v(null, i2, b0, i, 36);
                            }
                        }
                        fragmentContextView.n0.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        fragmentContextView.n0.c(false);
                    }
                } else {
                    l61 l61Var = fragmentContextView.n0;
                    if (l61Var != null) {
                        l61Var.c(false);
                    }
                }
                l61 l61Var2 = fragmentContextView.n0;
                return (l61Var2 != null && l61Var2.i) || super.dispatchTouchEvent(motionEvent);
            case 20:
                mq5 mq5Var = (mq5) ((un2) this.c).c;
                return mq5Var != null ? mq5Var.a(motionEvent, new m85(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof l68) {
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
        vo voVar = (vo) this.b;
        voVar.a();
        voVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(trh.a(f, 0.0f, 1.0f) * 100.0f))), !ki6.a0, true);
        k81 k81Var = (k81) this.c;
        k81Var.c = f;
        k81Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                b73 b73Var = (b73) this.c;
                float f = b73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && b73Var.w) {
                    b73Var.v = f2;
                    u6a u6aVar = b73Var.c;
                    a73 a73Var = b73Var.a;
                    if (!b73Var.r) {
                        float f3 = b73Var.u;
                        int M = nm.M(32.0f);
                        byte b = b73Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = nm.M(24.0f);
                        }
                        float f4 = M;
                        if (a73Var.getMeasuredHeight() + f3 > (u6aVar.getMeasuredHeight() - b73Var.v) - f4) {
                            f3 = ((u6aVar.getMeasuredHeight() - b73Var.v) - a73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        a73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new w63(b73Var, b2)).setInterpolator(h63.f).start();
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
                ((cq4) this.c).invalidate();
                break;
            case 17:
            default:
                super.invalidate();
                break;
            case 18:
                super.invalidate();
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                ie0 ie0Var = fragmentContextView.e0;
                if (ie0Var != null && ie0Var.getVisibility() == 0) {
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
                ((ha2) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                my2 my2Var = (my2) this.c;
                my2Var.A.H();
                my2Var.B.H();
                break;
            case 12:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (tz) this.b);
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
                ((ha2) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                my2 my2Var = (my2) this.c;
                my2Var.A.J();
                my2Var.B.J();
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
                    canvas.drawColor(aje.v0(null, aje.X5, false));
                    break;
                }
            case 11:
                ((my2) this.b).g(canvas);
                break;
            case 24:
                b(canvas);
                a88 a88Var = (a88) this.c;
                if (a88Var.N != null && a88Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    a88Var.N.eraseColor(0);
                    a88Var.O.save();
                    a88Var.O.scale(a88Var.N.getWidth() / getMeasuredWidth(), a88Var.N.getHeight() / getMeasuredHeight());
                    b(a88Var.O);
                    a88Var.O.restore();
                    a88Var.M.d();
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
        pc1 pc1Var;
        switch (this.a) {
            case 20:
                mq5 mq5Var = (mq5) ((un2) this.c).d;
                return mq5Var != null ? mq5Var.a(motionEvent, new m85(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 26:
                return (((ProfileActivity) this.c).C5 == 0.0f && (pc1Var = (pc1) this.b) != null && pc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mta mtaVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                kt0 kt0Var = (kt0) this.c;
                lt0 lt0Var = kt0Var.d;
                if (lt0Var != null) {
                    mtaVar = ((e) kt0Var).simpleActionBar;
                    lt0Var.setChromeTop(Math.max(0, mtaVar.getBottom() - kt0Var.d.x.top));
                }
                jt0 jt0Var = kt0Var.e;
                if (jt0Var != null) {
                    jt0Var.b();
                    break;
                }
                break;
            case 14:
                super.onLayout(z, i, i2, i3, i4);
                ((t54) this.c).Y();
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                aj6 aj6Var = (aj6) ((un2) this.c).e;
                if (aj6Var != null) {
                    aj6Var.run();
                    break;
                }
                break;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = vs8.E(275.0f, i6, 2);
                az5 az5Var = (az5) this.c;
                FrameLayout frameLayout = az5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), az5Var.r.getMeasuredHeight() + E);
                int M = nm.M(139.0f) + nm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - az5Var.e.getMeasuredWidth()) / 2;
                py0 py0Var = az5Var.e;
                py0Var.layout(measuredWidth, M, py0Var.getMeasuredWidth() + measuredWidth, az5Var.e.getMeasuredHeight() + M);
                dff dffVar = az5Var.d;
                dffVar.layout(0, 0, dffVar.getMeasuredWidth(), az5Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - az5Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - az5Var.n.getMeasuredWidth()) / 2;
                u8 u8Var = az5Var.n;
                u8Var.layout(measuredWidth2, measuredHeight, u8Var.getMeasuredWidth() + measuredWidth2, az5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - nm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - az5Var.f.getMeasuredWidth()) / 2;
                TextView textView = az5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), az5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = nm.M(4.0f) + (nm.S1() ? 0 : nm.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 23:
                int M4 = nm.M(25.0f) + nm.M(150.0f) + vs8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = nm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = nm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = nm.M(16.0f);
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
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + nm.m;
                    f6a f6aVar = secretMediaViewer.n;
                    f6aVar.layout(f6aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + nm.m)) - nm.M(10.0f);
                    ym5 ym5Var = secretMediaViewer.r;
                    ym5Var.layout(ym5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + nm.m;
                    sk8 sk8Var = secretMediaViewer.c0;
                    sk8Var.layout(sk8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, nm.n + i7);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(350.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
                break;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                hw2 hw2Var = (hw2) this.c;
                if (!hw2Var.O || !hw2Var.N) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (nm.q.y - a.getCurrentActionBarHeight()) - nm.m;
                    }
                    int M = nm.M(50.0f);
                    int M2 = hw2Var.w != 0 ? 0 : nm.M(30.0f) + M;
                    if (!hw2Var.I && !hw2Var.x) {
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
                w45 w45Var = (w45) this.c;
                ArrayList arrayList = w45Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(nm.M(14.0f));
                textPaint.setTypeface(nm.o());
                int M3 = nm.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = g59.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - nm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w45Var.z2.getLayoutParams();
                layoutParams.width = nm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - nm.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 25:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(2.0f) + ((lt8) this.c).s1, TLObject.FLAG_30));
                break;
            case 29:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                sk8 sk8Var = secretMediaViewer.c0;
                if (sk8Var != null) {
                    sk8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - nm.m) - (secretMediaViewer.W.getVisibility() == 0 ? secretMediaViewer.W.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.n, TLObject.FLAG_30));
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
                z85 z85Var = (z85) this.c;
                z85Var.setBounds(0, 0, i, i2);
                z85Var.c(0, nm.M(24.0f) + getPaddingBottom());
                break;
            case 24:
                a88 a88Var = (a88) this.c;
                y65 y65Var = a88Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    a88Var.N = Bitmap.createBitmap(54, g59.e(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    a88Var.O = new Canvas(a88Var.N);
                    y65Var.b(a88Var.N);
                    y65Var.h = i;
                    y65Var.n = i2;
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
        pc1 pc1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 16:
                cq4 cq4Var = (cq4) this.c;
                xp4 xp4Var = cq4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((bf3) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    nm.i3(xp4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.r(xp4Var);
                    if (!cq4Var.h) {
                        yxa yxaVar = cq4Var.c.m;
                        if (((float) yxaVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        yxaVar.i = cq4.a(displayMetrics, f);
                        cq4Var.d.m.i = cq4.b(getResources().getDisplayMetrics(), (float) cq4Var.d.m.i);
                        cq4Var.c.h();
                        cq4Var.d.h();
                    }
                    cq4Var.n = false;
                    cq4Var.f = false;
                    cq4Var.h = false;
                }
                return onTouchEvent;
            case 26:
                return (((ProfileActivity) this.c).C5 == 0.0f && (pc1Var = (pc1) this.b) != null && pc1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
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
                        h3a h3aVar = secretMediaViewer.i1;
                        if (!h3aVar.q) {
                            h3aVar.a();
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
                            secretMediaViewer.y0 = emb.x(secretMediaViewer.A0, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0;
                            float f3 = secretMediaViewer.A0;
                            secretMediaViewer.z0 = emb.x(f3, secretMediaViewer.Q0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.V0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.s0);
                            if (abs > nm.M(3.0f) || abs2 > nm.M(3.0f)) {
                                secretMediaViewer.h1 = true;
                            }
                            if (secretMediaViewer.f1 && !secretMediaViewer.r0 && secretMediaViewer.A0 == 1.0f && abs2 >= nm.M(30.0f) && abs2 / 2.0f > abs) {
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
                                if (secretMediaViewer.c1 || ((secretMediaViewer.A0 == 1.0f && Math.abs(y2) + nm.M(12.0f) < Math.abs(x)) || secretMediaViewer.A0 != 1.0f)) {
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
                                float x2 = emb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = emb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0, secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2));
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
                if (view instanceof lt0) {
                    view.setOutlineProvider(new cn0(this, (byte) 1));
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
                ((cq4) this.c).invalidate();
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
                ((cq4) this.c).invalidate();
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
    public /* synthetic */ u6a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(rc2 rc2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = rc2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(b73 b73Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = b73Var;
        this.b = new tz(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(ei1 ei1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ei1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(cq0 cq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = cq0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(la2 la2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = la2Var;
        this.b = new ha2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(Context context, byte b) {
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
                boolean o = aje.I.o();
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, o ? 0.04f : 0.25f);
                nm.h(colorMatrix, o ? -0.04f : -0.07f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(Activity activity, jgf jgfVar) {
        super(activity);
        this.a = (byte) 27;
        this.c = new RectF();
        this.b = jgfVar;
        jgfVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        rh4.u(15.0f, 2131742699, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(nm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(ki6.M0(2131742700, null));
        addView(textView, nqh.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, nqh.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = fragmentContextView;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(un2 un2Var, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = un2Var;
        this.b = new ts2(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(a88 a88Var, Context context) {
        super(context);
        this.a = (byte) 24;
        this.c = a88Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 23;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(kt0 kt0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = kt0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 29;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u6a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(hg2 hg2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = hg2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(my2 my2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = my2Var;
        this.b = my2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        rh4.u(16.0f, 2131744791, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, nqh.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(t54 t54Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.c = t54Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6a(vc9 vc9Var, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = vc9Var;
        this.b = new Paint(1);
    }
}
