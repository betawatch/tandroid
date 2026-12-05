// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.StaticLayout;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fu extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(Context context, hvb hvbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new g55(8);
                this.b = hvbVar;
                break;
            default:
                LinearLayout i = io9.i(context, 1);
                vn vnVar = new vn(context, false, false, false);
                this.b = vnVar;
                int i2 = lvb.G6;
                jwb.U(vnVar, i2, hvbVar);
                vnVar.setTextSize(pl.M(17.0f));
                vnVar.setTypeface(pl.o());
                i.addView(vnVar, j0f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                jwb.X(textView, i2, hvbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                i.addView(textView, j0f.r(-2, -2, 1));
                addView(i, j0f.e(-2, -2, 17));
                break;
        }
    }

    public final void b(Canvas canvas) {
        n58 n58Var = (n58) this.c;
        Drawable drawable = n58Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof yl7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            n58Var.a.draw(canvas);
        } else {
            int max = Math.max(0, n58Var.H);
            float max2 = Math.max(getMeasuredWidth() / n58Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / n58Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(n58Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(n58Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            n58Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            n58Var.a.draw(canvas);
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
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hvb hvbVar;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        fg0 fg0Var;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = lvb.a7;
                hvbVar = ((e) ((cp0) this.c).d).resourceProvider;
                paint.setColor(lvb.v0(i, hvbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 3:
                ps0 ps0Var = (ps0) this.c;
                if (ps0Var.s != null && ps0Var.w) {
                    canvas.drawColor(Color.argb((int) (ps0Var.x * 56.0f), 0, 0, 0));
                }
                super.dispatchDraw(canvas);
                break;
            case 4:
            case 6:
            case 9:
            case 10:
            case 11:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            default:
                super.dispatchDraw(canvas);
                break;
            case 5:
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(lvb.v0(lvb.a7, ((sh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                qc2 qc2Var = (qc2) this.c;
                int measuredWidth = qc2Var.getMeasuredWidth();
                int i2 = qc2Var.e;
                float x = qc2Var.getX();
                float f4 = qc2Var.d;
                hvb hvbVar2 = qc2Var.c;
                if (hvbVar2 != null) {
                    hvbVar2.c(x, f4, measuredWidth, i2);
                } else {
                    lvb.q(x, f4, measuredWidth, i2);
                }
                float M = pl.M(18.0f);
                float M2 = pl.M(18.0f);
                Paint e = hvbVar2 != null ? hvbVar2.e("paintChatActionBackground") : null;
                if (e == null) {
                    e = lvb.T0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, e);
                if (hvbVar2 != null ? hvbVar2.h() : lvb.b1()) {
                    float M3 = pl.M(18.0f);
                    float M4 = pl.M(18.0f);
                    Paint e2 = hvbVar2 != null ? hvbVar2.e("paintChatActionBackgroundDarken") : null;
                    if (e2 == null) {
                        e2 = lvb.T0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, e2);
                }
                super.dispatchDraw(canvas);
                break;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(lvb.v0(lvb.d7, ((eg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = pl.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, pl.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(cq1.f(4.0f, i3, M5), height, pl.O(1.35f), (Paint) this.c);
                }
                break;
            case 13:
                g44 g44Var = (g44) this.c;
                if (g44Var.H.v0 || g44Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, pl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rt7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (g44Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, pl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 15:
                g55 g55Var = (g55) this.c;
                g55Var.b(lvb.p1(0.65f, lvb.v0(lvb.d6, (hvb) this.b)));
                g55Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ib5 ib5Var = (ib5) this.c;
                hd0 hd0Var = ib5Var.K;
                TextView textView = ib5Var.L;
                float f5 = ib5Var.P;
                if (f5 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    hd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - j63.f.getInterpolation(f5);
                    float left = (ib5Var.Q - getLeft()) * interpolation;
                    float left2 = (ib5Var.R - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ib5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    hd0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 22:
                pr8 pr8Var = (pr8) this.b;
                pr8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = pl.P;
                rectF2.set(0.0f, pl.M(2.0f), getMeasuredWidth(), pl.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = pr8Var.f;
                paint5.setAlpha(((mr8) this.c).A1);
                canvas.drawRoundRect(rectF2, pl.M(24.0f) - 1, pl.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 23:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.a5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.b5, profileActivity.r.getY());
                    f = 0.0f;
                    f2 = 1.0f;
                    r13 = 0;
                    z = true;
                    f3 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.a5.getMeasuredWidth(), profileActivity.a5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                    profileActivity.a5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    z = true;
                    f = 0.0f;
                    f2 = 1.0f;
                    f3 = 24.0f;
                    r13 = 0;
                }
                if (profileActivity.v5 && profileActivity.y6 != f && profileActivity.t5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M6 = pl.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (pl.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.l2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.y6);
                    canvas.save();
                    float f6 = profileActivity.y6;
                    canvas.scale(f6, f6, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    float f7 = profileActivity.t5;
                    ac1 ac1Var = (ac1) this.b;
                    if (f7 == f) {
                        if (ac1Var == null) {
                            ac1 ac1Var2 = new ac1(this);
                            this.b = ac1Var2;
                            ac1Var2.h = new vj8(this, (byte) 16);
                        }
                        float M7 = (f2 - profileActivity.t5) * pl.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.T != null ? (pl.M(f3) + textWidth + pl.M(4.0f)) * profileActivity.T.getVisibilityFactor() : f) + M7;
                        RectF rectF3 = pl.P;
                        rectF3.set(x2 - pl.M(4.0f), measuredHeight - pl.M(14.0f), x2 + max + pl.M(4.0f), measuredHeight + pl.M(14.0f));
                        ac1 ac1Var3 = (ac1) this.b;
                        ac1Var3.i = r13;
                        ac1Var3.c = r13;
                        ac1Var3.a(rectF3);
                        ac1 ac1Var4 = (ac1) this.b;
                        ac1Var4.n = z;
                        int o = mo2.o(-1, 50);
                        ac1Var4.g.setColor((int) r13);
                        fg0 fg0Var2 = ac1Var4.e;
                        if (fg0Var2 != null) {
                            lvb.F1(fg0Var2, o, z);
                        }
                        ac1 ac1Var5 = (ac1) this.b;
                        ac1Var5.c(canvas, ac1Var5.g);
                        fg0 fg0Var3 = ac1Var5.e;
                        if (fg0Var3 != null) {
                            fg0Var3.draw(canvas);
                            break;
                        }
                    } else if (ac1Var != null && (fg0Var = ac1Var.e) != null) {
                        fg0Var.setState(StateSet.NOTHING);
                        fg0Var.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                brc brcVar = (brc) this.b;
                brcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, pl.M(28.0f), pl.M(28.0f), brcVar.b());
                super.dispatchDraw(canvas);
                break;
            case 25:
                Paint paint6 = (Paint) this.b;
                za9 za9Var = (za9) this.c;
                hvb hvbVar3 = za9Var.l0;
                byte b = za9Var.N0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? mo2.o(-1, 30) : mo2.f(0.7f, lvb.v0(lvb.F8, hvbVar3), lvb.v0(lvb.h5, hvbVar3)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - pl.O(6.0f)) / 2.0f;
                float d = za9Var.d();
                RectF rectF5 = pl.P;
                rectF5.set(measuredWidth2 - measuredWidth3, (measuredHeight2 - measuredWidth3) - d, measuredWidth2 + measuredWidth3, measuredHeight2 + measuredWidth3 + d);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth2, measuredHeight2);
                canvas.drawRoundRect(rectF5, measuredWidth3, measuredWidth3, paint6);
                canvas.restore();
                canvas.save();
                canvas.translate(0.0f, d);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 11:
                if (keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 4) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                d73 d73Var = (d73) this.c;
                if (!d73Var.k) {
                    return true;
                }
                d73Var.d();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 11:
                break;
            default:
                super.dispatchSetPressed(z);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                xtb m = oVar.R0.m(getContext());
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
            case 15:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 17:
                co5 co5Var = (co5) ((rn2) this.c).c;
                return co5Var != null ? co5Var.a(motionEvent, new t45(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                if (view instanceof x38) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 23:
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
            case 26:
                return view != ((SecretMediaViewer) this.b).x && super.drawChild(canvas, view, j);
            case 27:
                if (view != ((g8a) this.c).i0 || !um5.b || !um5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((g8a) this.c).i0.getChildCount(); i++) {
                    View childAt = ((g8a) this.c).i0.getChildAt(i);
                    if (childAt instanceof p7a) {
                        p7a p7aVar = (p7a) childAt;
                        if (p7aVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (p7aVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (p7aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (p7aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((p7aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((p7aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(p7aVar.getAnimatedScale(), p7aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof k7a) || (childAt instanceof j7a) || (childAt instanceof l7a)) {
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

    public final void e(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = (ImageView) this.b;
        if (z) {
            pl.N3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        vn vnVar = (vn) this.b;
        vnVar.a();
        vnVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(p1f.a(f, 0.0f, 1.0f) * 100.0f))), !ag6.a0, true);
        r71 r71Var = (r71) this.c;
        r71Var.c = f;
        r71Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                d73 d73Var = (d73) this.c;
                float f = d73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && d73Var.w) {
                    d73Var.v = f2;
                    fu fuVar = d73Var.c;
                    c73 c73Var = d73Var.a;
                    if (!d73Var.r) {
                        float f3 = d73Var.u;
                        int M = pl.M(32.0f);
                        byte b = d73Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = pl.M(24.0f);
                        }
                        float f4 = M;
                        if (c73Var.getMeasuredHeight() + f3 > (fuVar.getMeasuredHeight() - d73Var.v) - f4) {
                            f3 = ((fuVar.getMeasuredHeight() - d73Var.v) - c73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        c73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new y63(d73Var, b2)).setInterpolator(j63.f).start();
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
            case 14:
                super.invalidate();
                ((no4) this.c).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
                super.onAttachedToWindow();
                ((da2) this.b).c();
                break;
            case 10:
                super.onAttachedToWindow();
                oy2 oy2Var = (oy2) this.c;
                oy2Var.A.I();
                oy2Var.B.I();
                break;
            case 11:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (ty) this.b);
                break;
            case 23:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).x5.I();
                break;
            case 26:
                super.onAttachedToWindow();
                ((SecretMediaViewer) this.b).h.I();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 6:
                super.onDetachedFromWindow();
                ((da2) this.b).d();
                break;
            case 10:
                super.onDetachedFromWindow();
                oy2 oy2Var = (oy2) this.c;
                oy2Var.A.K();
                oy2Var.B.K();
                break;
            case 11:
                super.onDetachedFromWindow();
                setTag(R.id.bulletin_delegate_tag, null);
                break;
            case 23:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).x5.K();
                break;
            case 26:
                super.onDetachedFromWindow();
                ((SecretMediaViewer) this.b).h.K();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 10:
                ((oy2) this.b).g(canvas);
                break;
            case 21:
                b(canvas);
                n58 n58Var = (n58) this.c;
                if (n58Var.K != null && n58Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    n58Var.K.eraseColor(0);
                    n58Var.L.save();
                    n58Var.L.scale(n58Var.K.getWidth() / getMeasuredWidth(), n58Var.K.getHeight() / getMeasuredHeight());
                    b(n58Var.L);
                    n58Var.L.restore();
                    n58Var.J.d();
                    break;
                }
                break;
            case 26:
                ((SecretMediaViewer) this.b).g(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ac1 ac1Var;
        switch (this.a) {
            case 17:
                co5 co5Var = (co5) ((rn2) this.c).d;
                return co5Var != null ? co5Var.a(motionEvent, new t45(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 23:
                return (((ProfileActivity) this.c).t5 == 0.0f && (ac1Var = (ac1) this.b) != null && ac1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nsa nsaVar;
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ps0 ps0Var = (ps0) this.c;
                qs0 qs0Var = ps0Var.d;
                if (qs0Var != null) {
                    nsaVar = ((e) ps0Var).simpleActionBar;
                    qs0Var.setChromeTop(Math.max(0, nsaVar.getBottom() - ps0Var.d.x.top));
                }
                os0 os0Var = ps0Var.e;
                if (os0Var != null) {
                    os0Var.b();
                    break;
                }
                break;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                pg6 pg6Var = (pg6) ((rn2) this.c).e;
                if (pg6Var != null) {
                    pg6Var.run();
                    break;
                }
                break;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int D = xq8.D(275.0f, i6, 2);
                cw5 cw5Var = (cw5) this.c;
                FrameLayout frameLayout = cw5Var.r;
                frameLayout.layout(0, D, frameLayout.getMeasuredWidth(), cw5Var.r.getMeasuredHeight() + D);
                int M = pl.M(139.0f) + pl.M(150.0f) + D;
                int measuredWidth = (getMeasuredWidth() - cw5Var.e.getMeasuredWidth()) / 2;
                xx0 xx0Var = cw5Var.e;
                xx0Var.layout(measuredWidth, M, xx0Var.getMeasuredWidth() + measuredWidth, cw5Var.e.getMeasuredHeight() + M);
                vpc vpcVar = cw5Var.d;
                vpcVar.layout(0, 0, vpcVar.getMeasuredWidth(), cw5Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - cw5Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - cw5Var.n.getMeasuredWidth()) / 2;
                u8 u8Var = cw5Var.n;
                u8Var.layout(measuredWidth2, measuredHeight, u8Var.getMeasuredWidth() + measuredWidth2, cw5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - pl.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - cw5Var.f.getMeasuredWidth()) / 2;
                TextView textView = cw5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), cw5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = pl.M(4.0f) + (pl.Q1() ? 0 : pl.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 20:
                int M4 = pl.M(25.0f) + pl.M(150.0f) + xq8.D(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = pl.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = pl.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = pl.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).K3();
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + pl.m;
                    w4a w4aVar = secretMediaViewer.n;
                    w4aVar.layout(w4aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + pl.m)) - pl.M(10.0f);
                    ok5 ok5Var = secretMediaViewer.r;
                    ok5Var.layout(ok5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + pl.m;
                    si8 si8Var = secretMediaViewer.Z;
                    si8Var.layout(si8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, pl.n + i7);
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
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        StaticLayout staticLayout;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                super.onMeasure(i, xq8.E(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(350.0f), TLObject.FLAG_30));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                break;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                kw2 kw2Var = (kw2) this.c;
                if (!kw2Var.L || !kw2Var.K) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (pl.q.y - a.getCurrentActionBarHeight()) - pl.m;
                    }
                    int M = pl.M(50.0f);
                    int M2 = kw2Var.w != 0 ? 0 : pl.M(30.0f) + M;
                    if (!kw2Var.F && !kw2Var.x) {
                        M2 += M;
                    }
                    int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M2 < paddingTop ? paddingTop - M2 : 0, TLObject.FLAG_30));
                    break;
                } else {
                    super.onMeasure(i, i2);
                    break;
                }
            case 16:
                q15 q15Var = (q15) this.c;
                ArrayList arrayList = q15Var.w2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(pl.M(14.0f));
                textPaint.setTypeface(pl.o());
                int M3 = pl.M(14.0f);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    M3 = io9.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i5)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - pl.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) q15Var.v2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                break;
            case 22:
                super.onMeasure(i, xq8.E(2.0f, ((mr8) this.c).p1, TLObject.FLAG_30));
                break;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                si8 si8Var = secretMediaViewer.Z;
                if (si8Var != null) {
                    si8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - pl.m) - (secretMediaViewer.T.getVisibility() == 0 ? secretMediaViewer.T.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.n, TLObject.FLAG_30));
                    break;
                }
                break;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - pl.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(pl.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f4 = size3;
                    if (measureText > f4) {
                        textPaint2.setTextSize(pl.M(11.0f));
                        String[] split = text.toString().split("\\s+");
                        int length = split.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= length) {
                                f2 = f4;
                                f3 = 12.0f;
                                i3 = 1;
                                staticLayout = new StaticLayout(text, textPaint2, size3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                            } else if (textPaint2.measureText(split[i6]) > f4) {
                                staticLayout = null;
                                f2 = f4;
                                f3 = 12.0f;
                                i3 = 1;
                            } else {
                                i6++;
                            }
                        }
                        if (staticLayout == null || staticLayout.getLineCount() > 2) {
                            f = Math.max(8.0f, (f2 * f3) / measureText);
                            i4 = i3;
                        } else {
                            i4 = 2;
                            f = 11.0f;
                        }
                    } else {
                        i3 = 1;
                        i4 = 1;
                        f = 12.0f;
                    }
                    textView.setTextSize(i3, f);
                    textView.setMaxLines(i4);
                    textView.setSingleLine(i4 == i3 ? i3 : false);
                    textView.setLineSpacing(0.0f, i4 == 2 ? 0.85f : 1.0f);
                    textView.setIncludeFontPadding(i4 != 2 ? i3 : false);
                    layoutParams2.topMargin = pl.M(i4 == 2 ? 29.0f : 35.0f);
                    ((FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams()).topMargin = pl.M(i4 == 2 ? 4.0f : 8.0f);
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 15:
                super.onSizeChanged(i, i2, i3, i4);
                g55 g55Var = (g55) this.c;
                g55Var.setBounds(0, 0, i, i2);
                g55Var.c(0, pl.M(24.0f) + getPaddingBottom());
                break;
            case 21:
                n58 n58Var = (n58) this.c;
                g35 g35Var = n58Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    n58Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    n58Var.L = new Canvas(n58Var.K);
                    g35Var.a(n58Var.K);
                    g35Var.b(i, i2);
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
        ac1 ac1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 14:
                no4 no4Var = (no4) this.c;
                io4 io4Var = no4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((or3) this.b).a).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    pl.f3(io4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pl.r(io4Var);
                    if (!no4Var.h) {
                        bxa bxaVar = no4Var.c.m;
                        if (((float) bxaVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        bxaVar.i = no4.a(displayMetrics, f);
                        no4Var.d.m.i = no4.b(getResources().getDisplayMetrics(), (float) no4Var.d.m.i);
                        no4Var.c.h();
                        no4Var.d.h();
                    }
                    no4Var.n = false;
                    no4Var.f = false;
                    no4Var.h = false;
                }
                return onTouchEvent;
            case 23:
                return (((ProfileActivity) this.c).t5 == 0.0f && (ac1Var = (ac1) this.b) != null && ac1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
            case 26:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                if (secretMediaViewer.l0 == 0 && secretMediaViewer.I0 == 0) {
                    if (motionEvent.getPointerCount() == 1 && secretMediaViewer.K0.onTouchEvent(motionEvent) && secretMediaViewer.a1) {
                        secretMediaViewer.a1 = false;
                        secretMediaViewer.Z0 = false;
                        secretMediaViewer.Y0 = false;
                        secretMediaViewer.b(false);
                    } else if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                        secretMediaViewer.e1 = false;
                        u1a u1aVar = secretMediaViewer.f1;
                        if (!u1aVar.q) {
                            u1aVar.a();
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
                            secretMediaViewer.v0 = io9.x(secretMediaViewer.x0, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0;
                            float f3 = secretMediaViewer.x0;
                            secretMediaViewer.w0 = io9.x(f3, secretMediaViewer.N0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.S0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.p0);
                            if (abs > pl.M(3.0f) || abs2 > pl.M(3.0f)) {
                                secretMediaViewer.e1 = true;
                            }
                            if (secretMediaViewer.c1 && !secretMediaViewer.o0 && secretMediaViewer.x0 == 1.0f && abs2 >= pl.M(30.0f) && abs2 / 2.0f > abs) {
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
                                if (secretMediaViewer.Z0 || ((secretMediaViewer.x0 == 1.0f && Math.abs(y2) + pl.M(12.0f) < Math.abs(x)) || secretMediaViewer.x0 != 1.0f)) {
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
                                float x2 = io9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = io9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0, secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2));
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
            case 3:
                super.onViewAdded(view);
                if (view instanceof qs0) {
                    view.setOutlineProvider(new bm0(this, (byte) 1));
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
            case 21:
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
            case 14:
                super.setTranslationX(f);
                ((no4) this.c).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 14:
                super.setTranslationY(f);
                ((no4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(qc2 qc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = qc2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(d73 d73Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = d73Var;
        this.b = new ty(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(sh1 sh1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = sh1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(cp0 cp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = cp0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(ha2 ha2Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ha2Var;
        this.b = new da2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(Activity activity, brc brcVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = brcVar;
        brcVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        tg4.v(15.0f, 2131742847, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(pl.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(ag6.M0(2131742848, null));
        addView(textView, j0f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, j0f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(rn2 rn2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = rn2Var;
        this.b = new c5c(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(n58 n58Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = n58Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(ps0 ps0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = ps0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(g8a g8aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = g8aVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(eg2 eg2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = eg2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        tg4.v(16.0f, 2131744936, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, j0f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(oy2 oy2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = oy2Var;
        this.b = oy2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, j0f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, j0f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(za9 za9Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = za9Var;
        this.b = new Paint(1);
    }
}
