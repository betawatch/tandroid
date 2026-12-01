// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(LaunchActivity launchActivity, xb5 xb5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = xb5Var;
        nr7.i(this);
        setOnClickListener(new pf3(this, launchActivity, (byte) 24));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                cm0 cm0Var = ((bb2) this.b).M;
                if (cm0Var != null) {
                    cm0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                xb5 xb5Var = (xb5) this.b;
                if (xb5Var != null && xb5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                s16 s16Var = ((tg8) this.b).M0;
                if (s16Var != null) {
                    s16Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                f18 f18Var = ((yfb) this.b).E0;
                if (f18Var != null) {
                    f18Var.d(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 16:
                super.draw(canvas);
                ((spb) this.b).e(canvas, (getMeasuredWidth() - ((spb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 13:
                super.onAttachedToWindow();
                m05 m05Var = (m05) this.b;
                if (m05Var != null && !m05Var.i) {
                    m05Var.i = true;
                    m05Var.a();
                    dl3 dl3Var = new dl3(m05Var, (byte) 12);
                    m05Var.h = dl3Var;
                    mb6.a(dl3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                xb5 xb5Var = (xb5) this.b;
                if (xb5Var != null) {
                    xb5Var.g = this;
                    int i = 0;
                    while (true) {
                        yb5[] yb5VarArr = xb5Var.c;
                        if (i >= yb5VarArr.length) {
                            break;
                        } else {
                            yb5 yb5Var = yb5VarArr[i];
                            yb5Var.i.add(this);
                            yb5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((bz7) this.b).f = true;
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        int i = 0;
        switch (this.a) {
            case 13:
                super.onDetachedFromWindow();
                m05 m05Var = (m05) this.b;
                if (m05Var != null && m05Var.i) {
                    m05Var.i = false;
                    m05Var.a();
                    dl3 dl3Var = m05Var.h;
                    HashSet hashSet = mb6.n;
                    if (hashSet != null) {
                        hashSet.remove(dl3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                xb5 xb5Var = (xb5) this.b;
                if (xb5Var != null && xb5Var.g != this) {
                    while (true) {
                        yb5[] yb5VarArr = xb5Var.c;
                        if (i >= yb5VarArr.length) {
                            xb5Var.g = null;
                            break;
                        } else {
                            yb5 yb5Var = yb5VarArr[i];
                            yb5Var.i.remove(this);
                            yb5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((bz7) this.b).f = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                ds0 ds0Var = (ds0) this.b;
                canvas.drawColor(ds0Var.s);
                if (ds0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                aq2 aq2Var = (aq2) this.b;
                d45 d45Var = aq2Var.A1;
                float max = Math.max(aq2Var.h1.e, aq2Var.i1.e);
                d45 d45Var2 = aq2Var.z1;
                d45Var2.c(gl.M(42.0f) + aq2Var.K1.b, 0);
                d45Var2.setBounds(0, 0, getWidth(), gl.M(56.0f) + aq2Var.K1.b);
                int i = ctb.a7;
                d45Var2.b(ctb.p1(gl.S1(1.0f, 0.8f, max), ctb.v0(i, aq2Var.H0)));
                d45Var2.draw(canvas);
                if (aq2Var.D1) {
                    max = 1.0f;
                }
                int V1 = gl.V1(max, gl.M(48.0f) + aq2Var.K1.d, 0);
                int V12 = gl.V1(max, gl.M(72.0f), 0) + aq2Var.K1.d;
                float S1 = gl.S1(0.8f, gl.R0(aq2Var.K1.d), max);
                d45Var.c(0, V1);
                d45Var.setBounds(0, getHeight() - V12, getWidth(), getHeight());
                d45Var.b(ctb.p1(S1, ctb.v0(i, aq2Var.H0)));
                d45Var.draw(canvas);
                break;
            case 10:
                if (((l23) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, ctb.j0);
                    break;
                }
                break;
            case 11:
                tl tlVar = ((tg3) this.b).o4;
                tlVar.setBounds(0, 0, getWidth(), getHeight());
                tlVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                p76 p76Var = (p76) this.b;
                if (p76Var.g2 - p76Var.f2 > 1) {
                    Paint U0 = ctb.U0("paintDivider", p76Var.H0);
                    if (U0 == null) {
                        U0 = ctb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(ctb.v0(ctb.e7, ((bm7) this.b).H0));
                break;
            case 25:
                fc8 fc8Var = (fc8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, fc8Var.c.size())));
                TextPaint textPaint = fc8Var.V;
                int max2 = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), gl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(ctb.w0(null, ctb.C5, false));
                Paint paint = fc8Var.X;
                paint.setColor(ctb.w0(null, ctb.h5, false));
                RectF rectF = fc8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
                paint.setColor(ctb.w0(null, ctb.B5, false));
                rectF.set(gl.M(2.0f) + r11, gl.M(2.0f), r6 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), gl.M(16.2f), textPaint);
                break;
            case 26:
                td8 td8Var = (td8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, td8Var.c.size())));
                TextPaint textPaint2 = td8Var.i0;
                int max3 = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), gl.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(ctb.w0(null, ctb.C5, false));
                Paint paint2 = td8Var.k0;
                paint2.setColor(ctb.w0(null, td8Var.v0, false));
                RectF rectF2 = td8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint2);
                paint2.setColor(ctb.w0(null, ctb.B5, false));
                rectF2.set(gl.M(2.0f) + r3, gl.M(2.0f), r9 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF2, gl.M(10.0f), gl.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), gl.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((zg8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                ds0 ds0Var = (ds0) this.b;
                if (ds0Var.G) {
                    ds0Var.e.m(motionEvent, true);
                }
                return ds0Var.G;
            default:
                return super.onHoverEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int round;
        int i4;
        int i5 = 0;
        switch (this.a) {
            case 0:
                bc bcVar = (bc) this.b;
                if (bcVar.I) {
                    int i6 = bcVar.J;
                    aVar = ((e) bcVar).actionBar;
                    i3 = (aVar.getMeasuredHeight() + i6) - gl.M(16.0f);
                } else {
                    int M = gl.M(140.0f) + bcVar.J;
                    if (gl.M(24.0f) + bcVar.E.getMeasuredHeight() > M) {
                        M = gl.M(24.0f) + bcVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                b86 b86Var = ((po0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, b86Var instanceof rf4 ? ((rf4) b86Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ds0 ds0Var = (ds0) this.b;
                int height = ds0Var.getHeight();
                o6d o6dVar = ds0Var.e;
                j6d j6dVar = o6dVar.p;
                if (j6dVar == null || (round = j6dVar.h) <= 0) {
                    round = Math.round(o6dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                zy0 zy0Var = (zy0) this.b;
                int i7 = zy0Var.m1;
                int M2 = (i7 == 0 ? gl.M(300.0f) : (int) (i7 * zy0Var.q1)) - (((zy0Var.w1 - zy0Var.x1) - zy0Var.y1) - zy0Var.z1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((u62) this.b).x.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((b82) ((c30) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((x82) ((ir) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                c45 c45Var = (c45) this.b;
                if (c45Var.I) {
                    i4 = (c45Var.o0().getMeasuredHeight() + c45Var.J) - gl.M(16.0f);
                    c45Var.K = i4;
                } else {
                    int M3 = gl.M(140.0f) + c45Var.J;
                    if (gl.M(24.0f) + c45Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (gl.M(24.0f) + c45Var.E.getMeasuredHeight()) - c45Var.M);
                    }
                    i4 = M3;
                    c45Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                c45Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((spb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((spb) this.b).h()), gl.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f) + ((hw5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = gl.M(48.0f);
                nw5 nw5Var = ((jw5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + nw5Var.e2 + nw5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                bz7 bz7Var = (bz7) this.b;
                Integer num = bz7Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    bz7Var.h = i5;
                } else {
                    bz7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M5 = gl.M(64.0f);
                    if (gl.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.V.getMeasuredHeight() + gl.M(8.0f);
                    }
                    premiumPreviewFragment.Z = M5;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.Z, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                ds0 ds0Var = (ds0) this.b;
                return ds0Var.G && ds0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((s81) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((yk3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((gq7) this.b).fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        switch (this.a) {
            case 13:
                if (((m05) this.b) != null) {
                    if (isAttachedToWindow()) {
                        m05 m05Var = (m05) this.b;
                        if (m05Var.i) {
                            m05Var.i = false;
                            m05Var.a();
                            dl3 dl3Var = m05Var.h;
                            HashSet hashSet = mb6.n;
                            if (hashSet != null) {
                                hashSet.remove(dl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof m05) {
                    this.b = (m05) drawable;
                    if (isAttachedToWindow()) {
                        m05 m05Var2 = (m05) this.b;
                        if (!m05Var2.i) {
                            m05Var2.i = true;
                            m05Var2.a();
                            dl3 dl3Var2 = new dl3(m05Var2, (byte) 12);
                            m05Var2.h = dl3Var2;
                            mb6.a(dl3Var2);
                            break;
                        }
                    }
                }
                break;
            default:
                super.setBackground(drawable);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                zy0 zy0Var = (zy0) this.b;
                int i = zy0.N1;
                zy0Var.b.invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(zy0 zy0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = zy0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
