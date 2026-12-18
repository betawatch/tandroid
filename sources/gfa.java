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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gfa extends FrameLayout {
    public static final int[] d = {v18.E1, 76, v18.x2, 96, v18.V1, 76, v18.T2, v18.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(Context context, f6c f6cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new zb5(8);
                this.b = f6cVar;
                break;
            default:
                LinearLayout k = le9.k(context, 1);
                ko koVar = new ko(context, false, false, false);
                this.b = koVar;
                int i = j6c.A6;
                m7c.U(koVar, i, f6cVar);
                koVar.setTextSize(cm.M(17.0f));
                koVar.setTypeface(cm.o());
                k.addView(koVar, zdf.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                m7c.X(textView, i, f6cVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                k.addView(textView, zdf.r(-2, -2, 1));
                addView(k, zdf.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int f2 = le9.f(f, 15.0f, 1);
        float f3 = i2;
        int f4 = le9.f(f3, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(f2, f4, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(f2 / f, f4 / f3);
        canvas.drawColor(j6c.v0(null, j6c.ye, false));
        Drawable q0 = j6c.q0();
        if (q0 != null) {
            try {
                if (!(q0 instanceof BitmapDrawable) || ((BitmapDrawable) q0).getTileModeX() == Shader.TileMode.REPEAT || q0.getIntrinsicWidth() <= 0 || q0.getIntrinsicHeight() <= 0) {
                    q0.setBounds(0, 0, i, i2);
                } else {
                    float max = Math.max(f / q0.getIntrinsicWidth(), f3 / q0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(q0.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(q0.getIntrinsicHeight() * max);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    q0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                }
                q0.draw(canvas);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(j6c.v0(null, j6c.la, false));
        RectF rectF = new RectF();
        float M = cm.M(16.0f);
        float M2 = (i2 - cm.n) - cm.M(64.0f);
        float M3 = cm.M(56.0f) + cm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = cm.M(d[i5]);
            rectF.set(cm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + cm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + cm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        me8 me8Var = (me8) this.c;
        Drawable drawable = me8Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof rt7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            me8Var.a.draw(canvas);
        } else {
            int max = Math.max(0, me8Var.K);
            float max2 = Math.max(getMeasuredWidth() / me8Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / me8Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(me8Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(me8Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            me8Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            me8Var.a.draw(canvas);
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
        f6c f6cVar;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r12;
        w2a w2aVar;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = j6c.U6;
                f6cVar = ((e) ((dq0) this.c).d).resourceProvider;
                paint.setColor(j6c.u0(i, f6cVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 4:
                nt0 nt0Var = (nt0) this.c;
                if (nt0Var.s != null && nt0Var.w) {
                    canvas.drawColor(Color.argb((int) (nt0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(j6c.u0(j6c.U6, ((xi1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ge2 ge2Var = (ge2) this.c;
                int measuredWidth = ge2Var.getMeasuredWidth();
                int i2 = ge2Var.f;
                float x = ge2Var.getX();
                float f4 = ge2Var.e;
                xpa xpaVar = ge2Var.d;
                xpaVar.c(measuredWidth, i2, x, f4);
                canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), xpaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(j6c.u0(j6c.X6, ((yh2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = cm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, cm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(fr1.e(4.0f, i3, M), height, cm.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                w74 w74Var = (w74) this.c;
                if (w74Var.K.y0 || w74Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, cm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v18.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (w74Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, cm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 16:
                zb5 zb5Var = (zb5) this.c;
                zb5Var.b(j6c.p1(0.65f, j6c.u0(j6c.X5, (f6c) this.b)));
                zb5Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                mi5 mi5Var = (mi5) this.c;
                de0 de0Var = mi5Var.N;
                TextView textView = mi5Var.O;
                float f5 = mi5Var.S;
                if (f5 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    de0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - i83.f.getInterpolation(f5);
                    float left = (mi5Var.T - getLeft()) * interpolation;
                    float left2 = (mi5Var.U - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((mi5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    de0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 23:
                p09 p09Var = (p09) this.b;
                p09Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = cm.P;
                rectF2.set(0.0f, cm.M(2.0f), getMeasuredWidth(), cm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = p09Var.f;
                paint5.setAlpha(((m09) this.c).D1);
                canvas.drawRoundRect(rectF2, cm.M(24.0f) - 1, cm.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.d5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.e5, profileActivity.r.getY());
                    f = 0.0f;
                    f2 = 28.0f;
                    r12 = 0;
                    z = true;
                    f3 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.d5.getMeasuredWidth(), profileActivity.d5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * 255.0f), 31);
                    profileActivity.d5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    z = true;
                    f = 0.0f;
                    f2 = 28.0f;
                    f3 = 24.0f;
                    r12 = 0;
                }
                if (profileActivity.y5 && profileActivity.T6 != f && profileActivity.w5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = cm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (cm.M(f2) - profileActivity.x5)) - M2) - profileActivity.C2();
                    profileActivity.A5.h0(x2, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.A5.setAlpha(profileActivity.T6);
                    canvas.save();
                    float f6 = profileActivity.T6;
                    canvas.scale(f6, f6, profileActivity.A5.q(), profileActivity.A5.r());
                    profileActivity.A5.g(canvas);
                    canvas.restore();
                    float f7 = profileActivity.w5;
                    ed1 ed1Var = (ed1) this.b;
                    if (f7 == f) {
                        if (ed1Var == null) {
                            ed1 ed1Var2 = new ed1(this);
                            this.b = ed1Var2;
                            ed1Var2.h = new pr8(this, (byte) 23);
                        }
                        float M3 = (1.0f - profileActivity.w5) * cm.M(f2);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.W != null ? profileActivity.W.getVisibilityFactor() * (cm.M(f3) + textWidth + cm.M(4.0f)) : f) + M3;
                        RectF rectF3 = cm.P;
                        rectF3.set(x2 - cm.M(4.0f), measuredHeight - cm.M(14.0f), x2 + max + cm.M(4.0f), measuredHeight + cm.M(14.0f));
                        ed1 ed1Var3 = (ed1) this.b;
                        ed1Var3.i = r12;
                        ed1Var3.c = r12;
                        ed1Var3.a(rectF3);
                        ed1 ed1Var4 = (ed1) this.b;
                        ed1Var4.n = z;
                        int o = lq2.o(-1, 50);
                        ed1Var4.g.setColor((int) r12);
                        w2a w2aVar2 = ed1Var4.e;
                        if (w2aVar2 != null) {
                            j6c.F1(w2aVar2, o, z);
                        }
                        ed1 ed1Var5 = (ed1) this.b;
                        ed1Var5.c(canvas, ed1Var5.g);
                        w2a w2aVar3 = ed1Var5.e;
                        if (w2aVar3 != null) {
                            w2aVar3.draw(canvas);
                            break;
                        }
                    } else if (ed1Var != null && (w2aVar = ed1Var.e) != null) {
                        w2aVar.setState(StateSet.NOTHING);
                        w2aVar.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                e4d e4dVar = (e4d) this.b;
                e4dVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, cm.M(28.0f), cm.M(28.0f), e4dVar.b());
                super.dispatchDraw(canvas);
                break;
            case 26:
                Paint paint6 = (Paint) this.b;
                hk9 hk9Var = (hk9) this.c;
                f6c f6cVar2 = hk9Var.o0;
                byte b = hk9Var.Q0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? lq2.o(-1, 30) : lq2.f(0.7f, j6c.u0(j6c.z8, f6cVar2), j6c.u0(j6c.b5, f6cVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - cm.O(6.0f)) / 2.0f;
                float d2 = hk9Var.d();
                RectF rectF5 = cm.P;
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
                c93 c93Var = (c93) this.c;
                if (!c93Var.k) {
                    return true;
                }
                c93Var.d();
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
                v4c m = oVar.U0.m(getContext());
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
                dv5 dv5Var = (dv5) ((pp2) this.c).c;
                return dv5Var != null ? dv5Var.a(motionEvent, new mb5(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof vc8) {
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
                if (view != ((iia) this.c).l0 || !vt5.b || !vt5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((iia) this.c).l0.getChildCount(); i++) {
                    View childAt = ((iia) this.c).l0.getChildAt(i);
                    if (childAt instanceof rha) {
                        rha rhaVar = (rha) childAt;
                        if (rhaVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (rhaVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (rhaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (rhaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((rhaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((rhaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(rhaVar.getAnimatedScale(), rhaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof mha) || (childAt instanceof lha) || (childAt instanceof nha)) {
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
        ko koVar = (ko) this.b;
        koVar.a();
        koVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(dff.a(f, 0.0f, 1.0f) * 100.0f))), !on6.a0, true);
        v81 v81Var = (v81) this.c;
        v81Var.c = f;
        v81Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                c93 c93Var = (c93) this.c;
                float f = c93Var.v;
                float f2 = rect.bottom;
                if (f != f2 && c93Var.w) {
                    c93Var.v = f2;
                    gfa gfaVar = c93Var.c;
                    b93 b93Var = c93Var.a;
                    if (!c93Var.r) {
                        float f3 = c93Var.u;
                        int M = cm.M(32.0f);
                        byte b = c93Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = cm.M(24.0f);
                        }
                        float f4 = M;
                        if (b93Var.getMeasuredHeight() + f3 > (gfaVar.getMeasuredHeight() - c93Var.v) - f4) {
                            f3 = ((gfaVar.getMeasuredHeight() - c93Var.v) - b93Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        b93Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new x83(c93Var, b2)).setInterpolator(i83.f).start();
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
                ((bt4) this.c).invalidate();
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
                ((qb2) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                n03 n03Var = (n03) this.c;
                n03Var.A.H();
                n03Var.B.H();
                break;
            case 12:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (iz) this.b);
                break;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).A5.H();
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
                ((qb2) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                n03 n03Var = (n03) this.c;
                n03Var.A.J();
                n03Var.B.J();
                break;
            case 12:
                super.onDetachedFromWindow();
                setTag(R.id.bulletin_delegate_tag, null);
                break;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).A5.J();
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
                    canvas.drawColor(j6c.v0(null, j6c.X5, false));
                    break;
                }
            case 11:
                ((n03) this.b).g(canvas);
                break;
            case 22:
                b(canvas);
                me8 me8Var = (me8) this.c;
                if (me8Var.N != null && me8Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    me8Var.N.eraseColor(0);
                    me8Var.O.save();
                    me8Var.O.scale(me8Var.N.getWidth() / getMeasuredWidth(), me8Var.N.getHeight() / getMeasuredHeight());
                    b(me8Var.O);
                    me8Var.O.restore();
                    me8Var.M.d();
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
        ed1 ed1Var;
        switch (this.a) {
            case 18:
                dv5 dv5Var = (dv5) ((pp2) this.c).d;
                return dv5Var != null ? dv5Var.a(motionEvent, new mb5(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 24:
                return (((ProfileActivity) this.c).w5 == 0.0f && (ed1Var = (ed1) this.b) != null && ed1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z2b z2bVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                nt0 nt0Var = (nt0) this.c;
                ot0 ot0Var = nt0Var.d;
                if (ot0Var != null) {
                    z2bVar = ((e) nt0Var).simpleActionBar;
                    ot0Var.setChromeTop(Math.max(0, z2bVar.getBottom() - nt0Var.d.x.top));
                }
                mt0 mt0Var = nt0Var.e;
                if (mt0Var != null) {
                    mt0Var.b();
                    break;
                }
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                eo6 eo6Var = (eo6) ((pp2) this.c).e;
                if (eo6Var != null) {
                    eo6Var.run();
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = wz8.E(275.0f, i6, 2);
                o36 o36Var = (o36) this.c;
                FrameLayout frameLayout = o36Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), o36Var.r.getMeasuredHeight() + E);
                int M = cm.M(139.0f) + cm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - o36Var.e.getMeasuredWidth()) / 2;
                vy0 vy0Var = o36Var.e;
                vy0Var.layout(measuredWidth, M, vy0Var.getMeasuredWidth() + measuredWidth, o36Var.e.getMeasuredHeight() + M);
                z2d z2dVar = o36Var.d;
                z2dVar.layout(0, 0, z2dVar.getMeasuredWidth(), o36Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - o36Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - o36Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = o36Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, o36Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - cm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - o36Var.f.getMeasuredWidth()) / 2;
                TextView textView = o36Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), o36Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = cm.M(4.0f) + (cm.R1() ? 0 : cm.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 21:
                int M4 = cm.M(25.0f) + cm.M(150.0f) + wz8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = cm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = cm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = cm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).c4();
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + cm.m;
                    sea seaVar = secretMediaViewer.n;
                    seaVar.layout(seaVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + cm.m)) - cm.M(10.0f);
                    pr5 pr5Var = secretMediaViewer.r;
                    pr5Var.layout(pr5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cm.m;
                    tr8 tr8Var = secretMediaViewer.c0;
                    tr8Var.layout(tr8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, cm.n + i7);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(350.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
                break;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                jy2 jy2Var = (jy2) this.c;
                if (!jy2Var.O || !jy2Var.N) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (cm.q.y - a.getCurrentActionBarHeight()) - cm.m;
                    }
                    int M = cm.M(50.0f);
                    int M2 = jy2Var.w != 0 ? 0 : cm.M(30.0f) + M;
                    if (!jy2Var.I && !jy2Var.x) {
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
                u75 u75Var = (u75) this.c;
                ArrayList arrayList = u75Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(cm.M(14.0f));
                textPaint.setTypeface(cm.o());
                int M3 = cm.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = le9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - cm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u75Var.z2.getLayoutParams();
                layoutParams.width = cm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - cm.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(2.0f) + ((m09) this.c).s1, TLObject.FLAG_30));
                break;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                tr8 tr8Var = secretMediaViewer.c0;
                if (tr8Var != null) {
                    tr8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - cm.m) - (secretMediaViewer.W.getVisibility() == 0 ? secretMediaViewer.W.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.n, TLObject.FLAG_30));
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
                zb5 zb5Var = (zb5) this.c;
                zb5Var.setBounds(0, 0, i, i2);
                zb5Var.c(0, cm.M(24.0f) + getPaddingBottom());
                break;
            case 22:
                me8 me8Var = (me8) this.c;
                x95 x95Var = me8Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    me8Var.N = Bitmap.createBitmap(54, le9.f(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    me8Var.O = new Canvas(me8Var.N);
                    x95Var.c(me8Var.N);
                    x95Var.h = i;
                    x95Var.n = i2;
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
        ed1 ed1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 15:
                bt4 bt4Var = (bt4) this.c;
                ws4 ws4Var = bt4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((hn4) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    cm.g3(ws4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cm.r(ws4Var);
                    if (!bt4Var.h) {
                        k7b k7bVar = bt4Var.c.m;
                        if (((float) k7bVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        k7bVar.i = bt4.a(displayMetrics, f);
                        bt4Var.d.m.i = bt4.b(getResources().getDisplayMetrics(), (float) bt4Var.d.m.i);
                        bt4Var.c.h();
                        bt4Var.d.h();
                    }
                    bt4Var.n = false;
                    bt4Var.f = false;
                    bt4Var.h = false;
                }
                return onTouchEvent;
            case 24:
                return (((ProfileActivity) this.c).w5 == 0.0f && (ed1Var = (ed1) this.b) != null && ed1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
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
                        tba tbaVar = secretMediaViewer.i1;
                        if (!tbaVar.q) {
                            tbaVar.a();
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
                            secretMediaViewer.y0 = cyb.x(secretMediaViewer.A0, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0;
                            float f3 = secretMediaViewer.A0;
                            secretMediaViewer.z0 = cyb.x(f3, secretMediaViewer.Q0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.V0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.s0);
                            if (abs > cm.M(3.0f) || abs2 > cm.M(3.0f)) {
                                secretMediaViewer.h1 = true;
                            }
                            if (secretMediaViewer.f1 && !secretMediaViewer.r0 && secretMediaViewer.A0 == 1.0f && abs2 >= cm.M(30.0f) && abs2 / 2.0f > abs) {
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
                                if (secretMediaViewer.c1 || ((secretMediaViewer.A0 == 1.0f && Math.abs(y2) + cm.M(12.0f) < Math.abs(x)) || secretMediaViewer.A0 != 1.0f)) {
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
                                float x2 = cyb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = cyb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0, secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2));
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
                if (view instanceof ot0) {
                    view.setOutlineProvider(new bn0(this, (byte) 1));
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
                ((bt4) this.c).invalidate();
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
                ((bt4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gfa(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gfa(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(ge2 ge2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ge2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(c93 c93Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = c93Var;
        this.b = new iz(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(xi1 xi1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = xi1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(dq0 dq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = dq0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(ub2 ub2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ub2Var;
        this.b = new qb2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = j6c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        cm.i(colorMatrix, o ? 0.04f : 0.25f);
        cm.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(Activity activity, e4d e4dVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = e4dVar;
        e4dVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        nk4.u(15.0f, 2131742772, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(cm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(on6.M0(2131742773, null));
        addView(textView, zdf.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, zdf.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(pp2 pp2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = pp2Var;
        this.b = new igc(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(me8 me8Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = me8Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(nt0 nt0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = nt0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(iia iiaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = iiaVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gfa(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(yh2 yh2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = yh2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(n03 n03Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = n03Var;
        this.b = n03Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        nk4.u(16.0f, 2131744862, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, zdf.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(hk9 hk9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = hk9Var;
        this.b = new Paint(1);
    }
}
