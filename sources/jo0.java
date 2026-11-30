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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jo0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public jo0(k91 k91Var, Context context, pl4 pl4Var) {
        super(context);
        addView(pl4Var, que.c(-1.0f, -1));
        this.d = pl4Var;
        m49 m49Var = new m49(context);
        this.e = m49Var;
        m49Var.f(R.raw.utyan_call, ep7.u1, ep7.u1, null);
        m49Var.setAutoRepeat(false);
        addView(m49Var, que.d(ep7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        m49Var.setOnClickListener(new t81(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        km8.x(textView, pqb.G6, null, null, 2131748445);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        addView(textView, que.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = sc6.a0(null, null, 2131748444, Integer.valueOf(k91Var.getMessagesController().l4.E3.f()));
        if (gl.P1() && !gl.O1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        nrb.X(textView2, pqb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, que.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        pl4Var.setAlpha(0.0f);
        m49Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new p8((byte) 20));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = sc6.a0;
        textView.setLayoutParams(que.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((m49) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((pl4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        m49 m49Var = (m49) this.e;
        m49Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((pl4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        m49Var.d();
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
                kqb kqbVar = (kqb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.Q) {
                    paint.setColor(pqb.v0(pqb.a7, kqbVar));
                } else if (limitPreviewView.d0 || limitPreviewView.S) {
                    paint.setColor(pqb.v0(pqb.i6, kqbVar));
                } else {
                    paint.setColor(pqb.v0(pqb.e7, kqbVar));
                }
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), ((lo0) ((tg0) limitPreviewView.f0).b).t0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.S ? limitPreviewView.L : limitPreviewView.e() ? (Paint) obj2 : en8.d().e();
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    dn8 dn8Var = limitPreviewView.F;
                    if (dn8Var != null) {
                        e = dn8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.G;
                        dn8Var.a();
                        Matrix matrix = dn8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        dn8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        en8 d = en8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    en8 d2 = en8.d();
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
                        gl.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        gl.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(gl.P, gl.M(6.0f), gl.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(pqb.v0(pqb.zj, (kqb) obj3));
                qoa qoaVar = ((j56) this.e).d;
                canvas.drawLine(gl.M(18.0f), getHeight() / 2.0f, qoaVar.getLeft() - gl.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(gl.M(20.0f) + qoaVar.getRight(), getHeight() / 2.0f, getWidth() - gl.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = gl.P;
                rectF2.set(qoaVar.getLeft() - gl.M(15.0f), ((qoaVar.getBottom() + qoaVar.getTop()) - gl.M(30.0f)) / 2.0f, gl.M(15.0f) + qoaVar.getRight(), (gl.M(30.0f) + (qoaVar.getBottom() + qoaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                dn8 dn8Var2 = (dn8) obj;
                dn8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, gl.M(15.0f), gl.M(15.0f), dn8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj2;
                Matrix matrix2 = (Matrix) obj3;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    int measuredHeight3 = photoViewer.o0.getVisibility() == 0 ? getMeasuredHeight() - gl.M(48.0f) : 0;
                    int i = photoViewer.d2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(gl.M(40.0f), getMeasuredHeight() - measuredHeight3);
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
                RectF rectF3 = gl.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = gl.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = gl.O(1.0f);
                float O2 = gl.O(0.33f);
                ftb ftbVar = (ftb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, en2.o(-16777216, (int) (ftbVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                vsb vsbVar = ftbVar.z0;
                gsb gsbVar = ftbVar.a;
                pqb.s(this, vsbVar, gsbVar);
                Paint d3 = gsbVar.d("paintChatActionBackground");
                int alpha2 = d3.getAlpha();
                d3.setAlpha((int) (ftbVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, d3);
                d3.setAlpha(alpha2);
                if (ftbVar.O1) {
                    float f4 = ftbVar.p1;
                    if (f4 > 0.0f) {
                        paint4.setColor(en2.o(-16777216, (int) (f4 * 255.0f * ftbVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (ftbVar.T1.getAlpha() * 30.0f));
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
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), ((lo0) this.e).t0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                kqb kqbVar = (kqb) this.d;
                k25 k25Var = (k25) this.b;
                k25 k25Var2 = (k25) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                az2 az2Var = (az2) this.e;
                int i = (int) az2Var.S1.f;
                if (view == az2Var.c2 && i > 0) {
                    k25Var2.setBounds(0, gl.M(40.0f), getWidth(), gl.M(48.0f));
                    int i2 = pqb.h5;
                    k25Var2.b(pqb.v0(i2, kqbVar));
                    k25Var2.draw(canvas);
                    int M = gl.M(48.0f) + i;
                    k25Var.setBounds(0, M - gl.M(8.0f), getWidth(), M);
                    k25Var.b(pqb.v0(i2, kqbVar));
                    k25Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = pqb.G6;
        ch4 ch4Var = (ch4) this.e;
        int v0 = pqb.v0(i, ch4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        TextView textView = (TextView) this.d;
        int i2 = pqb.y6;
        kqb kqbVar = ch4Var.a;
        textView.setTextColor(pqb.v0(i2, kqbVar));
        setBackground(pqb.f0(pqb.v0(pqb.i6, kqbVar), 2, -1));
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
                    int M = (((i3 - i) - (photoViewer.T0.getVisibility() == 0 ? gl.M(63.0f) : 0)) - photoViewer.I0.getMeasuredWidth()) / 2;
                    drb drbVar = photoViewer.I0;
                    drbVar.layout(M, drbVar.getTop(), photoViewer.I0.getMeasuredWidth() + M, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                hn hnVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                pj3 pj3Var = limitPreviewView.h0;
                pj3 pj3Var2 = limitPreviewView.g0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    pj3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(pj3Var2.getMeasuredWidth(), limitPreviewView.O.getMeasuredWidth() + gl.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + gl.M(24.0f) : 0));
                    pj3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                            float measuredWidth = limitPreviewView.M ? 0.0f : pj3Var2.getMeasuredWidth() - gl.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.M ? 0.0f : pj3Var.getMeasuredWidth() - gl.M(8.0f))) * limitPreviewView.a) + measuredWidth);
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
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(pj3Var.getMeasuredWidth(), (limitPreviewView.P.getMeasuredWidth() + gl.M(24.0f)) + (hnVar.getVisibility() == 0 ? gl.M(24.0f) + hnVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        pj3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        pj3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
                ((FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams()).rightMargin = photoViewer.T0.getVisibility() == 0 ? gl.M(63.0f) : 0;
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
                FrameLayout frameLayout = photoViewer.W7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.W7.setAlpha(f);
                }
                od8 od8Var = photoViewer.V1;
                if (od8Var != null && od8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.D7[0] * f);
                }
                pd8 pd8Var = photoViewer.W1;
                if (pd8Var != null && pd8Var.getVisibility() != 8) {
                    photoViewer.W1.setAlpha(f * photoViewer.E7[0]);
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
                FrameLayout frameLayout = photoViewer.W7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.W7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                f36 f36Var = photoViewer.Y1;
                if (f36Var != null) {
                    f36Var.setTranslationY(f);
                }
                TextView textView = photoViewer.Y7;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.Y7.setTranslationY(f);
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
                FrameLayout frameLayout = photoViewer.W7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.W7.setVisibility(i == 0 ? 0 : 4);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(LimitPreviewView limitPreviewView, Context context, kqb kqbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = kqbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public jo0(Activity activity, bmc bmcVar) {
        super(activity);
        this.d = new y49[5];
        setWillNotDraw(false);
        st stVar = new st(activity, bmcVar);
        this.c = stVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        stVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((y49[]) this.d)[i] = new y49(activity);
            ((y49[]) this.d)[i].setAllStarsProvider(new t08((Object) this, (byte) 26));
            y49 y49Var = ((y49[]) this.d)[i];
            y49Var.d = new ka8((Object) this, (Object) activity, (byte) 19);
            y49Var.f = i;
            ((FrameLayout) this.b).addView(y49Var, que.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((st) this.c, que.d(ep7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, que.d(ep7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(az2 az2Var, kqb kqbVar, Context context) {
        super(context);
        this.e = az2Var;
        this.d = kqbVar;
        this.c = new k25(2);
        this.b = new k25(8);
    }

    public jo0(Context context, kqb kqbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        km8.v(textView, 1, 20.0f);
        textView.setGravity(sc6.a0 ? 5 : 3);
        nrb.X(textView, pqb.j5, kqbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        gd0 gd0Var = new gd0(false);
        this.d = gd0Var;
        imageView.setImageDrawable(gd0Var);
        gd0Var.a(-1);
        addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new up8(this, (byte) 7));
        a(true);
        setMinimumHeight(gl.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(lo0 lo0Var, Context context) {
        super(context);
        this.e = lo0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, que.e(-2, -2, 1));
        addView(textView, que.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        setMinimumWidth(gl.M(100.0f));
        int M = gl.M(10.0f);
        int o = en2.o(-16777216, 80);
        setBackground(pqb.i0(M, M, M, M, 0, o, o));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(ch4 ch4Var, Context context) {
        super(context);
        this.e = ch4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, que.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(sc6.M0(2131750658, null));
        linearLayout.addView(textView, que.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(sc6.M0(2131750651, null));
        linearLayout.addView(textView2, que.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, que.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(sc6.M0(2131750658, null) + ", " + sc6.M0(2131750651, null));
        setOnClickListener(new vh3(this, (byte) 15));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(ftb ftbVar, Activity activity) {
        super(activity);
        this.e = ftbVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(j56 j56Var, Context context, kqb kqbVar) {
        super(context);
        this.e = j56Var;
        this.d = kqbVar;
        this.c = new dn8(pqb.Ck, pqb.Dk, -1, -1, kqbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
