// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class up0 extends FrameLayout {
    public final /* synthetic */ byte a = 8;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public up0(Context context) {
        super(context);
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        vf0Var.getImageReceiver().o0(pm.M(8.0f));
        addView(vf0Var, f2i.d(100, 100.0f, md6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        int i = eve.A6;
        fwe.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(pm.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z = md6.a0;
        addView(textView, f2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        fwe.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z2 = md6.a0;
        addView(textView2, f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.d = textView3;
        fwe.X(textView3, eve.t6, null);
        qm8.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z3 = md6.a0;
        addView(textView3, f2i.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = md6.a0;
        textView.setLayoutParams(f2i.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(String str, String str2, scd scdVar, String str3, Object obj) {
        int min;
        vf0 vf0Var = (vf0) this.e;
        TextView textView = (TextView) this.b;
        textView.setText(str);
        TextView textView2 = (TextView) this.c;
        textView2.setText(str2);
        TextView textView3 = (TextView) this.d;
        textView3.setText(str3);
        if (pm.S1()) {
            min = pm.S0();
        } else {
            Point point = pm.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - pm.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        if (scdVar == null || !scdVar.mime_type.startsWith("image/")) {
            textView.setLayoutParams(f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            vf0Var.setVisibility(8);
            return;
        }
        boolean z = md6.a0;
        textView.setLayoutParams(f2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = md6.a0;
        textView2.setLayoutParams(f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = md6.a0;
        textView3.setLayoutParams(f2i.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        vf0Var.setVisibility(0);
        Locale locale = Locale.US;
        vf0Var.getImageReceiver().X(vo5.p(k6g.c(scdVar)), vd4.p(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void c(wec wecVar, String str) {
        b(wecVar.title, wecVar.description, wecVar.webPhoto, str, wecVar);
    }

    public final void d(qqd qqdVar, String str) {
        b(qqdVar.title, qqdVar.description, qqdVar.photo, str, qqdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float globalXOffset;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float globalXOffset2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                ave aveVar = (ave) obj2;
                Paint paint = (Paint) obj3;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.T) {
                    paint.setColor(eve.u0(eve.U6, aveVar));
                } else if (limitPreviewView.g0 || limitPreviewView.V) {
                    paint.setColor(eve.u0(eve.c6, aveVar));
                } else {
                    paint.setColor(eve.u0(eve.Y6, aveVar));
                }
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), ((wp0) ((tf0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.V ? limitPreviewView.O : limitPreviewView.e() ? (Paint) obj : kn8.d().e();
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    jn8 jn8Var = limitPreviewView.I;
                    if (jn8Var != null) {
                        e = jn8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.J;
                        jn8Var.a();
                        Matrix matrix = jn8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        jn8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        kn8 d = kn8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    kn8 d2 = kn8.d();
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
                        pm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        pm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(pm.P, pm.M(6.0f), pm.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj;
                paint2.setColor(eve.u0(eve.rj, (ave) obj2));
                nka nkaVar = ((p56) this.e).d;
                canvas.drawLine(pm.M(18.0f), getHeight() / 2.0f, nkaVar.getLeft() - pm.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(pm.M(20.0f) + nkaVar.getRight(), getHeight() / 2.0f, getWidth() - pm.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = pm.P;
                rectF2.set(nkaVar.getLeft() - pm.M(15.0f), ((nkaVar.getBottom() + nkaVar.getTop()) - pm.M(30.0f)) / 2.0f, pm.M(15.0f) + nkaVar.getRight(), (pm.M(30.0f) + (nkaVar.getBottom() + nkaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                jn8 jn8Var2 = (jn8) obj3;
                jn8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, pm.M(15.0f), pm.M(15.0f), jn8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
            case 8:
            case 9:
            default:
                super.dispatchDraw(canvas);
                break;
            case 7:
                LinearGradient linearGradient = (LinearGradient) obj;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj3;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    int measuredHeight3 = photoViewer.r0.getVisibility() == 0 ? getMeasuredHeight() - pm.M(48.0f) : 0;
                    int i = photoViewer.g2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(pm.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
            case 10:
                Paint paint4 = (Paint) obj3;
                paint4.setColor(eve.u0(eve.b5, (ave) obj2));
                q6b q6bVar = (q6b) this.e;
                float max = Math.max(0.0f, q6bVar.z0());
                un unVar = (un) obj;
                float V1 = pm.V1(max, 0.0f, unVar.e(max < ((float) pm.m)));
                RectF rectF3 = pm.P;
                rectF3.set(q6bVar.v0, V1, getWidth() - q6bVar.v0, pm.M(14.0f) + getHeight());
                float M = (1.0f - unVar.c) * pm.M(14.0f);
                canvas.drawRoundRect(rectF3, M, M, paint4);
                q6bVar.p1.setTranslationY(Math.max(pm.M(8.0f) + pm.m, pm.M(14.0f) + V1));
                canvas.save();
                canvas.clipRect(q6bVar.v0, pm.M(14.0f) + pm.m, getWidth() - q6bVar.v0, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 10:
                float y = motionEvent.getY();
                q6b q6bVar = (q6b) this.e;
                if (y >= q6bVar.z0()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                q6bVar.dismiss();
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), ((wp0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                ave aveVar = (ave) this.d;
                j45 j45Var = (j45) this.b;
                j45 j45Var2 = (j45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                zx2 zx2Var = (zx2) this.e;
                int i = (int) zx2Var.R1.f;
                if (view == zx2Var.b2 && i > 0) {
                    j45Var2.setBounds(0, pm.M(40.0f), getWidth(), pm.M(48.0f));
                    int i2 = eve.b5;
                    j45Var2.b(eve.u0(i2, aveVar));
                    j45Var2.draw(canvas);
                    int M = pm.M(48.0f) + i;
                    j45Var.setBounds(0, M - pm.M(8.0f), getWidth(), M);
                    j45Var.b(eve.u0(i2, aveVar));
                    j45Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void f() {
        ((p39) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((fl4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void g() {
        p39 p39Var = (p39) this.e;
        p39Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((fl4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        p39Var.d();
    }

    public final void h() {
        int i = eve.A6;
        yg4 yg4Var = (yg4) this.e;
        int u0 = eve.u0(i, yg4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = eve.s6;
        ave aveVar = yg4Var.a;
        textView.setTextColor(eve.u0(i2, aveVar));
        setBackground(eve.d0(eve.u0(eve.c6, aveVar), 2, -1));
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
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (photoViewer.L0.getVisibility() != 8) {
                    int M = (((i3 - i) - (photoViewer.W0.getVisibility() == 0 ? pm.M(63.0f) : 0)) - photoViewer.L0.getMeasuredWidth()) / 2;
                    rve rveVar = photoViewer.L0;
                    rveVar.layout(M, rveVar.getTop(), photoViewer.L0.getMeasuredWidth() + M, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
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
        up0 up0Var;
        int i3;
        int i4 = 0;
        switch (this.a) {
            case 4:
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                xo xoVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                qj3 qj3Var = limitPreviewView.k0;
                qj3 qj3Var2 = limitPreviewView.j0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    qj3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(qj3Var2.getMeasuredWidth(), limitPreviewView.R.getMeasuredWidth() + pm.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + pm.M(24.0f) : 0));
                    qj3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.P ? 0.0f : qj3Var2.getMeasuredWidth() - pm.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.P ? 0.0f : qj3Var.getMeasuredWidth() - pm.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i5 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(qj3Var.getMeasuredWidth(), (limitPreviewView.S.getMeasuredWidth() + pm.M(24.0f)) + (xoVar.getVisibility() == 0 ? pm.M(24.0f) + xoVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i5;
                        qj3Var2.measure(View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        qj3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    setMeasuredDimension(size, size2);
                    break;
                }
            case 5:
            case 8:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                TextView textView2 = (TextView) this.c;
                if (((vf0) this.e).getVisibility() != 8) {
                    i4 = View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_30);
                    up0Var = this;
                    i3 = i;
                } else {
                    up0Var = this;
                    i3 = i;
                    up0Var.measureChildWithMargins(textView2, i3, 0, i2, 0);
                    ((FrameLayout.LayoutParams) ((TextView) up0Var.d).getLayoutParams()).topMargin = pm.M(3.0f) + textView2.getMeasuredHeight() + pm.M(33.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                ((FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams()).rightMargin = photoViewer.W0.getVisibility() == 0 ? pm.M(63.0f) : 0;
                super.onMeasure(i, i2);
                break;
            case 9:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 7:
                super.setAlpha(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setAlpha(f);
                }
                be8 be8Var = photoViewer.Y1;
                if (be8Var != null && be8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.M7[0] * f);
                }
                ce8 ce8Var = photoViewer.Z1;
                if (ce8Var != null && ce8Var.getVisibility() != 8) {
                    photoViewer.Z1.setAlpha(f * photoViewer.N7[0]);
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
            case 7:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * b50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                ks5 ks5Var = photoViewer.b2;
                if (ks5Var != null) {
                    ks5Var.setTranslationY(f);
                }
                TextView textView = photoViewer.h8;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.h8.setTranslationY(f);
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
            case 7:
                super.setVisibility(i);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setVisibility(i == 0 ? 0 : 4);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    public up0(Activity activity, isf isfVar) {
        super(activity);
        byte b = 5;
        this.d = new c49[5];
        setWillNotDraw(false);
        ey9 ey9Var = new ey9(activity, isfVar);
        this.c = ey9Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        ey9Var.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((c49[]) this.d)[i] = new c49(activity);
            ((c49[]) this.d)[i].setAllStarsProvider(new jx8(this, b));
            c49 c49Var = ((c49[]) this.d)[i];
            c49Var.d = new n78((Object) this, (Object) activity, (byte) 23);
            c49Var.f = i;
            ((FrameLayout) this.b).addView(c49Var, f2i.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((ey9) this.c, f2i.d(jq7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, f2i.d(jq7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public up0(fa1 fa1Var, Context context, fl4 fl4Var) {
        super(context);
        addView(fl4Var, f2i.c(-1.0f, -1));
        this.d = fl4Var;
        p39 p39Var = new p39(context);
        this.e = p39Var;
        p39Var.f(R.raw.utyan_call, jq7.u1, jq7.u1, null);
        p39Var.setAutoRepeat(false);
        addView(p39Var, f2i.d(jq7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        p39Var.setOnClickListener(new x71(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        qm8.y(textView, eve.A6, null, null, 2131748305);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        addView(textView, f2i.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = md6.a0(null, null, 2131748304, Integer.valueOf(fa1Var.getMessagesController().r4.O3.f()));
        if (pm.S1() && !pm.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        fwe.X(textView2, eve.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, f2i.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        fl4Var.setAlpha(0.0f);
        p39Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(LimitPreviewView limitPreviewView, Context context, ave aveVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = aveVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(zx2 zx2Var, ave aveVar, Context context) {
        super(context);
        this.e = zx2Var;
        this.d = aveVar;
        this.c = new j45(2);
        this.b = new j45(8);
    }

    public up0(Context context, ave aveVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        qm8.w(textView, 1, 20.0f);
        textView.setGravity(md6.a0 ? 5 : 3);
        fwe.X(textView, eve.d5, aveVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ye0 ye0Var = new ye0(false);
        this.d = ye0Var;
        imageView.setImageDrawable(ye0Var);
        ye0Var.a(-1);
        addView(imageView, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new cl8(this, (byte) 14));
        a(true);
        setMinimumHeight(pm.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(wp0 wp0Var, Context context) {
        super(context);
        this.e = wp0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, f2i.e(-2, -2, 1));
        addView(textView, f2i.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        setMinimumWidth(pm.M(100.0f));
        int M = pm.M(10.0f);
        int p = im2.p(-16777216, 80);
        setBackground(eve.h0(M, M, M, M, 0, p, p));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(yg4 yg4Var, Context context) {
        super(context);
        this.e = yg4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, f2i.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(md6.M0(2131750624, null));
        linearLayout.addView(textView, f2i.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(md6.M0(2131750617, null));
        linearLayout.addView(textView2, f2i.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, f2i.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(md6.M0(2131750624, null) + ", " + md6.M0(2131750617, null));
        setOnClickListener(new af3(this, (byte) 17));
        h();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(p56 p56Var, Context context, ave aveVar) {
        super(context);
        this.e = p56Var;
        this.d = aveVar;
        this.c = new jn8(eve.uk, eve.vk, -1, -1, aveVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(q6b q6bVar, Context context, ave aveVar) {
        super(context);
        this.e = q6bVar;
        this.d = aveVar;
        this.c = new Paint(1);
        this.b = new un(this, 0L, 350L, q33.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
