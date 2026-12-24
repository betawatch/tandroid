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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qp0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public qp0(ta1 ta1Var, Context context, po4 po4Var) {
        super(context);
        addView(po4Var, n6f.c(-1.0f, -1));
        this.d = po4Var;
        fd9 fd9Var = new fd9(context);
        this.e = fd9Var;
        fd9Var.f(R.raw.utyan_call, xw7.u1, xw7.u1, null);
        fd9Var.setAutoRepeat(false);
        addView(fd9Var, n6f.d(xw7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        fd9Var.setOnClickListener(new u81(this, (byte) 2));
        TextView textView = new TextView(context);
        this.b = textView;
        vu8.y(textView, p0c.A6, null, null, 2131748368);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        addView(textView, n6f.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = wi6.a0(null, null, 2131748367, Integer.valueOf(ta1Var.getMessagesController().n4.L3.f()));
        if (bm.S1() && !bm.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        r1c.X(textView2, p0c.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, n6f.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        po4Var.setAlpha(0.0f);
        fd9Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = wi6.a0;
        textView.setLayoutParams(n6f.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((fd9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((po4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        fd9 fd9Var = (fd9) this.e;
        fd9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((po4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        fd9Var.d();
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
                k0c k0cVar = (k0c) obj2;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.Q) {
                    paint.setColor(p0c.u0(p0c.U6, k0cVar));
                } else if (limitPreviewView.d0 || limitPreviewView.S) {
                    paint.setColor(p0c.u0(p0c.c6, k0cVar));
                } else {
                    paint.setColor(p0c.u0(p0c.Y6, k0cVar));
                }
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), ((sp0) ((mh0) limitPreviewView.f0).b).w0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.S ? limitPreviewView.L : limitPreviewView.e() ? (Paint) obj3 : pv8.d().e();
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    ov8 ov8Var = limitPreviewView.F;
                    if (ov8Var != null) {
                        e = ov8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.G;
                        ov8Var.a();
                        Matrix matrix = ov8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        ov8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        pv8 d = pv8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    pv8 d2 = pv8.d();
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
                        bm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        bm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(bm.P, bm.M(6.0f), bm.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj3;
                paint2.setColor(p0c.u0(p0c.rj, (k0c) obj2));
                xxa xxaVar = ((lb6) this.e).d;
                canvas.drawLine(bm.M(18.0f), getHeight() / 2.0f, xxaVar.getLeft() - bm.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(bm.M(20.0f) + xxaVar.getRight(), getHeight() / 2.0f, getWidth() - bm.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = bm.P;
                rectF2.set(xxaVar.getLeft() - bm.M(15.0f), ((xxaVar.getBottom() + xxaVar.getTop()) - bm.M(30.0f)) / 2.0f, bm.M(15.0f) + xxaVar.getRight(), (bm.M(30.0f) + (xxaVar.getBottom() + xxaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                ov8 ov8Var2 = (ov8) obj;
                ov8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, bm.M(15.0f), bm.M(15.0f), ov8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj3;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    int measuredHeight3 = photoViewer.o0.getVisibility() == 0 ? getMeasuredHeight() - bm.M(48.0f) : 0;
                    int i = photoViewer.d2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(bm.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), ((sp0) this.e).w0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                k0c k0cVar = (k0c) this.d;
                t75 t75Var = (t75) this.b;
                t75 t75Var2 = (t75) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                f13 f13Var = (f13) this.e;
                int i = (int) f13Var.O1.f;
                if (view == f13Var.Y1 && i > 0) {
                    t75Var2.setBounds(0, bm.M(40.0f), getWidth(), bm.M(48.0f));
                    int i2 = p0c.b5;
                    t75Var2.b(p0c.u0(i2, k0cVar));
                    t75Var2.draw(canvas);
                    int M = bm.M(48.0f) + i;
                    t75Var.setBounds(0, M - bm.M(8.0f), getWidth(), M);
                    t75Var.b(p0c.u0(i2, k0cVar));
                    t75Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = p0c.A6;
        ck4 ck4Var = (ck4) this.e;
        int u0 = p0c.u0(i, ck4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = p0c.s6;
        k0c k0cVar = ck4Var.a;
        textView.setTextColor(p0c.u0(i2, k0cVar));
        setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.T0.getVisibility() == 0 ? bm.M(63.0f) : 0)) - photoViewer.I0.getMeasuredWidth()) / 2;
                    d1c d1cVar = photoViewer.I0;
                    d1cVar.layout(M, d1cVar.getTop(), photoViewer.I0.getMeasuredWidth() + M, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                jo joVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                zl3 zl3Var = limitPreviewView.h0;
                zl3 zl3Var2 = limitPreviewView.g0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    zl3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(zl3Var2.getMeasuredWidth(), limitPreviewView.O.getMeasuredWidth() + bm.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + bm.M(24.0f) : 0));
                    zl3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.M ? 0.0f : zl3Var2.getMeasuredWidth() - bm.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.M ? 0.0f : zl3Var.getMeasuredWidth() - bm.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(zl3Var.getMeasuredWidth(), (limitPreviewView.P.getMeasuredWidth() + bm.M(24.0f)) + (joVar.getVisibility() == 0 ? bm.M(24.0f) + joVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        zl3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        zl3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams()).rightMargin = photoViewer.T0.getVisibility() == 0 ? bm.M(63.0f) : 0;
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
                FrameLayout frameLayout = photoViewer.Y7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.Y7.setAlpha(f);
                }
                yl8 yl8Var = photoViewer.V1;
                if (yl8Var != null && yl8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.F7[0] * f);
                }
                zl8 zl8Var = photoViewer.W1;
                if (zl8Var != null && zl8Var.getVisibility() != 8) {
                    photoViewer.W1.setAlpha(f * photoViewer.G7[0]);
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
                FrameLayout frameLayout = photoViewer.Y7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.Y7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                bm6 bm6Var = photoViewer.Y1;
                if (bm6Var != null) {
                    bm6Var.setTranslationY(f);
                }
                TextView textView = photoViewer.a8;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.a8.setTranslationY(f);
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
                FrameLayout frameLayout = photoViewer.Y7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.Y7.setVisibility(i == 0 ? 0 : 4);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(LimitPreviewView limitPreviewView, Context context, k0c k0cVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = k0cVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public qp0(Activity activity, dxc dxcVar) {
        super(activity);
        this.d = new rd9[5];
        setWillNotDraw(false);
        k9a k9aVar = new k9a(activity, dxcVar);
        this.c = k9aVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        k9aVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((rd9[]) this.d)[i] = new rd9(activity);
            ((rd9[]) this.d)[i].setAllStarsProvider(new e78(this, (byte) 28));
            rd9 rd9Var = ((rd9[]) this.d)[i];
            rd9Var.d = new if8((Object) this, (Object) activity, (byte) 21);
            rd9Var.f = i;
            ((FrameLayout) this.b).addView(rd9Var, n6f.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((k9a) this.c, n6f.d(xw7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, n6f.d(xw7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(f13 f13Var, k0c k0cVar, Context context) {
        super(context);
        this.e = f13Var;
        this.d = k0cVar;
        this.c = new t75(2);
        this.b = new t75(8);
    }

    public qp0(Context context, k0c k0cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        vu8.w(textView, 1, 20.0f);
        textView.setGravity(wi6.a0 ? 5 : 3);
        r1c.X(textView, p0c.d5, k0cVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        pe0 pe0Var = new pe0(false);
        this.d = pe0Var;
        imageView.setImageDrawable(pe0Var);
        pe0Var.a(-1);
        addView(imageView, n6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new aw8(this, (byte) 12));
        a(true);
        setMinimumHeight(bm.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(sp0 sp0Var, Context context) {
        super(context);
        this.e = sp0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, n6f.e(-2, -2, 1));
        addView(textView, n6f.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        setMinimumWidth(bm.M(100.0f));
        int M = bm.M(10.0f);
        int p = fp2.p(-16777216, 80);
        setBackground(p0c.h0(M, M, M, M, 0, p, p));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(ck4 ck4Var, Context context) {
        super(context);
        this.e = ck4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, n6f.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(wi6.M0(2131750657, null));
        linearLayout.addView(textView, n6f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(wi6.M0(2131750650, null));
        linearLayout.addView(textView2, n6f.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, n6f.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(wi6.M0(2131750657, null) + ", " + wi6.M0(2131750650, null));
        setOnClickListener(new th3(this, (byte) 16));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(lb6 lb6Var, Context context, k0c k0cVar) {
        super(context);
        this.e = lb6Var;
        this.d = k0cVar;
        this.c = new ov8(p0c.uk, p0c.vk, -1, -1, k0cVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
