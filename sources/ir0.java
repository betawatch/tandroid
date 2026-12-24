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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ir0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public ir0(mc1 mc1Var, Context context, pt4 pt4Var) {
        super(context);
        addView(pt4Var, mgf.c(-1.0f, -1));
        this.d = pt4Var;
        yj9 yj9Var = new yj9(context);
        this.e = yj9Var;
        yj9Var.f(R.raw.utyan_call, j38.u1, j38.u1, null);
        yj9Var.setAutoRepeat(false);
        addView(yj9Var, mgf.d(j38.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        yj9Var.setOnClickListener(new z91(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        j19.y(textView, l8c.A6, null, null, 2131748335);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        addView(textView, mgf.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = xo6.a0(null, null, 2131748334, Integer.valueOf(mc1Var.getMessagesController().r4.L3.f()));
        if (cn.S1() && !cn.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        n9c.X(textView2, l8c.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, mgf.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        pt4Var.setAlpha(0.0f);
        yj9Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = xo6.a0;
        textView.setLayoutParams(mgf.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((yj9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((pt4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        yj9 yj9Var = (yj9) this.e;
        yj9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((pt4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        yj9Var.d();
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
                h8c h8cVar = (h8c) obj2;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.T) {
                    paint.setColor(l8c.u0(l8c.U6, h8cVar));
                } else if (limitPreviewView.g0 || limitPreviewView.V) {
                    paint.setColor(l8c.u0(l8c.c6, h8cVar));
                } else {
                    paint.setColor(l8c.u0(l8c.Y6, h8cVar));
                }
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), ((kr0) ((wg0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.V ? limitPreviewView.O : limitPreviewView.e() ? (Paint) obj3 : d29.d().e();
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    c29 c29Var = limitPreviewView.I;
                    if (c29Var != null) {
                        e = c29Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.J;
                        c29Var.a();
                        Matrix matrix = c29Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        c29Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        d29 d = d29.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    d29 d2 = d29.d();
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
                        cn.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        cn.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(cn.P, cn.M(6.0f), cn.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj3;
                paint2.setColor(l8c.u0(l8c.rj, (h8c) obj2));
                p5b p5bVar = ((mh6) this.e).d;
                canvas.drawLine(cn.M(18.0f), getHeight() / 2.0f, p5bVar.getLeft() - cn.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(cn.M(20.0f) + p5bVar.getRight(), getHeight() / 2.0f, getWidth() - cn.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = cn.P;
                rectF2.set(p5bVar.getLeft() - cn.M(15.0f), ((p5bVar.getBottom() + p5bVar.getTop()) - cn.M(30.0f)) / 2.0f, cn.M(15.0f) + p5bVar.getRight(), (cn.M(30.0f) + (p5bVar.getBottom() + p5bVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                c29 c29Var2 = (c29) obj;
                c29Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, cn.M(15.0f), cn.M(15.0f), c29Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj3;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    int measuredHeight3 = photoViewer.r0.getVisibility() == 0 ? getMeasuredHeight() - cn.M(48.0f) : 0;
                    int i = photoViewer.g2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(cn.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), ((kr0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                h8c h8cVar = (h8c) this.d;
                id5 id5Var = (id5) this.b;
                id5 id5Var2 = (id5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                p33 p33Var = (p33) this.e;
                int i = (int) p33Var.R1.f;
                if (view == p33Var.b2 && i > 0) {
                    id5Var2.setBounds(0, cn.M(40.0f), getWidth(), cn.M(48.0f));
                    int i2 = l8c.b5;
                    id5Var2.b(l8c.u0(i2, h8cVar));
                    id5Var2.draw(canvas);
                    int M = cn.M(48.0f) + i;
                    id5Var.setBounds(0, M - cn.M(8.0f), getWidth(), M);
                    id5Var.b(l8c.u0(i2, h8cVar));
                    id5Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = l8c.A6;
        bp4 bp4Var = (bp4) this.e;
        int u0 = l8c.u0(i, bp4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = l8c.s6;
        h8c h8cVar = bp4Var.a;
        textView.setTextColor(l8c.u0(i2, h8cVar));
        setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.W0.getVisibility() == 0 ? cn.M(63.0f) : 0)) - photoViewer.L0.getMeasuredWidth()) / 2;
                    z8c z8cVar = photoViewer.L0;
                    z8cVar.layout(M, z8cVar.getTop(), photoViewer.L0.getMeasuredWidth() + M, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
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
                kp kpVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                sp3 sp3Var = limitPreviewView.k0;
                sp3 sp3Var2 = limitPreviewView.j0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    sp3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(sp3Var2.getMeasuredWidth(), limitPreviewView.R.getMeasuredWidth() + cn.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + cn.M(24.0f) : 0));
                    sp3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.P ? 0.0f : sp3Var2.getMeasuredWidth() - cn.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.P ? 0.0f : sp3Var.getMeasuredWidth() - cn.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(sp3Var.getMeasuredWidth(), (limitPreviewView.S.getMeasuredWidth() + cn.M(24.0f)) + (kpVar.getVisibility() == 0 ? cn.M(24.0f) + kpVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        sp3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        sp3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams()).rightMargin = photoViewer.W0.getVisibility() == 0 ? cn.M(63.0f) : 0;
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
                ms8 ms8Var = photoViewer.Y1;
                if (ms8Var != null && ms8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.I7[0] * f);
                }
                ns8 ns8Var = photoViewer.Z1;
                if (ns8Var != null && ns8Var.getVisibility() != 8) {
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
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                if6 if6Var = photoViewer.b2;
                if (if6Var != null) {
                    if6Var.setTranslationY(f);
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
    public ir0(LimitPreviewView limitPreviewView, Context context, h8c h8cVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = h8cVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public ir0(Activity activity, o6d o6dVar) {
        super(activity);
        this.d = new mk9[5];
        byte b = 0;
        setWillNotDraw(false);
        wga wgaVar = new wga(activity, o6dVar);
        this.c = wgaVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        wgaVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((mk9[]) this.d)[i] = new mk9(activity);
            ((mk9[]) this.d)[i].setAllStarsProvider(new jk9(this, b));
            mk9 mk9Var = ((mk9[]) this.d)[i];
            mk9Var.d = new ol8((Object) this, (Object) activity, (byte) 22);
            mk9Var.f = i;
            ((FrameLayout) this.b).addView(mk9Var, mgf.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((wga) this.c, mgf.d(j38.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, mgf.d(j38.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(p33 p33Var, h8c h8cVar, Context context) {
        super(context);
        this.e = p33Var;
        this.d = h8cVar;
        this.c = new id5(2);
        this.b = new id5(8);
    }

    public ir0(Context context, h8c h8cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        j19.w(textView, 1, 20.0f);
        textView.setGravity(xo6.a0 ? 5 : 3);
        n9c.X(textView, l8c.d5, h8cVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ag0 ag0Var = new ag0(false);
        this.d = ag0Var;
        imageView.setImageDrawable(ag0Var);
        ag0Var.a(-1);
        addView(imageView, mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new h29(this, (byte) 13));
        a(true);
        setMinimumHeight(cn.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(kr0 kr0Var, Context context) {
        super(context);
        this.e = kr0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, mgf.e(-2, -2, 1));
        addView(textView, mgf.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        setMinimumWidth(cn.M(100.0f));
        int M = cn.M(10.0f);
        int p = or2.p(-16777216, 80);
        setBackground(l8c.h0(M, M, M, M, 0, p, p));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(bp4 bp4Var, Context context) {
        super(context);
        this.e = bp4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, mgf.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(xo6.M0(2131750624, null));
        linearLayout.addView(textView, mgf.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(xo6.M0(2131750617, null));
        linearLayout.addView(textView2, mgf.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, mgf.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(xo6.M0(2131750624, null) + ", " + xo6.M0(2131750617, null));
        setOnClickListener(new xk3(this, (byte) 17));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(mh6 mh6Var, Context context, h8c h8cVar) {
        super(context);
        this.e = mh6Var;
        this.d = h8cVar;
        this.c = new c29(l8c.uk, l8c.vk, -1, -1, h8cVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
