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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sp0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public sp0(ta1 ta1Var, Context context, ao4 ao4Var) {
        super(context);
        addView(ao4Var, b1f.c(-1.0f, -1));
        this.d = ao4Var;
        ca9 ca9Var = new ca9(context);
        this.e = ca9Var;
        ca9Var.f(R.raw.utyan_call, ru7.u1, ru7.u1, null);
        ca9Var.setAutoRepeat(false);
        addView(ca9Var, b1f.d(ru7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        ca9Var.setOnClickListener(new u81(this, (byte) 2));
        TextView textView = new TextView(context);
        this.b = textView;
        zr8.x(textView, jwb.G6, null, null, 2131748426);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        addView(textView, b1f.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = jh6.a0(null, null, 2131748425, Integer.valueOf(ta1Var.getMessagesController().n4.G3.f()));
        if (am.R1() && !am.Q1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        hxb.X(textView2, jwb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView2, b1f.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        ao4Var.setAlpha(0.0f);
        ca9Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new r8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = jh6.a0;
        textView.setLayoutParams(b1f.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((ca9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((ao4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        ca9 ca9Var = (ca9) this.e;
        ca9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((ao4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        ca9Var.d();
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
                ewb ewbVar = (ewb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.Q) {
                    paint.setColor(jwb.w0(jwb.a7, ewbVar));
                } else if (limitPreviewView.d0 || limitPreviewView.S) {
                    paint.setColor(jwb.w0(jwb.i6, ewbVar));
                } else {
                    paint.setColor(jwb.w0(jwb.e7, ewbVar));
                }
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), ((up0) ((mh0) limitPreviewView.f0).b).w0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.S ? limitPreviewView.L : limitPreviewView.e() ? (Paint) obj2 : ss8.d().e();
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    rs8 rs8Var = limitPreviewView.F;
                    if (rs8Var != null) {
                        e = rs8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.G;
                        rs8Var.a();
                        Matrix matrix = rs8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        rs8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        ss8 d = ss8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    ss8 d2 = ss8.d();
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
                        am.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        am.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(am.P, am.M(6.0f), am.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(jwb.w0(jwb.xj, (ewb) obj3));
                kua kuaVar = ((y96) this.e).d;
                canvas.drawLine(am.M(18.0f), getHeight() / 2.0f, kuaVar.getLeft() - am.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(am.M(20.0f) + kuaVar.getRight(), getHeight() / 2.0f, getWidth() - am.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = am.P;
                rectF2.set(kuaVar.getLeft() - am.M(15.0f), ((kuaVar.getBottom() + kuaVar.getTop()) - am.M(30.0f)) / 2.0f, am.M(15.0f) + kuaVar.getRight(), (am.M(30.0f) + (kuaVar.getBottom() + kuaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                rs8 rs8Var2 = (rs8) obj;
                rs8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, am.M(15.0f), am.M(15.0f), rs8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj2;
                Matrix matrix2 = (Matrix) obj3;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    int measuredHeight3 = photoViewer.o0.getVisibility() == 0 ? getMeasuredHeight() - am.M(48.0f) : 0;
                    int i = photoViewer.d2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(am.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                RectF rectF3 = am.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = am.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = am.O(1.0f);
                float O2 = am.O(0.33f);
                zyb zybVar = (zyb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, vo2.o(-16777216, (int) (zybVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                pyb pybVar = zybVar.z0;
                ayb aybVar = zybVar.a;
                jwb.s(this, pybVar, aybVar);
                Paint e2 = aybVar.e("paintChatActionBackground");
                int alpha2 = e2.getAlpha();
                e2.setAlpha((int) (zybVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, e2);
                e2.setAlpha(alpha2);
                if (zybVar.O1) {
                    float f4 = zybVar.p1;
                    if (f4 > 0.0f) {
                        paint4.setColor(vo2.o(-16777216, (int) (f4 * 255.0f * zybVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (zybVar.T1.getAlpha() * 30.0f));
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
                canvas.drawRoundRect(rectF, am.M(10.0f), am.M(10.0f), ((up0) this.e).w0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                ewb ewbVar = (ewb) this.d;
                q65 q65Var = (q65) this.b;
                q65 q65Var2 = (q65) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                v03 v03Var = (v03) this.e;
                int i = (int) v03Var.O1.f;
                if (view == v03Var.Y1 && i > 0) {
                    q65Var2.setBounds(0, am.M(40.0f), getWidth(), am.M(48.0f));
                    int i2 = jwb.h5;
                    q65Var2.b(jwb.w0(i2, ewbVar));
                    q65Var2.draw(canvas);
                    int M = am.M(48.0f) + i;
                    q65Var.setBounds(0, M - am.M(8.0f), getWidth(), M);
                    q65Var.b(jwb.w0(i2, ewbVar));
                    q65Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = jwb.G6;
        rj4 rj4Var = (rj4) this.e;
        int w0 = jwb.w0(i, rj4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(w0);
        TextView textView = (TextView) this.d;
        int i2 = jwb.y6;
        ewb ewbVar = rj4Var.a;
        textView.setTextColor(jwb.w0(i2, ewbVar));
        setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.T0.getVisibility() == 0 ? am.M(63.0f) : 0)) - photoViewer.I0.getMeasuredWidth()) / 2;
                    xwb xwbVar = photoViewer.I0;
                    xwbVar.layout(M, xwbVar.getTop(), photoViewer.I0.getMeasuredWidth() + M, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                io ioVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                ml3 ml3Var = limitPreviewView.h0;
                ml3 ml3Var2 = limitPreviewView.g0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    ml3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(ml3Var2.getMeasuredWidth(), limitPreviewView.O.getMeasuredWidth() + am.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + am.M(24.0f) : 0));
                    ml3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.M ? 0.0f : ml3Var2.getMeasuredWidth() - am.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.M ? 0.0f : ml3Var.getMeasuredWidth() - am.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(ml3Var.getMeasuredWidth(), (limitPreviewView.P.getMeasuredWidth() + am.M(24.0f)) + (ioVar.getVisibility() == 0 ? am.M(24.0f) + ioVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        ml3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        ml3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams()).rightMargin = photoViewer.T0.getVisibility() == 0 ? am.M(63.0f) : 0;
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
                bj8 bj8Var = photoViewer.V1;
                if (bj8Var != null && bj8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.F7[0] * f);
                }
                cj8 cj8Var = photoViewer.W1;
                if (cj8Var != null && cj8Var.getVisibility() != 8) {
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
                    photoViewer.Y7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * j10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                u76 u76Var = photoViewer.Y1;
                if (u76Var != null) {
                    u76Var.setTranslationY(f);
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
    public sp0(LimitPreviewView limitPreviewView, Context context, ewb ewbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = ewbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public sp0(Activity activity, rrc rrcVar) {
        super(activity);
        this.d = new oa9[5];
        setWillNotDraw(false);
        f6a f6aVar = new f6a(activity, rrcVar);
        this.c = f6aVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        f6aVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((oa9[]) this.d)[i] = new oa9(activity);
            ((oa9[]) this.d)[i].setAllStarsProvider(new e68((Object) this, (byte) 26));
            oa9 oa9Var = ((oa9[]) this.d)[i];
            oa9Var.d = new ld8((Object) this, (Object) activity, (byte) 19);
            oa9Var.f = i;
            ((FrameLayout) this.b).addView(oa9Var, b1f.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((f6a) this.c, b1f.d(ru7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, b1f.d(ru7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp0(v03 v03Var, ewb ewbVar, Context context) {
        super(context);
        this.e = v03Var;
        this.d = ewbVar;
        this.c = new q65(2);
        this.b = new q65(8);
    }

    public sp0(Context context, ewb ewbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        zr8.v(textView, 1, 20.0f);
        textView.setGravity(jh6.a0 ? 5 : 3);
        hxb.X(textView, jwb.j5, ewbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        oe0 oe0Var = new oe0(false);
        this.d = oe0Var;
        imageView.setImageDrawable(oe0Var);
        oe0Var.a(-1);
        addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new mt8(this, (byte) 11));
        a(true);
        setMinimumHeight(am.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp0(up0 up0Var, Context context) {
        super(context);
        this.e = up0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, b1f.e(-2, -2, 1));
        addView(textView, b1f.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        setMinimumWidth(am.M(100.0f));
        int M = am.M(10.0f);
        int o = vo2.o(-16777216, 80);
        setBackground(jwb.i0(M, M, M, M, 0, o, o));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp0(rj4 rj4Var, Context context) {
        super(context);
        this.e = rj4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, b1f.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(am.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(jh6.M0(2131750660, null));
        linearLayout.addView(textView, b1f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(jh6.M0(2131750653, null));
        linearLayout.addView(textView2, b1f.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, b1f.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(jh6.M0(2131750660, null) + ", " + jh6.M0(2131750653, null));
        setOnClickListener(new jh3(this, (byte) 16));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp0(zyb zybVar, Activity activity) {
        super(activity);
        this.e = zybVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp0(y96 y96Var, Context context, ewb ewbVar) {
        super(context);
        this.e = y96Var;
        this.d = ewbVar;
        this.c = new rs8(jwb.Ak, jwb.Bk, -1, -1, ewbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
