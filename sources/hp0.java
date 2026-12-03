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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hp0 extends FrameLayout {
    public final /* synthetic */ byte a = 3;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public hp0(ja1 ja1Var, Context context, mn4 mn4Var) {
        super(context);
        addView(mn4Var, sye.c(-1.0f, -1));
        this.d = mn4Var;
        o79 o79Var = new o79(context);
        this.e = o79Var;
        o79Var.f(R.raw.utyan_call, es7.u1, es7.u1, null);
        o79Var.setAutoRepeat(false);
        addView(o79Var, sye.d(es7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        o79Var.setOnClickListener(new s91(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        op8.x(textView, wtb.G6, null, null, 2131748442);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        addView(textView, sye.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = qf6.a0(null, null, 2131748441, Integer.valueOf(ja1Var.getMessagesController().n4.G3.f()));
        if (pl.Q1() && !pl.P1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        uub.X(textView2, wtb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView2, sye.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        mn4Var.setAlpha(0.0f);
        o79Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new p8((byte) 20));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = qf6.a0;
        textView.setLayoutParams(sye.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((o79) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((mn4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        o79 o79Var = (o79) this.e;
        o79Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((mn4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        o79Var.d();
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
                stb stbVar = (stb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.Q) {
                    paint.setColor(wtb.v0(wtb.a7, stbVar));
                } else if (limitPreviewView.d0 || limitPreviewView.S) {
                    paint.setColor(wtb.v0(wtb.i6, stbVar));
                } else {
                    paint.setColor(wtb.v0(wtb.e7, stbVar));
                }
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), ((jp0) ((bh0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.S ? limitPreviewView.L : limitPreviewView.e() ? (Paint) obj2 : hq8.d().e();
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    gq8 gq8Var = limitPreviewView.F;
                    if (gq8Var != null) {
                        e = gq8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.G;
                        gq8Var.a();
                        Matrix matrix = gq8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        gq8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        hq8 d = hq8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    hq8 d2 = hq8.d();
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
                        pl.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        pl.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(pl.P, pl.M(6.0f), pl.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(wtb.v0(wtb.zj, (stb) obj3));
                ura uraVar = ((f86) this.e).d;
                canvas.drawLine(pl.M(18.0f), getHeight() / 2.0f, uraVar.getLeft() - pl.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(pl.M(20.0f) + uraVar.getRight(), getHeight() / 2.0f, getWidth() - pl.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = pl.P;
                rectF2.set(uraVar.getLeft() - pl.M(15.0f), ((uraVar.getBottom() + uraVar.getTop()) - pl.M(30.0f)) / 2.0f, pl.M(15.0f) + uraVar.getRight(), (pl.M(30.0f) + (uraVar.getBottom() + uraVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                gq8 gq8Var2 = (gq8) obj;
                gq8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, pl.M(15.0f), pl.M(15.0f), gq8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj2;
                Matrix matrix2 = (Matrix) obj3;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    int measuredHeight3 = photoViewer.o0.getVisibility() == 0 ? getMeasuredHeight() - pl.M(48.0f) : 0;
                    int i = photoViewer.d2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(pl.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                RectF rectF3 = pl.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = pl.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = pl.O(1.0f);
                float O2 = pl.O(0.33f);
                mwb mwbVar = (mwb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, mo2.o(-16777216, (int) (mwbVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                cwb cwbVar = mwbVar.z0;
                nvb nvbVar = mwbVar.a;
                wtb.s(this, cwbVar, nvbVar);
                Paint e2 = nvbVar.e("paintChatActionBackground");
                int alpha2 = e2.getAlpha();
                e2.setAlpha((int) (mwbVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, e2);
                e2.setAlpha(alpha2);
                if (mwbVar.O1) {
                    float f4 = mwbVar.p1;
                    if (f4 > 0.0f) {
                        paint4.setColor(mo2.o(-16777216, (int) (f4 * 255.0f * mwbVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (mwbVar.T1.getAlpha() * 30.0f));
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
                canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), ((jp0) this.e).v0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                stb stbVar = (stb) this.d;
                y45 y45Var = (y45) this.b;
                y45 y45Var2 = (y45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                p03 p03Var = (p03) this.e;
                int i = (int) p03Var.O1.f;
                if (view == p03Var.Y1 && i > 0) {
                    y45Var2.setBounds(0, pl.M(40.0f), getWidth(), pl.M(48.0f));
                    int i2 = wtb.h5;
                    y45Var2.b(wtb.v0(i2, stbVar));
                    y45Var2.draw(canvas);
                    int M = pl.M(48.0f) + i;
                    y45Var.setBounds(0, M - pl.M(8.0f), getWidth(), M);
                    y45Var.b(wtb.v0(i2, stbVar));
                    y45Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = wtb.G6;
        aj4 aj4Var = (aj4) this.e;
        int v0 = wtb.v0(i, aj4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        TextView textView = (TextView) this.d;
        int i2 = wtb.y6;
        stb stbVar = aj4Var.a;
        textView.setTextColor(wtb.v0(i2, stbVar));
        setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.T0.getVisibility() == 0 ? pl.M(63.0f) : 0)) - photoViewer.I0.getMeasuredWidth()) / 2;
                    kub kubVar = photoViewer.I0;
                    kubVar.layout(M, kubVar.getTop(), photoViewer.I0.getMeasuredWidth() + M, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                vn vnVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                el3 el3Var = limitPreviewView.h0;
                el3 el3Var2 = limitPreviewView.g0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    el3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(el3Var2.getMeasuredWidth(), limitPreviewView.O.getMeasuredWidth() + pl.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + pl.M(24.0f) : 0));
                    el3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.M ? 0.0f : el3Var2.getMeasuredWidth() - pl.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.M ? 0.0f : el3Var.getMeasuredWidth() - pl.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(el3Var.getMeasuredWidth(), (limitPreviewView.P.getMeasuredWidth() + pl.M(24.0f)) + (vnVar.getVisibility() == 0 ? pl.M(24.0f) + vnVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        el3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        el3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams()).rightMargin = photoViewer.T0.getVisibility() == 0 ? pl.M(63.0f) : 0;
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
                rg8 rg8Var = photoViewer.V1;
                if (rg8Var != null && rg8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                sg8 sg8Var = photoViewer.W1;
                if (sg8Var != null && sg8Var.getVisibility() != 8) {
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * a10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                b66 b66Var = photoViewer.Y1;
                if (b66Var != null) {
                    b66Var.setTranslationY(f);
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
    public hp0(LimitPreviewView limitPreviewView, Context context, stb stbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = stbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public hp0(Activity activity, mpc mpcVar) {
        super(activity);
        this.d = new a89[5];
        setWillNotDraw(false);
        fu fuVar = new fu(activity, mpcVar);
        this.c = fuVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        fuVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((a89[]) this.d)[i] = new a89(activity);
            ((a89[]) this.d)[i].setAllStarsProvider(new i48((Object) this, (byte) 25));
            a89 a89Var = ((a89[]) this.d)[i];
            a89Var.d = new md8((Object) this, (Object) activity, (byte) 19);
            a89Var.f = i;
            ((FrameLayout) this.b).addView(a89Var, sye.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((fu) this.c, sye.d(es7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, sye.d(es7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(p03 p03Var, stb stbVar, Context context) {
        super(context);
        this.e = p03Var;
        this.d = stbVar;
        this.c = new y45(2);
        this.b = new y45(8);
    }

    public hp0(Context context, stb stbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        op8.v(textView, 1, 20.0f);
        textView.setGravity(qf6.a0 ? 5 : 3);
        uub.X(textView, wtb.j5, stbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ee0 ee0Var = new ee0(false);
        this.d = ee0Var;
        imageView.setImageDrawable(ee0Var);
        ee0Var.a(-1);
        addView(imageView, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new xs8(this, (byte) 7));
        a(true);
        setMinimumHeight(pl.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(jp0 jp0Var, Context context) {
        super(context);
        this.e = jp0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, sye.e(-2, -2, 1));
        addView(textView, sye.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        setMinimumWidth(pl.M(100.0f));
        int M = pl.M(10.0f);
        int o = mo2.o(-16777216, 80);
        setBackground(wtb.i0(M, M, M, M, 0, o, o));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(aj4 aj4Var, Context context) {
        super(context);
        this.e = aj4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, sye.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(qf6.M0(2131750658, null));
        linearLayout.addView(textView, sye.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(qf6.M0(2131750651, null));
        linearLayout.addView(textView2, sye.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, sye.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(qf6.M0(2131750658, null) + ", " + qf6.M0(2131750651, null));
        setOnClickListener(new lj3(this, (byte) 15));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(mwb mwbVar, Activity activity) {
        super(activity);
        this.e = mwbVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(f86 f86Var, Context context, stb stbVar) {
        super(context);
        this.e = f86Var;
        this.d = stbVar;
        this.c = new gq8(wtb.Ck, wtb.Dk, -1, -1, stbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
