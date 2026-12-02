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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(LaunchActivity launchActivity, sc5 sc5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = sc5Var;
        es7.i(this);
        setOnClickListener(new ig3(this, launchActivity, (byte) 24));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                om0 om0Var = ((ob2) this.b).M;
                if (om0Var != null) {
                    om0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                sc5 sc5Var = (sc5) this.b;
                if (sc5Var != null && sc5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                m26 m26Var = ((kh8) this.b).Q0;
                if (m26Var != null) {
                    m26Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                w18 w18Var = ((sgb) this.b).I0;
                if (w18Var != null) {
                    w18Var.d(canvas);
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
                ((nqb) this.b).e(canvas, (getMeasuredWidth() - ((nqb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                g15 g15Var = (g15) this.b;
                if (g15Var != null && !g15Var.i) {
                    g15Var.i = true;
                    g15Var.a();
                    wl3 wl3Var = new wl3(g15Var, (byte) 12);
                    g15Var.h = wl3Var;
                    gc6.a(wl3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                sc5 sc5Var = (sc5) this.b;
                if (sc5Var != null) {
                    sc5Var.g = this;
                    int i = 0;
                    while (true) {
                        tc5[] tc5VarArr = sc5Var.c;
                        if (i >= tc5VarArr.length) {
                            break;
                        } else {
                            tc5 tc5Var = tc5VarArr[i];
                            tc5Var.i.add(this);
                            tc5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((sz7) this.b).f = true;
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
                g15 g15Var = (g15) this.b;
                if (g15Var != null && g15Var.i) {
                    g15Var.i = false;
                    g15Var.a();
                    wl3 wl3Var = g15Var.h;
                    HashSet hashSet = gc6.n;
                    if (hashSet != null) {
                        hashSet.remove(wl3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                sc5 sc5Var = (sc5) this.b;
                if (sc5Var != null && sc5Var.g != this) {
                    while (true) {
                        tc5[] tc5VarArr = sc5Var.c;
                        if (i >= tc5VarArr.length) {
                            sc5Var.g = null;
                            break;
                        } else {
                            tc5 tc5Var = tc5VarArr[i];
                            tc5Var.i.remove(this);
                            tc5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((sz7) this.b).f = false;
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
                ps0 ps0Var = (ps0) this.b;
                canvas.drawColor(ps0Var.s);
                if (ps0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                nq2 nq2Var = (nq2) this.b;
                x45 x45Var = nq2Var.A1;
                float max = Math.max(nq2Var.h1.e, nq2Var.i1.e);
                x45 x45Var2 = nq2Var.z1;
                x45Var2.c(ol.M(42.0f) + nq2Var.K1.b, 0);
                x45Var2.setBounds(0, 0, getWidth(), ol.M(56.0f) + nq2Var.K1.b);
                int i = xtb.a7;
                x45Var2.b(xtb.p1(ol.S1(1.0f, 0.8f, max), xtb.v0(i, nq2Var.H0)));
                x45Var2.draw(canvas);
                if (nq2Var.D1) {
                    max = 1.0f;
                }
                int V1 = ol.V1(max, ol.M(48.0f) + nq2Var.K1.d, 0);
                int V12 = ol.V1(max, ol.M(72.0f), 0) + nq2Var.K1.d;
                float S1 = ol.S1(0.8f, ol.R0(nq2Var.K1.d), max);
                x45Var.c(0, V1);
                x45Var.setBounds(0, getHeight() - V12, getWidth(), getHeight());
                x45Var.b(xtb.p1(S1, xtb.v0(i, nq2Var.H0)));
                x45Var.draw(canvas);
                break;
            case 10:
                if (((e33) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, xtb.j0);
                    break;
                }
                break;
            case 11:
                bm bmVar = ((mh3) this.b).o4;
                bmVar.setBounds(0, 0, getWidth(), getHeight());
                bmVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                j86 j86Var = (j86) this.b;
                if (j86Var.g2 - j86Var.f2 > 1) {
                    Paint U0 = xtb.U0("paintDivider", j86Var.H0);
                    if (U0 == null) {
                        U0 = xtb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(xtb.v0(xtb.e7, ((rm7) this.b).H0));
                break;
            case 25:
                wc8 wc8Var = (wc8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, wc8Var.c.size())));
                TextPaint textPaint = wc8Var.V;
                int max2 = Math.max(ol.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), ol.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(xtb.w0(null, xtb.C5, false));
                Paint paint = wc8Var.X;
                paint.setColor(xtb.w0(null, xtb.h5, false));
                RectF rectF = wc8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
                paint.setColor(xtb.w0(null, xtb.B5, false));
                rectF.set(ol.M(2.0f) + r11, ol.M(2.0f), r6 - ol.M(2.0f), getMeasuredHeight() - ol.M(2.0f));
                canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), ol.M(16.2f), textPaint);
                break;
            case 26:
                ke8 ke8Var = (ke8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, ke8Var.c.size())));
                TextPaint textPaint2 = ke8Var.i0;
                int max3 = Math.max(ol.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), ol.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(xtb.w0(null, xtb.C5, false));
                Paint paint2 = ke8Var.k0;
                paint2.setColor(xtb.w0(null, ke8Var.v0, false));
                RectF rectF2 = ke8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, ol.M(12.0f), ol.M(12.0f), paint2);
                paint2.setColor(xtb.w0(null, xtb.B5, false));
                rectF2.set(ol.M(2.0f) + r3, ol.M(2.0f), r9 - ol.M(2.0f), getMeasuredHeight() - ol.M(2.0f));
                canvas.drawRoundRect(rectF2, ol.M(10.0f), ol.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), ol.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((qh8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ps0 ps0Var = (ps0) this.b;
                if (ps0Var.G) {
                    ps0Var.e.m(motionEvent, true);
                }
                return ps0Var.G;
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
                cc ccVar = (cc) this.b;
                if (ccVar.I) {
                    int i6 = ccVar.J;
                    aVar = ((e) ccVar).actionBar;
                    i3 = (aVar.getMeasuredHeight() + i6) - ol.M(16.0f);
                } else {
                    int M = ol.M(140.0f) + ccVar.J;
                    if (ol.M(24.0f) + ccVar.E.getMeasuredHeight() > M) {
                        M = ol.M(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                v86 v86Var = ((bp0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, v86Var instanceof mg4 ? ((mg4) v86Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ps0 ps0Var = (ps0) this.b;
                int height = ps0Var.getHeight();
                o7d o7dVar = ps0Var.e;
                j7d j7dVar = o7dVar.p;
                if (j7dVar == null || (round = j7dVar.h) <= 0) {
                    round = Math.round(o7dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                lz0 lz0Var = (lz0) this.b;
                int i7 = lz0Var.m1;
                int M2 = (i7 == 0 ? ol.M(300.0f) : (int) (i7 * lz0Var.q1)) - (((lz0Var.w1 - lz0Var.x1) - lz0Var.y1) - lz0Var.z1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((h72) this.b).x.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((o82) ((p30) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((k92) ((vr) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                w45 w45Var = (w45) this.b;
                if (w45Var.I) {
                    i4 = (w45Var.p0().getMeasuredHeight() + w45Var.J) - ol.M(16.0f);
                    w45Var.K = i4;
                } else {
                    int M3 = ol.M(140.0f) + w45Var.J;
                    if (ol.M(24.0f) + w45Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (ol.M(24.0f) + w45Var.E.getMeasuredHeight()) - w45Var.M);
                    }
                    i4 = M3;
                    w45Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                w45Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((nqb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((nqb) this.b).h()), ol.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f) + ((bx5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = ol.M(48.0f);
                hx5 hx5Var = ((dx5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + hx5Var.e2 + hx5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                sz7 sz7Var = (sz7) this.b;
                Integer num = sz7Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    sz7Var.h = i5;
                } else {
                    sz7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M5 = ol.M(64.0f);
                    if (ol.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.V.getMeasuredHeight() + ol.M(8.0f);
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
                ps0 ps0Var = (ps0) this.b;
                return ps0Var.G && ps0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((e91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((rl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((xq7) this.b).fragmentView;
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
                if (((g15) this.b) != null) {
                    if (isAttachedToWindow()) {
                        g15 g15Var = (g15) this.b;
                        if (g15Var.i) {
                            g15Var.i = false;
                            g15Var.a();
                            wl3 wl3Var = g15Var.h;
                            HashSet hashSet = gc6.n;
                            if (hashSet != null) {
                                hashSet.remove(wl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof g15) {
                    this.b = (g15) drawable;
                    if (isAttachedToWindow()) {
                        g15 g15Var2 = (g15) this.b;
                        if (!g15Var2.i) {
                            g15Var2.i = true;
                            g15Var2.a();
                            wl3 wl3Var2 = new wl3(g15Var2, (byte) 12);
                            g15Var2.h = wl3Var2;
                            gc6.a(wl3Var2);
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
                lz0 lz0Var = (lz0) this.b;
                int i = lz0.N1;
                lz0Var.b.invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(lz0 lz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = lz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
