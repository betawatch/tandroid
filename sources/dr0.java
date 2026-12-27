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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dr0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public dr0(fc1 fc1Var, Context context, ht4 ht4Var) {
        super(context);
        addView(ht4Var, hyg.c(-1.0f, -1));
        this.d = ht4Var;
        ti9 ti9Var = new ti9(context);
        this.e = ti9Var;
        ti9Var.f(R.raw.utyan_call, q28.u1, q28.u1, null);
        ti9Var.setAutoRepeat(false);
        addView(ti9Var, hyg.d(q28.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        ti9Var.setOnClickListener(new s91(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        g09.y(textView, fqd.A6, null, null, 2131748338);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        addView(textView, hyg.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = oo6.a0(null, null, 2131748337, Integer.valueOf(fc1Var.getMessagesController().r4.M3.f()));
        if (an.S1() && !an.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        hrd.X(textView2, fqd.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView2, hyg.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        ht4Var.setAlpha(0.0f);
        ti9Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = oo6.a0;
        textView.setLayoutParams(hyg.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((ti9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((ht4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        ti9 ti9Var = (ti9) this.e;
        ti9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((ht4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        ti9Var.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float globalXOffset;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float globalXOffset2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                bqd bqdVar = (bqd) obj2;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.T) {
                    paint.setColor(fqd.u0(fqd.U6, bqdVar));
                } else if (limitPreviewView.g0 || limitPreviewView.V) {
                    paint.setColor(fqd.u0(fqd.c6, bqdVar));
                } else {
                    paint.setColor(fqd.u0(fqd.Y6, bqdVar));
                }
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), ((fr0) ((tg0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.V ? limitPreviewView.O : limitPreviewView.e() ? (Paint) obj3 : a19.d().e();
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    z09 z09Var = limitPreviewView.I;
                    if (z09Var != null) {
                        e = z09Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.J;
                        z09Var.a();
                        Matrix matrix = z09Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        z09Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        a19 d = a19.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    a19 d2 = a19.d();
                    int measuredWidth2 = limitPreviewView.getMeasuredWidth();
                    int measuredHeight2 = limitPreviewView.getMeasuredHeight();
                    globalXOffset = limitPreviewView.getGlobalXOffset();
                    d2.f(globalXOffset - getLeft(), -getTop(), measuredWidth2, measuredHeight2);
                }
                int alpha = e.getAlpha();
                if (limitPreviewView.c0 && (valueAnimator2 = limitPreviewView.m0) != null) {
                    e.setAlpha((int) ((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * alpha));
                } else if (limitPreviewView.b0 && (valueAnimator = limitPreviewView.m0) != null) {
                    e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * alpha));
                }
                if (limitPreviewView.T) {
                    if (limitPreviewView.P || limitPreviewView.Q) {
                        an.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        an.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(an.P, an.M(6.0f), an.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj3;
                paint2.setColor(fqd.u0(fqd.rj, (bqd) obj2));
                j4b j4bVar = ((dh6) this.e).d;
                canvas.drawLine(an.M(18.0f), getHeight() / 2.0f, j4bVar.getLeft() - an.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(an.M(20.0f) + j4bVar.getRight(), getHeight() / 2.0f, getWidth() - an.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = an.P;
                rectF2.set(j4bVar.getLeft() - an.M(15.0f), ((j4bVar.getBottom() + j4bVar.getTop()) - an.M(30.0f)) / 2.0f, an.M(15.0f) + j4bVar.getRight(), (an.M(30.0f) + (j4bVar.getBottom() + j4bVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                z09 z09Var2 = (z09) obj;
                z09Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, an.M(15.0f), an.M(15.0f), z09Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj3;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    int measuredHeight3 = photoViewer.r0.getVisibility() == 0 ? getMeasuredHeight() - an.M(48.0f) : 0;
                    int i = photoViewer.g2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(an.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
            default:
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
                canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), ((fr0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                bqd bqdVar = (bqd) this.d;
                bd5 bd5Var = (bd5) this.b;
                bd5 bd5Var2 = (bd5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                g33 g33Var = (g33) this.e;
                int i = (int) g33Var.R1.f;
                if (view == g33Var.b2 && i > 0) {
                    bd5Var2.setBounds(0, an.M(40.0f), getWidth(), an.M(48.0f));
                    int i2 = fqd.b5;
                    bd5Var2.b(fqd.u0(i2, bqdVar));
                    bd5Var2.draw(canvas);
                    int M = an.M(48.0f) + i;
                    bd5Var.setBounds(0, M - an.M(8.0f), getWidth(), M);
                    bd5Var.b(fqd.u0(i2, bqdVar));
                    bd5Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = fqd.A6;
        ro4 ro4Var = (ro4) this.e;
        int u0 = fqd.u0(i, ro4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = fqd.s6;
        bqd bqdVar = ro4Var.a;
        textView.setTextColor(fqd.u0(i2, bqdVar));
        setBackground(fqd.d0(fqd.u0(fqd.c6, bqdVar), 2, -1));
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
                if (photoViewer.L0.getVisibility() != 8) {
                    int M = (((i3 - i) - (photoViewer.W0.getVisibility() == 0 ? an.M(63.0f) : 0)) - photoViewer.L0.getMeasuredWidth()) / 2;
                    tqd tqdVar = photoViewer.L0;
                    tqdVar.layout(M, tqdVar.getTop(), photoViewer.L0.getMeasuredWidth() + M, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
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
                ip ipVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                kp3 kp3Var = limitPreviewView.k0;
                kp3 kp3Var2 = limitPreviewView.j0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    kp3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(kp3Var2.getMeasuredWidth(), limitPreviewView.R.getMeasuredWidth() + an.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + an.M(24.0f) : 0));
                    kp3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    if (limitPreviewView.T) {
                        float f = limitPreviewView.a;
                        if (f == 0.0f) {
                            limitPreviewView.n = 0;
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(limitPreviewView.P || limitPreviewView.e());
                                if (limitPreviewView.e()) {
                                    limitPreviewView.setDefaultTextColor(true);
                                } else {
                                    limitPreviewView.setDefaultTextColor(false);
                                }
                            }
                        } else if (f < 1.0f) {
                            float measuredWidth = limitPreviewView.P ? 0.0f : kp3Var2.getMeasuredWidth() - an.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.P ? 0.0f : kp3Var.getMeasuredWidth() - an.M(8.0f))) * limitPreviewView.a) + measuredWidth);
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(limitPreviewView.P || limitPreviewView.e());
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        } else {
                            limitPreviewView.n = size;
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(true);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        }
                    } else {
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(kp3Var.getMeasuredWidth(), (limitPreviewView.S.getMeasuredWidth() + an.M(24.0f)) + (ipVar.getVisibility() == 0 ? an.M(24.0f) + ipVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        kp3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        kp3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams()).rightMargin = photoViewer.W0.getVisibility() == 0 ? an.M(63.0f) : 0;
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
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setAlpha(f);
                }
                hr8 hr8Var = photoViewer.Y1;
                if (hr8Var != null && hr8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.I7[0] * f);
                }
                ir8 ir8Var = photoViewer.Z1;
                if (ir8Var != null && ir8Var.getVisibility() != 8) {
                    photoViewer.Z1.setAlpha(f * photoViewer.J7[0]);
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
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * w50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                ye6 ye6Var = photoViewer.b2;
                if (ye6Var != null) {
                    ye6Var.setTranslationY(f);
                }
                TextView textView = photoViewer.d8;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.d8.setTranslationY(f);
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
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setVisibility(i == 0 ? 0 : 4);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(LimitPreviewView limitPreviewView, Context context, bqd bqdVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = bqdVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public dr0(Activity activity, foe foeVar) {
        super(activity);
        this.d = new gj9[5];
        setWillNotDraw(false);
        qfa qfaVar = new qfa(activity, foeVar);
        this.c = qfaVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        qfaVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((gj9[]) this.d)[i] = new gj9(activity);
            ((gj9[]) this.d)[i].setAllStarsProvider(new yb8(this, (byte) 29));
            gj9 gj9Var = ((gj9[]) this.d)[i];
            gj9Var.d = new hk8((Object) this, (Object) activity, (byte) 23);
            gj9Var.f = i;
            ((FrameLayout) this.b).addView(gj9Var, hyg.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((qfa) this.c, hyg.d(q28.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, hyg.d(q28.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(g33 g33Var, bqd bqdVar, Context context) {
        super(context);
        this.e = g33Var;
        this.d = bqdVar;
        this.c = new bd5(2);
        this.b = new bd5(8);
    }

    public dr0(Context context, bqd bqdVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        g09.w(textView, 1, 20.0f);
        textView.setGravity(oo6.a0 ? 5 : 3);
        hrd.X(textView, fqd.d5, bqdVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        yf0 yf0Var = new yf0(false);
        this.d = yf0Var;
        imageView.setImageDrawable(yf0Var);
        yf0Var.a(-1);
        addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new py8(this, (byte) 14));
        a(true);
        setMinimumHeight(an.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(fr0 fr0Var, Context context) {
        super(context);
        this.e = fr0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, hyg.e(-2, -2, 1));
        addView(textView, hyg.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        setMinimumWidth(an.M(100.0f));
        int M = an.M(10.0f);
        int p = fr2.p(-16777216, 80);
        setBackground(fqd.h0(M, M, M, M, 0, p, p));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(ro4 ro4Var, Context context) {
        super(context);
        this.e = ro4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, hyg.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(oo6.M0(2131750624, null));
        linearLayout.addView(textView, hyg.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(oo6.M0(2131750617, null));
        linearLayout.addView(textView2, hyg.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, hyg.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(oo6.M0(2131750624, null) + ", " + oo6.M0(2131750617, null));
        setOnClickListener(new ok3(this, (byte) 17));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(dh6 dh6Var, Context context, bqd bqdVar) {
        super(context);
        this.e = dh6Var;
        this.d = bqdVar;
        this.c = new z09(fqd.uk, fqd.vk, -1, -1, bqdVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
