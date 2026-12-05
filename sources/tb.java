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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(LaunchActivity launchActivity, bd5 bd5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = bd5Var;
        rt7.i(this);
        setOnClickListener(new ig3(this, launchActivity, (byte) 25));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                pm0 pm0Var = ((ob2) this.b).M;
                if (pm0Var != null) {
                    pm0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                bd5 bd5Var = (bd5) this.b;
                if (bd5Var != null && bd5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                w26 w26Var = ((ri8) this.b).Q0;
                if (w26Var != null) {
                    w26Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                d38 d38Var = ((fib) this.b).I0;
                if (d38Var != null) {
                    d38Var.d(canvas);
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
                ((asb) this.b).e(canvas, (getMeasuredWidth() - ((asb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                p15 p15Var = (p15) this.b;
                if (p15Var != null && !p15Var.i) {
                    p15Var.i = true;
                    p15Var.a();
                    wl3 wl3Var = new wl3(p15Var, (byte) 12);
                    p15Var.h = wl3Var;
                    rc6.a(wl3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                bd5 bd5Var = (bd5) this.b;
                if (bd5Var != null) {
                    bd5Var.g = this;
                    int i = 0;
                    while (true) {
                        cd5[] cd5VarArr = bd5Var.c;
                        if (i >= cd5VarArr.length) {
                            break;
                        } else {
                            cd5 cd5Var = cd5VarArr[i];
                            cd5Var.i.add(this);
                            cd5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((z08) this.b).f = true;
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
                p15 p15Var = (p15) this.b;
                if (p15Var != null && p15Var.i) {
                    p15Var.i = false;
                    p15Var.a();
                    wl3 wl3Var = p15Var.h;
                    HashSet hashSet = rc6.n;
                    if (hashSet != null) {
                        hashSet.remove(wl3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                bd5 bd5Var = (bd5) this.b;
                if (bd5Var != null && bd5Var.g != this) {
                    while (true) {
                        cd5[] cd5VarArr = bd5Var.c;
                        if (i >= cd5VarArr.length) {
                            bd5Var.g = null;
                            break;
                        } else {
                            cd5 cd5Var = cd5VarArr[i];
                            cd5Var.i.remove(this);
                            cd5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((z08) this.b).f = false;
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
                qs0 qs0Var = (qs0) this.b;
                canvas.drawColor(qs0Var.s);
                if (qs0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                oq2 oq2Var = (oq2) this.b;
                g55 g55Var = oq2Var.A1;
                float max = Math.max(oq2Var.h1.e, oq2Var.i1.e);
                g55 g55Var2 = oq2Var.z1;
                g55Var2.c(pl.M(42.0f) + oq2Var.K1.b, 0);
                g55Var2.setBounds(0, 0, getWidth(), pl.M(56.0f) + oq2Var.K1.b);
                int i = lvb.a7;
                g55Var2.b(lvb.p1(pl.T1(1.0f, 0.8f, max), lvb.v0(i, oq2Var.H0)));
                g55Var2.draw(canvas);
                if (oq2Var.D1) {
                    max = 1.0f;
                }
                int W1 = pl.W1(max, pl.M(48.0f) + oq2Var.K1.d, 0);
                int W12 = pl.W1(max, pl.M(72.0f), 0) + oq2Var.K1.d;
                float T1 = pl.T1(0.8f, pl.R0(oq2Var.K1.d), max);
                g55Var.c(0, W1);
                g55Var.setBounds(0, getHeight() - W12, getWidth(), getHeight());
                g55Var.b(lvb.p1(T1, lvb.v0(i, oq2Var.H0)));
                g55Var.draw(canvas);
                break;
            case 10:
                if (((e33) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, lvb.j0);
                    break;
                }
                break;
            case 11:
                cm cmVar = ((mh3) this.b).o4;
                cmVar.setBounds(0, 0, getWidth(), getHeight());
                cmVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                u86 u86Var = (u86) this.b;
                if (u86Var.g2 - u86Var.f2 > 1) {
                    Paint U0 = lvb.U0("paintDivider", u86Var.H0);
                    if (U0 == null) {
                        U0 = lvb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(lvb.v0(lvb.e7, ((cn7) this.b).H0));
                break;
            case 25:
                ee8 ee8Var = (ee8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, ee8Var.c.size())));
                TextPaint textPaint = ee8Var.V;
                int max2 = Math.max(pl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(lvb.w0(null, lvb.C5, false));
                Paint paint = ee8Var.X;
                paint.setColor(lvb.w0(null, lvb.h5, false));
                RectF rectF = ee8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
                paint.setColor(lvb.w0(null, lvb.B5, false));
                rectF.set(pl.M(2.0f) + r11, pl.M(2.0f), r6 - pl.M(2.0f), getMeasuredHeight() - pl.M(2.0f));
                canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), pl.M(16.2f), textPaint);
                break;
            case 26:
                sf8 sf8Var = (sf8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, sf8Var.c.size())));
                TextPaint textPaint2 = sf8Var.i0;
                int max3 = Math.max(pl.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), pl.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(lvb.w0(null, lvb.C5, false));
                Paint paint2 = sf8Var.k0;
                paint2.setColor(lvb.w0(null, sf8Var.v0, false));
                RectF rectF2 = sf8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, pl.M(12.0f), pl.M(12.0f), paint2);
                paint2.setColor(lvb.w0(null, lvb.B5, false));
                rectF2.set(pl.M(2.0f) + r3, pl.M(2.0f), r9 - pl.M(2.0f), getMeasuredHeight() - pl.M(2.0f));
                canvas.drawRoundRect(rectF2, pl.M(10.0f), pl.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), pl.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((xi8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                qs0 qs0Var = (qs0) this.b;
                if (qs0Var.G) {
                    qs0Var.e.m(motionEvent, true);
                }
                return qs0Var.G;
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
                    i3 = (aVar.getMeasuredHeight() + i6) - pl.M(16.0f);
                } else {
                    int M = pl.M(140.0f) + ccVar.J;
                    if (pl.M(24.0f) + ccVar.E.getMeasuredHeight() > M) {
                        M = pl.M(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                g96 g96Var = ((cp0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, g96Var instanceof wg4 ? ((wg4) g96Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                qs0 qs0Var = (qs0) this.b;
                int height = qs0Var.getHeight();
                e9d e9dVar = qs0Var.e;
                z8d z8dVar = e9dVar.p;
                if (z8dVar == null || (round = z8dVar.h) <= 0) {
                    round = Math.round(e9dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                mz0 mz0Var = (mz0) this.b;
                int i7 = mz0Var.m1;
                int M2 = (i7 == 0 ? pl.M(300.0f) : (int) (i7 * mz0Var.q1)) - (((mz0Var.w1 - mz0Var.x1) - mz0Var.y1) - mz0Var.z1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((h72) this.b).x.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((o82) ((q30) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((k92) ((wr) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                f55 f55Var = (f55) this.b;
                if (f55Var.I) {
                    i4 = (f55Var.p0().getMeasuredHeight() + f55Var.J) - pl.M(16.0f);
                    f55Var.K = i4;
                } else {
                    int M3 = pl.M(140.0f) + f55Var.J;
                    if (pl.M(24.0f) + f55Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (pl.M(24.0f) + f55Var.E.getMeasuredHeight()) - f55Var.M);
                    }
                    i4 = M3;
                    f55Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                f55Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((asb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((asb) this.b).h()), pl.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f) + ((kx5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = pl.M(48.0f);
                qx5 qx5Var = ((mx5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + qx5Var.e2 + qx5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                z08 z08Var = (z08) this.b;
                Integer num = z08Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    z08Var.h = i5;
                } else {
                    z08Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M5 = pl.M(64.0f);
                    if (pl.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.V.getMeasuredHeight() + pl.M(8.0f);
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
                qs0 qs0Var = (qs0) this.b;
                return qs0Var.G && qs0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((f91) this.b).b.y.fragmentView;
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
                View view3 = ((lr7) this.b).fragmentView;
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
                if (((p15) this.b) != null) {
                    if (isAttachedToWindow()) {
                        p15 p15Var = (p15) this.b;
                        if (p15Var.i) {
                            p15Var.i = false;
                            p15Var.a();
                            wl3 wl3Var = p15Var.h;
                            HashSet hashSet = rc6.n;
                            if (hashSet != null) {
                                hashSet.remove(wl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof p15) {
                    this.b = (p15) drawable;
                    if (isAttachedToWindow()) {
                        p15 p15Var2 = (p15) this.b;
                        if (!p15Var2.i) {
                            p15Var2.i = true;
                            p15Var2.a();
                            wl3 wl3Var2 = new wl3(p15Var2, (byte) 12);
                            p15Var2.h = wl3Var2;
                            rc6.a(wl3Var2);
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
                mz0 mz0Var = (mz0) this.b;
                int i = mz0.N1;
                mz0Var.b.invalidate();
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
    public tb(mz0 mz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = mz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
