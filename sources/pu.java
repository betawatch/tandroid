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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pu extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(Context context, iwb iwbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new q65(8);
                this.b = iwbVar;
                break;
            default:
                LinearLayout j = op9.j(context, 1);
                io ioVar = new io(context, false, false, false);
                this.b = ioVar;
                int i = nwb.G6;
                lxb.U(ioVar, i, iwbVar);
                ioVar.setTextSize(bm.M(17.0f));
                ioVar.setTypeface(bm.o());
                j.addView(ioVar, k1f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                lxb.X(textView, i, iwbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, k1f.r(-2, -2, 1));
                addView(j, k1f.e(-2, -2, 17));
                break;
        }
    }

    public final void b(Canvas canvas) {
        b78 b78Var = (b78) this.c;
        Drawable drawable = b78Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof kn7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            b78Var.a.draw(canvas);
        } else {
            int max = Math.max(0, b78Var.H);
            float max2 = Math.max(getMeasuredWidth() / b78Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / b78Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(b78Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(b78Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            b78Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            b78Var.a.draw(canvas);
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
        iwb iwbVar;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        pg0 pg0Var;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = nwb.a7;
                iwbVar = ((e) ((mp0) this.c).d).resourceProvider;
                paint.setColor(nwb.w0(i, iwbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 3:
                zs0 zs0Var = (zs0) this.c;
                if (zs0Var.s != null && zs0Var.w) {
                    canvas.drawColor(Color.argb((int) (zs0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(nwb.w0(nwb.a7, ((ci1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ad2 ad2Var = (ad2) this.c;
                int measuredWidth = ad2Var.getMeasuredWidth();
                int i2 = ad2Var.e;
                float x = ad2Var.getX();
                float f4 = ad2Var.d;
                iwb iwbVar2 = ad2Var.c;
                if (iwbVar2 != null) {
                    iwbVar2.c(x, f4, measuredWidth, i2);
                } else {
                    nwb.q(x, f4, measuredWidth, i2);
                }
                float M = bm.M(18.0f);
                float M2 = bm.M(18.0f);
                Paint e = iwbVar2 != null ? iwbVar2.e("paintChatActionBackground") : null;
                if (e == null) {
                    e = nwb.U0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, e);
                if (iwbVar2 != null ? iwbVar2.h() : nwb.d1()) {
                    float M3 = bm.M(18.0f);
                    float M4 = bm.M(18.0f);
                    Paint e2 = iwbVar2 != null ? iwbVar2.e("paintChatActionBackgroundDarken") : null;
                    if (e2 == null) {
                        e2 = nwb.U0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, e2);
                }
                super.dispatchDraw(canvas);
                break;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(nwb.w0(nwb.d7, ((ng2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = bm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, bm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(nq1.g(4.0f, i3, M5), height, bm.O(1.35f), (Paint) this.c);
                }
                break;
            case 13:
                o44 o44Var = (o44) this.c;
                if (o44Var.H.v0 || o44Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), dv7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (o44Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 15:
                q65 q65Var = (q65) this.c;
                q65Var.b(nwb.r1(0.65f, nwb.w0(nwb.d6, (iwb) this.b)));
                q65Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                tc5 tc5Var = (tc5) this.c;
                rd0 rd0Var = tc5Var.K;
                TextView textView = tc5Var.L;
                float f5 = tc5Var.P;
                if (f5 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    rd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - t63.f.getInterpolation(f5);
                    float left = (tc5Var.Q - getLeft()) * interpolation;
                    float left2 = (tc5Var.R - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((tc5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    rd0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 22:
                bt8 bt8Var = (bt8) this.b;
                bt8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, bm.M(2.0f), getMeasuredWidth(), bm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = bt8Var.f;
                paint5.setAlpha(((ys8) this.c).A1);
                canvas.drawRoundRect(rectF2, bm.M(24.0f) - 1, bm.M(24.0f) - 1, paint5);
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
                if (profileActivity.v5 && profileActivity.Q6 != f && profileActivity.t5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M6 = bm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (bm.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.u2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.Q6);
                    canvas.save();
                    float f6 = profileActivity.Q6;
                    canvas.scale(f6, f6, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    float f7 = profileActivity.t5;
                    kc1 kc1Var = (kc1) this.b;
                    if (f7 == f) {
                        if (kc1Var == null) {
                            kc1 kc1Var2 = new kc1(this);
                            this.b = kc1Var2;
                            kc1Var2.h = new mk8(this, (byte) 22);
                        }
                        float M7 = (f2 - profileActivity.t5) * bm.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.T != null ? (bm.M(f3) + textWidth + bm.M(4.0f)) * profileActivity.T.getVisibilityFactor() : f) + M7;
                        RectF rectF3 = bm.P;
                        rectF3.set(x2 - bm.M(4.0f), measuredHeight - bm.M(14.0f), x2 + max + bm.M(4.0f), measuredHeight + bm.M(14.0f));
                        kc1 kc1Var3 = (kc1) this.b;
                        kc1Var3.i = r13;
                        kc1Var3.c = r13;
                        kc1Var3.a(rectF3);
                        kc1 kc1Var4 = (kc1) this.b;
                        kc1Var4.n = z;
                        int o = vo2.o(-1, 50);
                        kc1Var4.g.setColor((int) r13);
                        pg0 pg0Var2 = kc1Var4.e;
                        if (pg0Var2 != null) {
                            nwb.H1(pg0Var2, o, z);
                        }
                        kc1 kc1Var5 = (kc1) this.b;
                        kc1Var5.c(canvas, kc1Var5.g);
                        pg0 pg0Var3 = kc1Var5.e;
                        if (pg0Var3 != null) {
                            pg0Var3.draw(canvas);
                            break;
                        }
                    } else if (kc1Var != null && (pg0Var = kc1Var.e) != null) {
                        pg0Var.setState(StateSet.NOTHING);
                        pg0Var.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                bsc bscVar = (bsc) this.b;
                bscVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, bm.M(28.0f), bm.M(28.0f), bscVar.b());
                super.dispatchDraw(canvas);
                break;
            case 25:
                Paint paint6 = (Paint) this.b;
                nc9 nc9Var = (nc9) this.c;
                iwb iwbVar3 = nc9Var.l0;
                byte b = nc9Var.N0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? vo2.o(-1, 30) : vo2.f(0.7f, nwb.w0(nwb.F8, iwbVar3), nwb.w0(nwb.h5, iwbVar3)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - bm.O(6.0f)) / 2.0f;
                float d = nc9Var.d();
                RectF rectF5 = bm.P;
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
                n73 n73Var = (n73) this.c;
                if (!n73Var.k) {
                    return true;
                }
                n73Var.d();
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
                avb m = oVar.R0.m(getContext());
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
                mp5 mp5Var = (mp5) ((ao2) this.c).c;
                return mp5Var != null ? mp5Var.a(motionEvent, new d65(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                if (view instanceof l58) {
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
                if (view != ((m9a) this.c).i0 || !eo5.b || !eo5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((m9a) this.c).i0.getChildCount(); i++) {
                    View childAt = ((m9a) this.c).i0.getChildAt(i);
                    if (childAt instanceof u8a) {
                        u8a u8aVar = (u8a) childAt;
                        if (u8aVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (u8aVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (u8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (u8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((u8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((u8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(u8aVar.getAnimatedScale(), u8aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof p8a) || (childAt instanceof o8a) || (childAt instanceof q8a)) {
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
            bm.O3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        io ioVar = (io) this.b;
        ioVar.a();
        ioVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(r2f.a(f, 0.0f, 1.0f) * 100.0f))), !kh6.a0, true);
        b81 b81Var = (b81) this.c;
        b81Var.c = f;
        b81Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                n73 n73Var = (n73) this.c;
                float f = n73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && n73Var.w) {
                    n73Var.v = f2;
                    pu puVar = n73Var.c;
                    m73 m73Var = n73Var.a;
                    if (!n73Var.r) {
                        float f3 = n73Var.u;
                        int M = bm.M(32.0f);
                        byte b = n73Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = bm.M(24.0f);
                        }
                        float f4 = M;
                        if (m73Var.getMeasuredHeight() + f3 > (puVar.getMeasuredHeight() - n73Var.v) - f4) {
                            f3 = ((puVar.getMeasuredHeight() - n73Var.v) - m73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        m73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new i73(n73Var, b2)).setInterpolator(t63.f).start();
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
                ((uo4) this.c).invalidate();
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
                ((ma2) this.b).c();
                break;
            case 10:
                super.onAttachedToWindow();
                yy2 yy2Var = (yy2) this.c;
                yy2Var.A.I();
                yy2Var.B.I();
                break;
            case 11:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (ez) this.b);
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
                ((ma2) this.b).d();
                break;
            case 10:
                super.onDetachedFromWindow();
                yy2 yy2Var = (yy2) this.c;
                yy2Var.A.K();
                yy2Var.B.K();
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
                ((yy2) this.b).g(canvas);
                break;
            case 21:
                b(canvas);
                b78 b78Var = (b78) this.c;
                if (b78Var.K != null && b78Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    b78Var.K.eraseColor(0);
                    b78Var.L.save();
                    b78Var.L.scale(b78Var.K.getWidth() / getMeasuredWidth(), b78Var.K.getHeight() / getMeasuredHeight());
                    b(b78Var.L);
                    b78Var.L.restore();
                    b78Var.J.d();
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
        kc1 kc1Var;
        switch (this.a) {
            case 17:
                mp5 mp5Var = (mp5) ((ao2) this.c).d;
                return mp5Var != null ? mp5Var.a(motionEvent, new d65(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 23:
                return (((ProfileActivity) this.c).t5 == 0.0f && (kc1Var = (kc1) this.b) != null && kc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xta xtaVar;
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                zs0 zs0Var = (zs0) this.c;
                at0 at0Var = zs0Var.d;
                if (at0Var != null) {
                    xtaVar = ((e) zs0Var).simpleActionBar;
                    at0Var.setChromeTop(Math.max(0, xtaVar.getBottom() - zs0Var.d.x.top));
                }
                ys0 ys0Var = zs0Var.e;
                if (ys0Var != null) {
                    ys0Var.b();
                    break;
                }
                break;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                zh6 zh6Var = (zh6) ((ao2) this.c).e;
                if (zh6Var != null) {
                    zh6Var.run();
                    break;
                }
                break;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = js8.E(275.0f, i6, 2);
                mx5 mx5Var = (mx5) this.c;
                FrameLayout frameLayout = mx5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), mx5Var.r.getMeasuredHeight() + E);
                int M = bm.M(139.0f) + bm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - mx5Var.e.getMeasuredWidth()) / 2;
                hy0 hy0Var = mx5Var.e;
                hy0Var.layout(measuredWidth, M, hy0Var.getMeasuredWidth() + measuredWidth, mx5Var.e.getMeasuredHeight() + M);
                wqc wqcVar = mx5Var.d;
                wqcVar.layout(0, 0, wqcVar.getMeasuredWidth(), mx5Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - mx5Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - mx5Var.n.getMeasuredWidth()) / 2;
                v8 v8Var = mx5Var.n;
                v8Var.layout(measuredWidth2, measuredHeight, v8Var.getMeasuredWidth() + measuredWidth2, mx5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - bm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - mx5Var.f.getMeasuredWidth()) / 2;
                TextView textView = mx5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), mx5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = bm.M(4.0f) + (bm.R1() ? 0 : bm.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 20:
                int M4 = bm.M(25.0f) + bm.M(150.0f) + js8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = bm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = bm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = bm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).U3();
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m;
                    a6a a6aVar = secretMediaViewer.n;
                    a6aVar.layout(a6aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m)) - bm.M(10.0f);
                    yl5 yl5Var = secretMediaViewer.r;
                    yl5Var.layout(yl5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
                    fk8 fk8Var = secretMediaViewer.Z;
                    fk8Var.layout(fk8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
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
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        StaticLayout staticLayout;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                super.onMeasure(i, js8.B(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(350.0f), TLObject.FLAG_30));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                break;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                uw2 uw2Var = (uw2) this.c;
                if (!uw2Var.L || !uw2Var.K) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
                    }
                    int M = bm.M(50.0f);
                    int M2 = uw2Var.w != 0 ? 0 : bm.M(30.0f) + M;
                    if (!uw2Var.F && !uw2Var.x) {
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
                a35 a35Var = (a35) this.c;
                ArrayList arrayList = a35Var.w2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(bm.M(14.0f));
                textPaint.setTypeface(bm.o());
                int M3 = bm.M(14.0f);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    M3 = op9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i5)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - bm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a35Var.v2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                break;
            case 22:
                super.onMeasure(i, js8.B(2.0f, ((ys8) this.c).p1, TLObject.FLAG_30));
                break;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                fk8 fk8Var = secretMediaViewer.Z;
                if (fk8Var != null) {
                    fk8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - bm.m) - (secretMediaViewer.T.getVisibility() == 0 ? secretMediaViewer.T.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.n, TLObject.FLAG_30));
                    break;
                }
                break;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - bm.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(bm.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f4 = size3;
                    if (measureText > f4) {
                        textPaint2.setTextSize(bm.M(11.0f));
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
                    layoutParams2.topMargin = bm.M(i4 == 2 ? 29.0f : 35.0f);
                    ((FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams()).topMargin = bm.M(i4 == 2 ? 4.0f : 8.0f);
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
                q65 q65Var = (q65) this.c;
                q65Var.setBounds(0, 0, i, i2);
                q65Var.c(0, bm.M(24.0f) + getPaddingBottom());
                break;
            case 21:
                b78 b78Var = (b78) this.c;
                r45 r45Var = b78Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    b78Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    b78Var.L = new Canvas(b78Var.K);
                    r45Var.b(b78Var.K);
                    r45Var.c(i, i2);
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
            case 14:
                uo4 uo4Var = (uo4) this.c;
                oo4 oo4Var = uo4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((wr3) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    bm.g3(oo4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.r(oo4Var);
                    if (!uo4Var.h) {
                        gya gyaVar = uo4Var.c.m;
                        if (((float) gyaVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        gyaVar.i = uo4.a(displayMetrics, f);
                        uo4Var.d.m.i = uo4.b(getResources().getDisplayMetrics(), (float) uo4Var.d.m.i);
                        uo4Var.c.h();
                        uo4Var.d.h();
                    }
                    uo4Var.n = false;
                    uo4Var.f = false;
                    uo4Var.h = false;
                }
                return onTouchEvent;
            case 23:
                return (((ProfileActivity) this.c).t5 == 0.0f && (kc1Var = (kc1) this.b) != null && kc1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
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
                        a3a a3aVar = secretMediaViewer.f1;
                        if (!a3aVar.q) {
                            a3aVar.a();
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
                            secretMediaViewer.v0 = op9.x(secretMediaViewer.x0, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0;
                            float f3 = secretMediaViewer.x0;
                            secretMediaViewer.w0 = op9.x(f3, secretMediaViewer.N0, height2, height);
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
                                float x2 = op9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = op9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0, secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2));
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
                if (view instanceof at0) {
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
                ((uo4) this.c).invalidate();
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
                ((uo4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(ad2 ad2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ad2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(n73 n73Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = n73Var;
        this.b = new ez(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(ci1 ci1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = ci1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(mp0 mp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = mp0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = qa2Var;
        this.b = new ma2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(Activity activity, bsc bscVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = bscVar;
        bscVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        bh4.u(15.0f, 2131742839, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(kh6.M0(2131742840, null));
        addView(textView, k1f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, k1f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(ao2 ao2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = ao2Var;
        this.b = new d6c(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(b78 b78Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = b78Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(zs0 zs0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = zs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(m9a m9aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = m9aVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(ng2 ng2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ng2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        bh4.u(16.0f, 2131744928, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, k1f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(yy2 yy2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = yy2Var;
        this.b = yy2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, k1f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, k1f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(nc9 nc9Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = nc9Var;
        this.b = new Paint(1);
    }
}
