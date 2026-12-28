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
import android.view.MotionEvent;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fq0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public fq0(za1 za1Var, Context context, kp4 kp4Var) {
        super(context);
        addView(kp4Var, nqh.c(-1.0f, -1));
        this.d = kp4Var;
        sa9 sa9Var = new sa9(context);
        this.e = sa9Var;
        sa9Var.f(R.raw.utyan_call, yv7.u1, yv7.u1, null);
        sa9Var.setAutoRepeat(false);
        addView(sa9Var, nqh.d(yv7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        sa9Var.setOnClickListener(new o81(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        vs8.y(textView, aje.A6, null, null, 2131748338);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        addView(textView, nqh.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = ki6.a0(null, null, 2131748337, Integer.valueOf(za1Var.getMessagesController().r4.M3.f()));
        if (nm.S1() && !nm.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        cke.X(textView2, aje.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView2, nqh.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        kp4Var.setAlpha(0.0f);
        sa9Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new q8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = ki6.a0;
        textView.setLayoutParams(nqh.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((sa9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((kp4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        sa9 sa9Var = (sa9) this.e;
        sa9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((kp4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        sa9Var.d();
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
                wie wieVar = (wie) obj2;
                Paint paint = (Paint) obj3;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.T) {
                    paint.setColor(aje.u0(aje.U6, wieVar));
                } else if (limitPreviewView.g0 || limitPreviewView.V) {
                    paint.setColor(aje.u0(aje.c6, wieVar));
                } else {
                    paint.setColor(aje.u0(aje.Y6, wieVar));
                }
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), ((hq0) ((ag0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.V ? limitPreviewView.O : limitPreviewView.e() ? (Paint) obj : pt8.d().e();
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    ot8 ot8Var = limitPreviewView.I;
                    if (ot8Var != null) {
                        e = ot8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.J;
                        ot8Var.a();
                        Matrix matrix = ot8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        ot8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        pt8 d = pt8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    pt8 d2 = pt8.d();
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
                        nm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        nm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(nm.P, nm.M(6.0f), nm.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj;
                paint2.setColor(aje.u0(aje.rj, (wie) obj2));
                hua huaVar = ((bb6) this.e).d;
                canvas.drawLine(nm.M(18.0f), getHeight() / 2.0f, huaVar.getLeft() - nm.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(nm.M(20.0f) + huaVar.getRight(), getHeight() / 2.0f, getWidth() - nm.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = nm.P;
                rectF2.set(huaVar.getLeft() - nm.M(15.0f), ((huaVar.getBottom() + huaVar.getTop()) - nm.M(30.0f)) / 2.0f, nm.M(15.0f) + huaVar.getRight(), (nm.M(30.0f) + (huaVar.getBottom() + huaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                ot8 ot8Var2 = (ot8) obj3;
                ot8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, nm.M(15.0f), nm.M(15.0f), ot8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj3;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    int measuredHeight3 = photoViewer.r0.getVisibility() == 0 ? getMeasuredHeight() - nm.M(48.0f) : 0;
                    int i = photoViewer.g2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(nm.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                paint4.setColor(aje.u0(aje.b5, (wie) obj2));
                jhb jhbVar = (jhb) this.e;
                float max = Math.max(0.0f, jhbVar.z0());
                sn snVar = (sn) obj;
                float V1 = nm.V1(max, 0.0f, snVar.e(max < ((float) nm.m)));
                RectF rectF3 = nm.P;
                rectF3.set(jhbVar.v0, V1, getWidth() - jhbVar.v0, nm.M(14.0f) + getHeight());
                float M = (1.0f - snVar.c) * nm.M(14.0f);
                canvas.drawRoundRect(rectF3, M, M, paint4);
                jhbVar.p1.setTranslationY(Math.max(nm.M(8.0f) + nm.m, nm.M(14.0f) + V1));
                canvas.save();
                canvas.clipRect(jhbVar.v0, nm.M(14.0f) + nm.m, getWidth() - jhbVar.v0, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 9:
                float y = motionEvent.getY();
                jhb jhbVar = (jhb) this.e;
                if (y >= jhbVar.z0()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                jhbVar.dismiss();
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
                canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), ((hq0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                wie wieVar = (wie) this.d;
                z85 z85Var = (z85) this.b;
                z85 z85Var2 = (z85) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                m03 m03Var = (m03) this.e;
                int i = (int) m03Var.R1.f;
                if (view == m03Var.b2 && i > 0) {
                    z85Var2.setBounds(0, nm.M(40.0f), getWidth(), nm.M(48.0f));
                    int i2 = aje.b5;
                    z85Var2.b(aje.u0(i2, wieVar));
                    z85Var2.draw(canvas);
                    int M = nm.M(48.0f) + i;
                    z85Var.setBounds(0, M - nm.M(8.0f), getWidth(), M);
                    z85Var.b(aje.u0(i2, wieVar));
                    z85Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = aje.A6;
        bl4 bl4Var = (bl4) this.e;
        int u0 = aje.u0(i, bl4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = aje.s6;
        wie wieVar = bl4Var.a;
        textView.setTextColor(aje.u0(i2, wieVar));
        setBackground(aje.d0(aje.u0(aje.c6, wieVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.W0.getVisibility() == 0 ? nm.M(63.0f) : 0)) - photoViewer.L0.getMeasuredWidth()) / 2;
                    oje ojeVar = photoViewer.L0;
                    ojeVar.layout(M, ojeVar.getTop(), photoViewer.L0.getMeasuredWidth() + M, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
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
                vo voVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                lm3 lm3Var = limitPreviewView.k0;
                lm3 lm3Var2 = limitPreviewView.j0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    lm3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(lm3Var2.getMeasuredWidth(), limitPreviewView.R.getMeasuredWidth() + nm.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + nm.M(24.0f) : 0));
                    lm3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.P ? 0.0f : lm3Var2.getMeasuredWidth() - nm.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.P ? 0.0f : lm3Var.getMeasuredWidth() - nm.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(lm3Var.getMeasuredWidth(), (limitPreviewView.S.getMeasuredWidth() + nm.M(24.0f)) + (voVar.getVisibility() == 0 ? nm.M(24.0f) + voVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        lm3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        lm3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams()).rightMargin = photoViewer.W0.getVisibility() == 0 ? nm.M(63.0f) : 0;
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
                yj8 yj8Var = photoViewer.Y1;
                if (yj8Var != null && yj8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.I7[0] * f);
                }
                zj8 zj8Var = photoViewer.Z1;
                if (zj8Var != null && zj8Var.getVisibility() != 8) {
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
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                sx5 sx5Var = photoViewer.b2;
                if (sx5Var != null) {
                    sx5Var.setTranslationY(f);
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
    public fq0(LimitPreviewView limitPreviewView, Context context, wie wieVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = wieVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public fq0(Activity activity, jgf jgfVar) {
        super(activity);
        this.d = new fb9[5];
        setWillNotDraw(false);
        u6a u6aVar = new u6a(activity, jgfVar);
        this.c = u6aVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        u6aVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((fb9[]) this.d)[i] = new fb9(activity);
            ((fb9[]) this.d)[i].setAllStarsProvider(new e58(this, (byte) 29));
            fb9 fb9Var = ((fb9[]) this.d)[i];
            fb9Var.d = new ed8((Object) this, (Object) activity, (byte) 23);
            fb9Var.f = i;
            ((FrameLayout) this.b).addView(fb9Var, nqh.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((u6a) this.c, nqh.d(yv7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, nqh.d(yv7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(m03 m03Var, wie wieVar, Context context) {
        super(context);
        this.e = m03Var;
        this.d = wieVar;
        this.c = new z85(2);
        this.b = new z85(8);
    }

    public fq0(Context context, wie wieVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        vs8.w(textView, 1, 20.0f);
        textView.setGravity(ki6.a0 ? 5 : 3);
        cke.X(textView, aje.d5, wieVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ff0 ff0Var = new ff0(false);
        this.d = ff0Var;
        imageView.setImageDrawable(ff0Var);
        ff0Var.a(-1);
        addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new fr8(this, (byte) 14));
        a(true);
        setMinimumHeight(nm.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(hq0 hq0Var, Context context) {
        super(context);
        this.e = hq0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, nqh.e(-2, -2, 1));
        addView(textView, nqh.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        setMinimumWidth(nm.M(100.0f));
        int M = nm.M(10.0f);
        int p = ro2.p(-16777216, 80);
        setBackground(aje.h0(M, M, M, M, 0, p, p));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(bl4 bl4Var, Context context) {
        super(context);
        this.e = bl4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, nqh.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(ki6.M0(2131750624, null));
        linearLayout.addView(textView, nqh.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(ki6.M0(2131750617, null));
        linearLayout.addView(textView2, nqh.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, nqh.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(ki6.M0(2131750624, null) + ", " + ki6.M0(2131750617, null));
        setOnClickListener(new th3(this, (byte) 17));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(bb6 bb6Var, Context context, wie wieVar) {
        super(context);
        this.e = bb6Var;
        this.d = wieVar;
        this.c = new ot8(aje.uk, aje.vk, -1, -1, wieVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(jhb jhbVar, Context context, wie wieVar) {
        super(context);
        this.e = jhbVar;
        this.d = wieVar;
        this.c = new Paint(1);
        this.b = new sn(this, 0L, 350L, h63.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
