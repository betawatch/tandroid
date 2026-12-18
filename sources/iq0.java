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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iq0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public iq0(nb1 nb1Var, Context context, js4 js4Var) {
        super(context);
        addView(js4Var, zdf.c(-1.0f, -1));
        this.d = js4Var;
        ei9 ei9Var = new ei9(context);
        this.e = ei9Var;
        ei9Var.f(R.raw.utyan_call, v18.u1, v18.u1, null);
        ei9Var.setAutoRepeat(false);
        addView(ei9Var, zdf.d(v18.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        ei9Var.setOnClickListener(new o91(this, (byte) 2));
        TextView textView = new TextView(context);
        this.b = textView;
        wz8.y(textView, j6c.A6, null, null, 2131748381);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        addView(textView, zdf.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = on6.a0(null, null, 2131748380, Integer.valueOf(nb1Var.getMessagesController().q4.G3.f()));
        if (cm.R1() && !cm.Q1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        m7c.X(textView2, j6c.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView2, zdf.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        js4Var.setAlpha(0.0f);
        ei9Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = on6.a0;
        textView.setLayoutParams(zdf.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((ei9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((js4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        ei9 ei9Var = (ei9) this.e;
        ei9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((js4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        ei9Var.d();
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
                f6c f6cVar = (f6c) obj2;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.T) {
                    paint.setColor(j6c.u0(j6c.U6, f6cVar));
                } else if (limitPreviewView.g0 || limitPreviewView.V) {
                    paint.setColor(j6c.u0(j6c.c6, f6cVar));
                } else {
                    paint.setColor(j6c.u0(j6c.Y6, f6cVar));
                }
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), ((kq0) ((xh0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.V ? limitPreviewView.O : limitPreviewView.e() ? (Paint) obj3 : q09.d().e();
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    p09 p09Var = limitPreviewView.I;
                    if (p09Var != null) {
                        e = p09Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.J;
                        p09Var.a();
                        Matrix matrix = p09Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        p09Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        q09 d = q09.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    q09 d2 = q09.d();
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
                        cm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        cm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(cm.P, cm.M(6.0f), cm.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj3;
                paint2.setColor(j6c.u0(j6c.rj, (f6c) obj2));
                t3b t3bVar = ((dg6) this.e).d;
                canvas.drawLine(cm.M(18.0f), getHeight() / 2.0f, t3bVar.getLeft() - cm.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(cm.M(20.0f) + t3bVar.getRight(), getHeight() / 2.0f, getWidth() - cm.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = cm.P;
                rectF2.set(t3bVar.getLeft() - cm.M(15.0f), ((t3bVar.getBottom() + t3bVar.getTop()) - cm.M(30.0f)) / 2.0f, cm.M(15.0f) + t3bVar.getRight(), (cm.M(30.0f) + (t3bVar.getBottom() + t3bVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                p09 p09Var2 = (p09) obj;
                p09Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, cm.M(15.0f), cm.M(15.0f), p09Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj3;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    int measuredHeight3 = photoViewer.r0.getVisibility() == 0 ? getMeasuredHeight() - cm.M(48.0f) : 0;
                    int i = photoViewer.g2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(cm.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), ((kq0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                f6c f6cVar = (f6c) this.d;
                zb5 zb5Var = (zb5) this.b;
                zb5 zb5Var2 = (zb5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                n23 n23Var = (n23) this.e;
                int i = (int) n23Var.R1.f;
                if (view == n23Var.b2 && i > 0) {
                    zb5Var2.setBounds(0, cm.M(40.0f), getWidth(), cm.M(48.0f));
                    int i2 = j6c.b5;
                    zb5Var2.b(j6c.u0(i2, f6cVar));
                    zb5Var2.draw(canvas);
                    int M = cm.M(48.0f) + i;
                    zb5Var.setBounds(0, M - cm.M(8.0f), getWidth(), M);
                    zb5Var.b(j6c.u0(i2, f6cVar));
                    zb5Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = j6c.A6;
        wn4 wn4Var = (wn4) this.e;
        int u0 = j6c.u0(i, wn4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = j6c.s6;
        f6c f6cVar = wn4Var.a;
        textView.setTextColor(j6c.u0(i2, f6cVar));
        setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.W0.getVisibility() == 0 ? cm.M(63.0f) : 0)) - photoViewer.L0.getMeasuredWidth()) / 2;
                    y6c y6cVar = photoViewer.L0;
                    y6cVar.layout(M, y6cVar.getTop(), photoViewer.L0.getMeasuredWidth() + M, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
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
                ko koVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                no3 no3Var = limitPreviewView.k0;
                no3 no3Var2 = limitPreviewView.j0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    no3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(no3Var2.getMeasuredWidth(), limitPreviewView.R.getMeasuredWidth() + cm.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + cm.M(24.0f) : 0));
                    no3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.P ? 0.0f : no3Var2.getMeasuredWidth() - cm.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.P ? 0.0f : no3Var.getMeasuredWidth() - cm.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(no3Var.getMeasuredWidth(), (limitPreviewView.S.getMeasuredWidth() + cm.M(24.0f)) + (koVar.getVisibility() == 0 ? cm.M(24.0f) + koVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        no3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        no3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams()).rightMargin = photoViewer.W0.getVisibility() == 0 ? cm.M(63.0f) : 0;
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
                yq8 yq8Var = photoViewer.Y1;
                if (yq8Var != null && yq8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.I7[0] * f);
                }
                zq8 zq8Var = photoViewer.Z1;
                if (zq8Var != null && zq8Var.getVisibility() != 8) {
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
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                la6 la6Var = photoViewer.b2;
                if (la6Var != null) {
                    la6Var.setTranslationY(f);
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
    public iq0(LimitPreviewView limitPreviewView, Context context, f6c f6cVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = f6cVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public iq0(Activity activity, e4d e4dVar) {
        super(activity);
        this.d = new ri9[5];
        setWillNotDraw(false);
        gfa gfaVar = new gfa(activity, e4dVar);
        this.c = gfaVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        gfaVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((ri9[]) this.d)[i] = new ri9(activity);
            ((ri9[]) this.d)[i].setAllStarsProvider(new td8(this, (byte) 27));
            ri9 ri9Var = ((ri9[]) this.d)[i];
            ri9Var.d = new kk8((Object) this, (Object) activity, (byte) 21);
            ri9Var.f = i;
            ((FrameLayout) this.b).addView(ri9Var, zdf.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((gfa) this.c, zdf.d(v18.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, zdf.d(v18.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq0(n23 n23Var, f6c f6cVar, Context context) {
        super(context);
        this.e = n23Var;
        this.d = f6cVar;
        this.c = new zb5(2);
        this.b = new zb5(8);
    }

    public iq0(Context context, f6c f6cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        wz8.w(textView, 1, 20.0f);
        textView.setGravity(on6.a0 ? 5 : 3);
        m7c.X(textView, j6c.d5, f6cVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        af0 af0Var = new af0(false);
        this.d = af0Var;
        imageView.setImageDrawable(af0Var);
        af0Var.a(-1);
        addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new b19(this, (byte) 12));
        a(true);
        setMinimumHeight(cm.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq0(kq0 kq0Var, Context context) {
        super(context);
        this.e = kq0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, zdf.e(-2, -2, 1));
        addView(textView, zdf.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        setMinimumWidth(cm.M(100.0f));
        int M = cm.M(10.0f);
        int o = lq2.o(-16777216, 80);
        setBackground(j6c.g0(M, M, M, M, 0, o, o));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq0(wn4 wn4Var, Context context) {
        super(context);
        this.e = wn4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, zdf.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(on6.M0(2131750660, null));
        linearLayout.addView(textView, zdf.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(on6.M0(2131750653, null));
        linearLayout.addView(textView2, zdf.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, zdf.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(on6.M0(2131750660, null) + ", " + on6.M0(2131750653, null));
        setOnClickListener(new kk3(this, (byte) 16));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq0(dg6 dg6Var, Context context, f6c f6cVar) {
        super(context);
        this.e = dg6Var;
        this.d = f6cVar;
        this.c = new p09(j6c.uk, j6c.vk, -1, -1, f6cVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
