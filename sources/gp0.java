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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gp0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public gp0(ia1 ia1Var, Context context, kn4 kn4Var) {
        super(context);
        addView(kn4Var, sye.c(-1.0f, -1));
        this.d = kn4Var;
        n79 n79Var = new n79(context);
        this.e = n79Var;
        n79Var.f(R.raw.utyan_call, ds7.u1, ds7.u1, null);
        n79Var.setAutoRepeat(false);
        addView(n79Var, sye.d(ds7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        n79Var.setOnClickListener(new r91(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        np8.x(textView, wtb.G6, null, null, 2131748442);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        addView(textView, sye.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = of6.a0(null, null, 2131748441, Integer.valueOf(ia1Var.getMessagesController().l4.G3.f()));
        if (ol.P1() && !ol.O1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        uub.X(textView2, wtb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, sye.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        kn4Var.setAlpha(0.0f);
        n79Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new p8((byte) 20));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = of6.a0;
        textView.setLayoutParams(sye.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((n79) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((kn4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        n79 n79Var = (n79) this.e;
        n79Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((kn4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        n79Var.d();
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
                rtb rtbVar = (rtb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.Q) {
                    paint.setColor(wtb.v0(wtb.a7, rtbVar));
                } else if (limitPreviewView.d0 || limitPreviewView.S) {
                    paint.setColor(wtb.v0(wtb.i6, rtbVar));
                } else {
                    paint.setColor(wtb.v0(wtb.e7, rtbVar));
                }
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), ((ip0) ((ah0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.S ? limitPreviewView.L : limitPreviewView.e() ? (Paint) obj2 : gq8.d().e();
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    fq8 fq8Var = limitPreviewView.F;
                    if (fq8Var != null) {
                        e = fq8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.G;
                        fq8Var.a();
                        Matrix matrix = fq8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        fq8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        gq8 d = gq8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    gq8 d2 = gq8.d();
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
                        ol.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        ol.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(ol.P, ol.M(6.0f), ol.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(wtb.v0(wtb.zj, (rtb) obj3));
                tra traVar = ((d86) this.e).d;
                canvas.drawLine(ol.M(18.0f), getHeight() / 2.0f, traVar.getLeft() - ol.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(ol.M(20.0f) + traVar.getRight(), getHeight() / 2.0f, getWidth() - ol.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = ol.P;
                rectF2.set(traVar.getLeft() - ol.M(15.0f), ((traVar.getBottom() + traVar.getTop()) - ol.M(30.0f)) / 2.0f, ol.M(15.0f) + traVar.getRight(), (ol.M(30.0f) + (traVar.getBottom() + traVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                fq8 fq8Var2 = (fq8) obj;
                fq8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, ol.M(15.0f), ol.M(15.0f), fq8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj2;
                Matrix matrix2 = (Matrix) obj3;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    int measuredHeight3 = photoViewer.o0.getVisibility() == 0 ? getMeasuredHeight() - ol.M(48.0f) : 0;
                    int i = photoViewer.d2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(ol.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                RectF rectF3 = ol.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = ol.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = ol.O(1.0f);
                float O2 = ol.O(0.33f);
                mwb mwbVar = (mwb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, lo2.o(-16777216, (int) (mwbVar.T1.getAlpha() * 27.0f)));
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
                        paint4.setColor(lo2.o(-16777216, (int) (f4 * 255.0f * mwbVar.q1)));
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
                canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), ((ip0) this.e).v0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                rtb rtbVar = (rtb) this.d;
                w45 w45Var = (w45) this.b;
                w45 w45Var2 = (w45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                o03 o03Var = (o03) this.e;
                int i = (int) o03Var.O1.f;
                if (view == o03Var.Y1 && i > 0) {
                    w45Var2.setBounds(0, ol.M(40.0f), getWidth(), ol.M(48.0f));
                    int i2 = wtb.h5;
                    w45Var2.b(wtb.v0(i2, rtbVar));
                    w45Var2.draw(canvas);
                    int M = ol.M(48.0f) + i;
                    w45Var.setBounds(0, M - ol.M(8.0f), getWidth(), M);
                    w45Var.b(wtb.v0(i2, rtbVar));
                    w45Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = wtb.G6;
        zi4 zi4Var = (zi4) this.e;
        int v0 = wtb.v0(i, zi4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        TextView textView = (TextView) this.d;
        int i2 = wtb.y6;
        rtb rtbVar = zi4Var.a;
        textView.setTextColor(wtb.v0(i2, rtbVar));
        setBackground(wtb.f0(wtb.v0(wtb.i6, rtbVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.T0.getVisibility() == 0 ? ol.M(63.0f) : 0)) - photoViewer.I0.getMeasuredWidth()) / 2;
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
                un unVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                dl3 dl3Var = limitPreviewView.h0;
                dl3 dl3Var2 = limitPreviewView.g0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    dl3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(dl3Var2.getMeasuredWidth(), limitPreviewView.O.getMeasuredWidth() + ol.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + ol.M(24.0f) : 0));
                    dl3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.M ? 0.0f : dl3Var2.getMeasuredWidth() - ol.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.M ? 0.0f : dl3Var.getMeasuredWidth() - ol.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(dl3Var.getMeasuredWidth(), (limitPreviewView.P.getMeasuredWidth() + ol.M(24.0f)) + (unVar.getVisibility() == 0 ? ol.M(24.0f) + unVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        dl3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        dl3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams()).rightMargin = photoViewer.T0.getVisibility() == 0 ? ol.M(63.0f) : 0;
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
                qg8 qg8Var = photoViewer.V1;
                if (qg8Var != null && qg8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                rg8 rg8Var = photoViewer.W1;
                if (rg8Var != null && rg8Var.getVisibility() != 8) {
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * z00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                z56 z56Var = photoViewer.Y1;
                if (z56Var != null) {
                    z56Var.setTranslationY(f);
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
    public gp0(LimitPreviewView limitPreviewView, Context context, rtb rtbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = rtbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public gp0(Activity activity, lpc lpcVar) {
        super(activity);
        this.d = new z79[5];
        setWillNotDraw(false);
        eu euVar = new eu(activity, lpcVar);
        this.c = euVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        euVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((z79[]) this.d)[i] = new z79(activity);
            ((z79[]) this.d)[i].setAllStarsProvider(new h48((Object) this, (byte) 25));
            z79 z79Var = ((z79[]) this.d)[i];
            z79Var.d = new ld8((Object) this, (Object) activity, (byte) 19);
            z79Var.f = i;
            ((FrameLayout) this.b).addView(z79Var, sye.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((eu) this.c, sye.d(ds7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, sye.d(ds7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(o03 o03Var, rtb rtbVar, Context context) {
        super(context);
        this.e = o03Var;
        this.d = rtbVar;
        this.c = new w45(2);
        this.b = new w45(8);
    }

    public gp0(Context context, rtb rtbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        np8.v(textView, 1, 20.0f);
        textView.setGravity(of6.a0 ? 5 : 3);
        uub.X(textView, wtb.j5, rtbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        de0 de0Var = new de0(false);
        this.d = de0Var;
        imageView.setImageDrawable(de0Var);
        de0Var.a(-1);
        addView(imageView, sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new ws8(this, (byte) 7));
        a(true);
        setMinimumHeight(ol.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(ip0 ip0Var, Context context) {
        super(context);
        this.e = ip0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, sye.e(-2, -2, 1));
        addView(textView, sye.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        setMinimumWidth(ol.M(100.0f));
        int M = ol.M(10.0f);
        int o = lo2.o(-16777216, 80);
        setBackground(wtb.i0(M, M, M, M, 0, o, o));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(zi4 zi4Var, Context context) {
        super(context);
        this.e = zi4Var;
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
        textView.setTypeface(ol.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(of6.M0(2131750658, null));
        linearLayout.addView(textView, sye.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(of6.M0(2131750651, null));
        linearLayout.addView(textView2, sye.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, sye.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(of6.M0(2131750658, null) + ", " + of6.M0(2131750651, null));
        setOnClickListener(new kj3(this, (byte) 15));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(mwb mwbVar, Activity activity) {
        super(activity);
        this.e = mwbVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(d86 d86Var, Context context, rtb rtbVar) {
        super(context);
        this.e = d86Var;
        this.d = rtbVar;
        this.c = new fq8(wtb.Ck, wtb.Dk, -1, -1, rtbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
