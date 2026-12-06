// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mp0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public mp0(oa1 oa1Var, Context context, wn4 wn4Var) {
        super(context);
        addView(wn4Var, n0f.c(-1.0f, -1));
        this.d = wn4Var;
        g99 g99Var = new g99(context);
        this.e = g99Var;
        g99Var.f(R.raw.utyan_call, yt7.u1, yt7.u1, null);
        g99Var.setAutoRepeat(false);
        addView(g99Var, n0f.d(yt7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        g99Var.setOnClickListener(new x91(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        er8.x(textView, svb.G6, null, null, 2131748443);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = fg6.a0(null, null, 2131748442, Integer.valueOf(oa1Var.getMessagesController().n4.H3.f()));
        if (ul.Q1() && !ul.P1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        qwb.X(textView2, svb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView2, n0f.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        wn4Var.setAlpha(0.0f);
        g99Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new r8((byte) 20));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = fg6.a0;
        textView.setLayoutParams(n0f.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((g99) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((wn4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        g99 g99Var = (g99) this.e;
        g99Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((wn4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        g99Var.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float globalXOffset;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float globalXOffset2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 4:
                nvb nvbVar = (nvb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.Q) {
                    paint.setColor(svb.w0(svb.a7, nvbVar));
                } else if (limitPreviewView.d0 || limitPreviewView.S) {
                    paint.setColor(svb.w0(svb.i6, nvbVar));
                } else {
                    paint.setColor(svb.w0(svb.e7, nvbVar));
                }
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), ((op0) ((wh0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.S ? limitPreviewView.L : limitPreviewView.e() ? (Paint) obj2 : xr8.d().e();
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    wr8 wr8Var = limitPreviewView.F;
                    if (wr8Var != null) {
                        e = wr8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.G;
                        wr8Var.a();
                        Matrix matrix = wr8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        wr8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        xr8 d = xr8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    xr8 d2 = xr8.d();
                    int measuredWidth2 = limitPreviewView.getMeasuredWidth();
                    int measuredHeight2 = limitPreviewView.getMeasuredHeight();
                    globalXOffset = limitPreviewView.getGlobalXOffset();
                    d2.f(globalXOffset - getLeft(), -getTop(), measuredWidth2, measuredHeight2);
                }
                int alpha = e.getAlpha();
                if (limitPreviewView.W && (valueAnimator2 = limitPreviewView.j0) != null) {
                    e.setAlpha((int) ((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * alpha));
                } else if (limitPreviewView.V && (valueAnimator = limitPreviewView.j0) != null) {
                    e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * alpha));
                }
                if (limitPreviewView.Q) {
                    if (limitPreviewView.M || limitPreviewView.N) {
                        ul.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        ul.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(ul.P, ul.M(6.0f), ul.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(svb.w0(svb.xj, (nvb) obj3));
                tta ttaVar = ((u86) this.e).d;
                canvas.drawLine(ul.M(18.0f), getHeight() / 2.0f, ttaVar.getLeft() - ul.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(ul.M(20.0f) + ttaVar.getRight(), getHeight() / 2.0f, getWidth() - ul.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = ul.P;
                rectF2.set(ttaVar.getLeft() - ul.M(15.0f), ((ttaVar.getBottom() + ttaVar.getTop()) - ul.M(30.0f)) / 2.0f, ul.M(15.0f) + ttaVar.getRight(), (ul.M(30.0f) + (ttaVar.getBottom() + ttaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                wr8 wr8Var2 = (wr8) obj;
                wr8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, ul.M(15.0f), ul.M(15.0f), wr8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj2;
                Matrix matrix2 = (Matrix) obj3;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    int measuredHeight3 = photoViewer.o0.getVisibility() == 0 ? getMeasuredHeight() - ul.M(48.0f) : 0;
                    int i = photoViewer.d2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(ul.M(40.0f), getMeasuredHeight() - measuredHeight3);
                        matrix2.postTranslate(0.0f, measuredHeight3);
                        matrix2.postScale(1.0f, min / 16.0f);
                        linearGradient.setLocalMatrix(matrix2);
                        paint3.setShader(linearGradient);
                    } else {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    }
                    canvas.drawRect(0.0f, measuredHeight3, getMeasuredWidth(), getMeasuredHeight(), paint3);
                }
                super.dispatchDraw(canvas);
                break;
            case 7:
            case 8:
            default:
                super.dispatchDraw(canvas);
                break;
            case 9:
                Paint paint4 = (Paint) obj3;
                Paint paint5 = (Paint) obj2;
                RectF rectF3 = ul.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = ul.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = ul.O(1.0f);
                float O2 = ul.O(0.33f);
                jyb jybVar = (jyb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, qo2.o(-16777216, (int) (jybVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                zxb zxbVar = jybVar.z0;
                kxb kxbVar = jybVar.a;
                svb.s(this, zxbVar, kxbVar);
                Paint e2 = kxbVar.e("paintChatActionBackground");
                int alpha2 = e2.getAlpha();
                e2.setAlpha((int) (jybVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, e2);
                e2.setAlpha(alpha2);
                if (jybVar.O1) {
                    float f4 = jybVar.p1;
                    if (f4 > 0.0f) {
                        paint4.setColor(qo2.o(-16777216, (int) (f4 * 255.0f * jybVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (jybVar.T1.getAlpha() * 30.0f));
                canvas.drawRoundRect(rectF3, M, M, paint5);
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), ((op0) this.e).v0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
                invalidate();
                super.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                nvb nvbVar = (nvb) this.d;
                m55 m55Var = (m55) this.b;
                m55 m55Var2 = (m55) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                t03 t03Var = (t03) this.e;
                int i = (int) t03Var.O1.f;
                if (view == t03Var.Y1 && i > 0) {
                    m55Var2.setBounds(0, ul.M(40.0f), getWidth(), ul.M(48.0f));
                    int i2 = svb.h5;
                    m55Var2.b(svb.w0(i2, nvbVar));
                    m55Var2.draw(canvas);
                    int M = ul.M(48.0f) + i;
                    m55Var.setBounds(0, M - ul.M(8.0f), getWidth(), M);
                    m55Var.b(svb.w0(i2, nvbVar));
                    m55Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = svb.G6;
        nj4 nj4Var = (nj4) this.e;
        int w0 = svb.w0(i, nj4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(w0);
        TextView textView = (TextView) this.d;
        int i2 = svb.y6;
        nvb nvbVar = nj4Var.a;
        textView.setTextColor(svb.w0(i2, nvbVar));
        setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 2, -1));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                if (getChildCount() != 2) {
                    super.onLayout(z, i, i2, i3, i4);
                    break;
                } else {
                    View childAt = getChildAt(0);
                    View childAt2 = getChildAt(1);
                    int measuredWidth = childAt.getMeasuredWidth();
                    int i5 = i4 - i2;
                    childAt.layout(0, 0, measuredWidth, i5);
                    childAt2.layout(measuredWidth, 0, i3 - i, i5);
                    break;
                }
            case 5:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (photoViewer.I0.getVisibility() != 8) {
                    int M = (((i3 - i) - (photoViewer.T0.getVisibility() == 0 ? ul.M(63.0f) : 0)) - photoViewer.I0.getMeasuredWidth()) / 2;
                    gwb gwbVar = photoViewer.I0;
                    gwbVar.layout(M, gwbVar.getTop(), photoViewer.I0.getMeasuredWidth() + M, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
                    break;
                }
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 4:
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                ao aoVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                jl3 jl3Var = limitPreviewView.h0;
                jl3 jl3Var2 = limitPreviewView.g0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    jl3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(jl3Var2.getMeasuredWidth(), limitPreviewView.O.getMeasuredWidth() + ul.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + ul.M(24.0f) : 0));
                    jl3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    if (limitPreviewView.Q) {
                        float f = limitPreviewView.a;
                        if (f == 0.0f) {
                            limitPreviewView.n = 0;
                            if (!limitPreviewView.V && !limitPreviewView.W) {
                                limitPreviewView.setPremiumCountColor(limitPreviewView.M || limitPreviewView.e());
                                if (limitPreviewView.e()) {
                                    limitPreviewView.setDefaultTextColor(true);
                                } else {
                                    limitPreviewView.setDefaultTextColor(false);
                                }
                            }
                        } else if (f < 1.0f) {
                            float measuredWidth = limitPreviewView.M ? 0.0f : jl3Var2.getMeasuredWidth() - ul.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.M ? 0.0f : jl3Var.getMeasuredWidth() - ul.M(8.0f))) * limitPreviewView.a) + measuredWidth);
                            if (!limitPreviewView.V && !limitPreviewView.W) {
                                limitPreviewView.setPremiumCountColor(limitPreviewView.M || limitPreviewView.e());
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        } else {
                            limitPreviewView.n = size;
                            if (!limitPreviewView.V && !limitPreviewView.W) {
                                limitPreviewView.setPremiumCountColor(true);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        }
                    } else {
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(jl3Var.getMeasuredWidth(), (limitPreviewView.P.getMeasuredWidth() + ul.M(24.0f)) + (aoVar.getVisibility() == 0 ? ul.M(24.0f) + aoVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        jl3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        jl3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    setMeasuredDimension(size, size2);
                    break;
                }
                break;
            case 5:
            case 7:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                ((FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams()).rightMargin = photoViewer.T0.getVisibility() == 0 ? ul.M(63.0f) : 0;
                super.onMeasure(i, i2);
                break;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 6:
                super.setAlpha(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setAlpha(f);
                }
                fi8 fi8Var = photoViewer.V1;
                if (fi8Var != null && fi8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                gi8 gi8Var = photoViewer.W1;
                if (gi8Var != null && gi8Var.getVisibility() != 8) {
                    photoViewer.W1.setAlpha(f * photoViewer.F7[0]);
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 6:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * f10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                p66 p66Var = photoViewer.Y1;
                if (p66Var != null) {
                    p66Var.setTranslationY(f);
                }
                TextView textView = photoViewer.Z7;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.Z7.setTranslationY(f);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 6:
                super.setVisibility(i);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setVisibility(i == 0 ? 0 : 4);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(LimitPreviewView limitPreviewView, Context context, nvb nvbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = nvbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public mp0(Activity activity, irc ircVar) {
        super(activity);
        this.d = new s99[5];
        setWillNotDraw(false);
        ku kuVar = new ku(activity, ircVar);
        this.c = kuVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        kuVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((s99[]) this.d)[i] = new s99(activity);
            ((s99[]) this.d)[i].setAllStarsProvider(new z58((Object) this, (byte) 25));
            s99 s99Var = ((s99[]) this.d)[i];
            s99Var.d = new bf8((Object) this, (Object) activity, (byte) 18);
            s99Var.f = i;
            ((FrameLayout) this.b).addView(s99Var, n0f.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((ku) this.c, n0f.d(yt7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, n0f.d(yt7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(t03 t03Var, nvb nvbVar, Context context) {
        super(context);
        this.e = t03Var;
        this.d = nvbVar;
        this.c = new m55(2);
        this.b = new m55(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(Context context, nvb nvbVar) {
        super(context);
        byte b = 8;
        TextView textView = new TextView(context);
        this.b = textView;
        er8.v(textView, 1, 20.0f);
        textView.setGravity(fg6.a0 ? 5 : 3);
        qwb.X(textView, svb.j5, nvbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        je0 je0Var = new je0(false);
        this.d = je0Var;
        imageView.setImageDrawable(je0Var);
        je0Var.a(-1);
        addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new gu8(this, b));
        a(true);
        setMinimumHeight(ul.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(op0 op0Var, Context context) {
        super(context);
        this.e = op0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, n0f.e(-2, -2, 1));
        addView(textView, n0f.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        setMinimumWidth(ul.M(100.0f));
        int M = ul.M(10.0f);
        int o = qo2.o(-16777216, 80);
        setBackground(svb.i0(M, M, M, M, 0, o, o));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(nj4 nj4Var, Context context) {
        super(context);
        this.e = nj4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, n0f.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(fg6.M0(2131750659, null));
        linearLayout.addView(textView, n0f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(fg6.M0(2131750652, null));
        linearLayout.addView(textView2, n0f.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, n0f.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(fg6.M0(2131750659, null) + ", " + fg6.M0(2131750652, null));
        setOnClickListener(new qj3(this, (byte) 15));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(jyb jybVar, Activity activity) {
        super(activity);
        this.e = jybVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(u86 u86Var, Context context, nvb nvbVar) {
        super(context);
        this.e = u86Var;
        this.d = nvbVar;
        this.c = new wr8(svb.Ak, svb.Bk, -1, -1, nvbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
