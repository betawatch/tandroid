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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ku extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(Context context, nvb nvbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new m55(8);
                this.b = nvbVar;
                break;
            default:
                LinearLayout j = to9.j(context, 1);
                ao aoVar = new ao(context, false, false, false);
                this.b = aoVar;
                int i = svb.G6;
                qwb.U(aoVar, i, nvbVar);
                aoVar.setTextSize(ul.M(17.0f));
                aoVar.setTypeface(ul.o());
                j.addView(aoVar, n0f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                qwb.X(textView, i, nvbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, n0f.r(-2, -2, 1));
                addView(j, n0f.e(-2, -2, 17));
                break;
        }
    }

    public final void b(Canvas canvas) {
        v58 v58Var = (v58) this.c;
        Drawable drawable = v58Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof em7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            v58Var.a.draw(canvas);
        } else {
            int max = Math.max(0, v58Var.H);
            float max2 = Math.max(getMeasuredWidth() / v58Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / v58Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(v58Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(v58Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            v58Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            v58Var.a.draw(canvas);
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
        nvb nvbVar;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        kg0 kg0Var;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = svb.a7;
                nvbVar = ((e) ((hp0) this.c).d).resourceProvider;
                paint.setColor(svb.w0(i, nvbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 3:
                us0 us0Var = (us0) this.c;
                if (us0Var.s != null && us0Var.w) {
                    canvas.drawColor(Color.argb((int) (us0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(svb.w0(svb.a7, ((yh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                vc2 vc2Var = (vc2) this.c;
                int measuredWidth = vc2Var.getMeasuredWidth();
                int i2 = vc2Var.e;
                float x = vc2Var.getX();
                float f4 = vc2Var.d;
                nvb nvbVar2 = vc2Var.c;
                if (nvbVar2 != null) {
                    nvbVar2.c(x, f4, measuredWidth, i2);
                } else {
                    svb.q(x, f4, measuredWidth, i2);
                }
                float M = ul.M(18.0f);
                float M2 = ul.M(18.0f);
                Paint e = nvbVar2 != null ? nvbVar2.e("paintChatActionBackground") : null;
                if (e == null) {
                    e = svb.U0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, e);
                if (nvbVar2 != null ? nvbVar2.h() : svb.d1()) {
                    float M3 = ul.M(18.0f);
                    float M4 = ul.M(18.0f);
                    Paint e2 = nvbVar2 != null ? nvbVar2.e("paintChatActionBackgroundDarken") : null;
                    if (e2 == null) {
                        e2 = svb.U0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, e2);
                }
                super.dispatchDraw(canvas);
                break;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(svb.w0(svb.d7, ((jg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = ul.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, ul.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(iq1.g(4.0f, i3, M5), height, ul.O(1.35f), (Paint) this.c);
                }
                break;
            case 13:
                k44 k44Var = (k44) this.c;
                if (k44Var.H.v0 || k44Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, ul.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yt7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (k44Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, ul.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 15:
                m55 m55Var = (m55) this.c;
                m55Var.b(svb.r1(0.65f, svb.w0(svb.d6, (nvb) this.b)));
                m55Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ob5 ob5Var = (ob5) this.c;
                md0 md0Var = ob5Var.K;
                TextView textView = ob5Var.L;
                float f5 = ob5Var.P;
                if (f5 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    md0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - n63.f.getInterpolation(f5);
                    float left = (ob5Var.Q - getLeft()) * interpolation;
                    float left2 = (ob5Var.R - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ob5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    md0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 22:
                wr8 wr8Var = (wr8) this.b;
                wr8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = ul.P;
                rectF2.set(0.0f, ul.M(2.0f), getMeasuredWidth(), ul.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = wr8Var.f;
                paint5.setAlpha(((tr8) this.c).A1);
                canvas.drawRoundRect(rectF2, ul.M(24.0f) - 1, ul.M(24.0f) - 1, paint5);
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
                    float M6 = ul.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (ul.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.u2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.Q6);
                    canvas.save();
                    float f6 = profileActivity.Q6;
                    canvas.scale(f6, f6, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    float f7 = profileActivity.t5;
                    fc1 fc1Var = (fc1) this.b;
                    if (f7 == f) {
                        if (fc1Var == null) {
                            fc1 fc1Var2 = new fc1(this);
                            this.b = fc1Var2;
                            fc1Var2.h = new dk8(this, (byte) 17);
                        }
                        float M7 = (f2 - profileActivity.t5) * ul.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.T != null ? (ul.M(f3) + textWidth + ul.M(4.0f)) * profileActivity.T.getVisibilityFactor() : f) + M7;
                        RectF rectF3 = ul.P;
                        rectF3.set(x2 - ul.M(4.0f), measuredHeight - ul.M(14.0f), x2 + max + ul.M(4.0f), measuredHeight + ul.M(14.0f));
                        fc1 fc1Var3 = (fc1) this.b;
                        fc1Var3.i = r13;
                        fc1Var3.c = r13;
                        fc1Var3.a(rectF3);
                        fc1 fc1Var4 = (fc1) this.b;
                        fc1Var4.n = z;
                        int o = qo2.o(-1, 50);
                        fc1Var4.g.setColor((int) r13);
                        kg0 kg0Var2 = fc1Var4.e;
                        if (kg0Var2 != null) {
                            svb.H1(kg0Var2, o, z);
                        }
                        fc1 fc1Var5 = (fc1) this.b;
                        fc1Var5.c(canvas, fc1Var5.g);
                        kg0 kg0Var3 = fc1Var5.e;
                        if (kg0Var3 != null) {
                            kg0Var3.draw(canvas);
                            break;
                        }
                    } else if (fc1Var != null && (kg0Var = fc1Var.e) != null) {
                        kg0Var.setState(StateSet.NOTHING);
                        kg0Var.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                irc ircVar = (irc) this.b;
                ircVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, ul.M(28.0f), ul.M(28.0f), ircVar.b());
                super.dispatchDraw(canvas);
                break;
            case 25:
                Paint paint6 = (Paint) this.b;
                ib9 ib9Var = (ib9) this.c;
                nvb nvbVar3 = ib9Var.l0;
                byte b = ib9Var.N0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? qo2.o(-1, 30) : qo2.f(0.7f, svb.w0(svb.F8, nvbVar3), svb.w0(svb.h5, nvbVar3)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - ul.O(6.0f)) / 2.0f;
                float d = ib9Var.d();
                RectF rectF5 = ul.P;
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
                h73 h73Var = (h73) this.c;
                if (!h73Var.k) {
                    return true;
                }
                h73Var.d();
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
                eub m = oVar.R0.m(getContext());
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
                io5 io5Var = (io5) ((vn2) this.c).c;
                return io5Var != null ? io5Var.a(motionEvent, new z45(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                if (view instanceof d48) {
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
                if (view != ((r8a) this.c).i0 || !an5.b || !an5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((r8a) this.c).i0.getChildCount(); i++) {
                    View childAt = ((r8a) this.c).i0.getChildAt(i);
                    if (childAt instanceof a8a) {
                        a8a a8aVar = (a8a) childAt;
                        if (a8aVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (a8aVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (a8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (a8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((a8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((a8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(a8aVar.getAnimatedScale(), a8aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof v7a) || (childAt instanceof u7a) || (childAt instanceof w7a)) {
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
            ul.N3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        ao aoVar = (ao) this.b;
        aoVar.a();
        aoVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(t1f.a(f, 0.0f, 1.0f) * 100.0f))), !fg6.a0, true);
        w71 w71Var = (w71) this.c;
        w71Var.c = f;
        w71Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                h73 h73Var = (h73) this.c;
                float f = h73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && h73Var.w) {
                    h73Var.v = f2;
                    ku kuVar = h73Var.c;
                    g73 g73Var = h73Var.a;
                    if (!h73Var.r) {
                        float f3 = h73Var.u;
                        int M = ul.M(32.0f);
                        byte b = h73Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = ul.M(24.0f);
                        }
                        float f4 = M;
                        if (g73Var.getMeasuredHeight() + f3 > (kuVar.getMeasuredHeight() - h73Var.v) - f4) {
                            f3 = ((kuVar.getMeasuredHeight() - h73Var.v) - g73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        g73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new c73(h73Var, b2)).setInterpolator(n63.f).start();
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
                ((oo4) this.c).invalidate();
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
                ((ia2) this.b).c();
                break;
            case 10:
                super.onAttachedToWindow();
                ty2 ty2Var = (ty2) this.c;
                ty2Var.A.I();
                ty2Var.B.I();
                break;
            case 11:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (yy) this.b);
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
                ((ia2) this.b).d();
                break;
            case 10:
                super.onDetachedFromWindow();
                ty2 ty2Var = (ty2) this.c;
                ty2Var.A.K();
                ty2Var.B.K();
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
                ((ty2) this.b).g(canvas);
                break;
            case 21:
                b(canvas);
                v58 v58Var = (v58) this.c;
                if (v58Var.K != null && v58Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    v58Var.K.eraseColor(0);
                    v58Var.L.save();
                    v58Var.L.scale(v58Var.K.getWidth() / getMeasuredWidth(), v58Var.K.getHeight() / getMeasuredHeight());
                    b(v58Var.L);
                    v58Var.L.restore();
                    v58Var.J.d();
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
        fc1 fc1Var;
        switch (this.a) {
            case 17:
                io5 io5Var = (io5) ((vn2) this.c).d;
                return io5Var != null ? io5Var.a(motionEvent, new z45(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 23:
                return (((ProfileActivity) this.c).t5 == 0.0f && (fc1Var = (fc1) this.b) != null && fc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ata ataVar;
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                us0 us0Var = (us0) this.c;
                vs0 vs0Var = us0Var.d;
                if (vs0Var != null) {
                    ataVar = ((e) us0Var).simpleActionBar;
                    vs0Var.setChromeTop(Math.max(0, ataVar.getBottom() - us0Var.d.x.top));
                }
                ts0 ts0Var = us0Var.e;
                if (ts0Var != null) {
                    ts0Var.b();
                    break;
                }
                break;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                ug6 ug6Var = (ug6) ((vn2) this.c).e;
                if (ug6Var != null) {
                    ug6Var.run();
                    break;
                }
                break;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = er8.E(275.0f, i6, 2);
                hw5 hw5Var = (hw5) this.c;
                FrameLayout frameLayout = hw5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), hw5Var.r.getMeasuredHeight() + E);
                int M = ul.M(139.0f) + ul.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - hw5Var.e.getMeasuredWidth()) / 2;
                cy0 cy0Var = hw5Var.e;
                cy0Var.layout(measuredWidth, M, cy0Var.getMeasuredWidth() + measuredWidth, hw5Var.e.getMeasuredHeight() + M);
                cqc cqcVar = hw5Var.d;
                cqcVar.layout(0, 0, cqcVar.getMeasuredWidth(), hw5Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - hw5Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - hw5Var.n.getMeasuredWidth()) / 2;
                v8 v8Var = hw5Var.n;
                v8Var.layout(measuredWidth2, measuredHeight, v8Var.getMeasuredWidth() + measuredWidth2, hw5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - ul.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - hw5Var.f.getMeasuredWidth()) / 2;
                TextView textView = hw5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), hw5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = ul.M(4.0f) + (ul.Q1() ? 0 : ul.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 20:
                int M4 = ul.M(25.0f) + ul.M(150.0f) + er8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = ul.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = ul.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = ul.M(16.0f);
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
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + ul.m;
                    g5a g5aVar = secretMediaViewer.n;
                    g5aVar.layout(g5aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + ul.m)) - ul.M(10.0f);
                    uk5 uk5Var = secretMediaViewer.r;
                    uk5Var.layout(uk5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + ul.m;
                    aj8 aj8Var = secretMediaViewer.Z;
                    aj8Var.layout(aj8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, ul.n + i7);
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
                super.onMeasure(i, er8.B(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(350.0f), TLObject.FLAG_30));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
                break;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                pw2 pw2Var = (pw2) this.c;
                if (!pw2Var.L || !pw2Var.K) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
                    }
                    int M = ul.M(50.0f);
                    int M2 = pw2Var.w != 0 ? 0 : ul.M(30.0f) + M;
                    if (!pw2Var.F && !pw2Var.x) {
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
                w15 w15Var = (w15) this.c;
                ArrayList arrayList = w15Var.w2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(ul.M(14.0f));
                textPaint.setTypeface(ul.o());
                int M3 = ul.M(14.0f);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    M3 = to9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i5)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - ul.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w15Var.v2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                break;
            case 22:
                super.onMeasure(i, er8.B(2.0f, ((tr8) this.c).p1, TLObject.FLAG_30));
                break;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                aj8 aj8Var = secretMediaViewer.Z;
                if (aj8Var != null) {
                    aj8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - ul.m) - (secretMediaViewer.T.getVisibility() == 0 ? secretMediaViewer.T.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.n, TLObject.FLAG_30));
                    break;
                }
                break;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - ul.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(ul.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f4 = size3;
                    if (measureText > f4) {
                        textPaint2.setTextSize(ul.M(11.0f));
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
                    layoutParams2.topMargin = ul.M(i4 == 2 ? 29.0f : 35.0f);
                    ((FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams()).topMargin = ul.M(i4 == 2 ? 4.0f : 8.0f);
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
                m55 m55Var = (m55) this.c;
                m55Var.setBounds(0, 0, i, i2);
                m55Var.c(0, ul.M(24.0f) + getPaddingBottom());
                break;
            case 21:
                v58 v58Var = (v58) this.c;
                m35 m35Var = v58Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    v58Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    v58Var.L = new Canvas(v58Var.K);
                    m35Var.b(v58Var.K);
                    m35Var.c(i, i2);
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
        fc1 fc1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 14:
                oo4 oo4Var = (oo4) this.c;
                jo4 jo4Var = oo4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((ad3) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ul.f3(jo4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ul.r(jo4Var);
                    if (!oo4Var.h) {
                        kxa kxaVar = oo4Var.c.m;
                        if (((float) kxaVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        kxaVar.i = oo4.a(displayMetrics, f);
                        oo4Var.d.m.i = oo4.b(getResources().getDisplayMetrics(), (float) oo4Var.d.m.i);
                        oo4Var.c.h();
                        oo4Var.d.h();
                    }
                    oo4Var.n = false;
                    oo4Var.f = false;
                    oo4Var.h = false;
                }
                return onTouchEvent;
            case 23:
                return (((ProfileActivity) this.c).t5 == 0.0f && (fc1Var = (fc1) this.b) != null && fc1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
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
                        f2a f2aVar = secretMediaViewer.f1;
                        if (!f2aVar.q) {
                            f2aVar.a();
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
                            secretMediaViewer.v0 = to9.x(secretMediaViewer.x0, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0;
                            float f3 = secretMediaViewer.x0;
                            secretMediaViewer.w0 = to9.x(f3, secretMediaViewer.N0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.S0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.p0);
                            if (abs > ul.M(3.0f) || abs2 > ul.M(3.0f)) {
                                secretMediaViewer.e1 = true;
                            }
                            if (secretMediaViewer.c1 && !secretMediaViewer.o0 && secretMediaViewer.x0 == 1.0f && abs2 >= ul.M(30.0f) && abs2 / 2.0f > abs) {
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
                                if (secretMediaViewer.Z0 || ((secretMediaViewer.x0 == 1.0f && Math.abs(y2) + ul.M(12.0f) < Math.abs(x)) || secretMediaViewer.x0 != 1.0f)) {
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
                                float x2 = to9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.Q0, secretMediaViewer.O0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = to9.x(3.0f, secretMediaViewer.N0, (secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.R0, secretMediaViewer.P0 - (secretMediaViewer.e.getHeight() / 2));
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
                if (view instanceof vs0) {
                    view.setOutlineProvider(new fm0(this, (byte) 1));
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
                ((oo4) this.c).invalidate();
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
                ((oo4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(vc2 vc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = vc2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(h73 h73Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = h73Var;
        this.b = new yy(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(yh1 yh1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = yh1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(hp0 hp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = hp0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(ma2 ma2Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ma2Var;
        this.b = new ia2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(Activity activity, irc ircVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = ircVar;
        ircVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        xg4.u(15.0f, 2131742848, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(ul.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(fg6.M0(2131742849, null));
        addView(textView, n0f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, n0f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(vn2 vn2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = vn2Var;
        this.b = new j5c(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(v58 v58Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = v58Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(us0 us0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = us0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(r8a r8aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = r8aVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(jg2 jg2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = jg2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        xg4.u(16.0f, 2131744937, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, n0f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(ty2 ty2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = ty2Var;
        this.b = ty2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, n0f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(ib9 ib9Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = ib9Var;
        this.b = new Paint(1);
    }
}
