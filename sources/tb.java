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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(LaunchActivity launchActivity, ra5 ra5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = ra5Var;
        op7.i(this);
        setOnClickListener(new sf3(this, launchActivity, (byte) 24));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rm0 rm0Var = ((db2) this.b).M;
                if (rm0Var != null) {
                    rm0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                ra5 ra5Var = (ra5) this.b;
                if (ra5Var != null && ra5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                m06 m06Var = ((re8) this.b).M0;
                if (m06Var != null) {
                    m06Var.d(canvas);
                    break;
                }
                break;
            case 23:
                super.dispatchDraw(canvas);
                gz7 gz7Var = ((wdb) this.b).E0;
                if (gz7Var != null) {
                    gz7Var.d(canvas);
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
                ((qnb) this.b).e(canvas, (getMeasuredWidth() - ((qnb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                qz4 qz4Var = (qz4) this.b;
                if (qz4Var != null && !qz4Var.i) {
                    qz4Var.i = true;
                    qz4Var.a();
                    gl3 gl3Var = new gl3(qz4Var, (byte) 12);
                    qz4Var.h = gl3Var;
                    ga6.a(gl3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                ra5 ra5Var = (ra5) this.b;
                if (ra5Var != null) {
                    ra5Var.g = this;
                    int i = 0;
                    while (true) {
                        sa5[] sa5VarArr = ra5Var.c;
                        if (i >= sa5VarArr.length) {
                            break;
                        } else {
                            sa5 sa5Var = sa5VarArr[i];
                            sa5Var.i.add(this);
                            sa5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 22:
                super.onAttachedToWindow();
                ((ax7) this.b).f = true;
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
                qz4 qz4Var = (qz4) this.b;
                if (qz4Var != null && qz4Var.i) {
                    qz4Var.i = false;
                    qz4Var.a();
                    gl3 gl3Var = qz4Var.h;
                    HashSet hashSet = ga6.n;
                    if (hashSet != null) {
                        hashSet.remove(gl3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                ra5 ra5Var = (ra5) this.b;
                if (ra5Var != null && ra5Var.g != this) {
                    while (true) {
                        sa5[] sa5VarArr = ra5Var.c;
                        if (i >= sa5VarArr.length) {
                            ra5Var.g = null;
                            break;
                        } else {
                            sa5 sa5Var = sa5VarArr[i];
                            sa5Var.i.remove(this);
                            sa5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 22:
                super.onDetachedFromWindow();
                ((ax7) this.b).f = false;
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
                ss0 ss0Var = (ss0) this.b;
                canvas.drawColor(ss0Var.s);
                if (ss0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                dq2 dq2Var = (dq2) this.b;
                f35 f35Var = dq2Var.E1;
                float max = Math.max(dq2Var.l1.e, dq2Var.m1.e);
                f35 f35Var2 = dq2Var.D1;
                f35Var2.c(hm.L(42.0f) + dq2Var.O1.b, 0);
                f35Var2.setBounds(0, 0, getWidth(), hm.L(56.0f) + dq2Var.O1.b);
                int i = brb.a7;
                f35Var2.b(brb.p1(hm.R1(1.0f, 0.8f, max), brb.v0(i, dq2Var.J0)));
                f35Var2.draw(canvas);
                if (dq2Var.H1) {
                    max = 1.0f;
                }
                int U1 = hm.U1(max, hm.L(48.0f) + dq2Var.O1.d, 0);
                int U12 = hm.U1(max, hm.L(72.0f), 0) + dq2Var.O1.d;
                float R1 = hm.R1(0.8f, hm.Q0(dq2Var.O1.d), max);
                f35Var.c(0, U1);
                f35Var.setBounds(0, getHeight() - U12, getWidth(), getHeight());
                f35Var.b(brb.p1(R1, brb.v0(i, dq2Var.J0)));
                f35Var.draw(canvas);
                break;
            case 10:
                if (((n23) this.b).U1) {
                    canvas.drawRect(r2.u0, 0.0f, getMeasuredWidth() - r2.u0, 1.0f, brb.j0);
                    break;
                }
                break;
            case 11:
                um umVar = ((xg3) this.b).o4;
                umVar.setBounds(0, 0, getWidth(), getHeight());
                umVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                j66 j66Var = (j66) this.b;
                if (j66Var.k2 - j66Var.j2 > 1) {
                    Paint U0 = brb.U0("paintDivider", j66Var.J0);
                    if (U0 == null) {
                        U0 = brb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(brb.v0(brb.e7, ((uk7) this.b).J0));
                break;
            case 24:
                fa8 fa8Var = (fa8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, fa8Var.c.size())));
                TextPaint textPaint = fa8Var.V;
                int max2 = Math.max(hm.L(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), hm.L(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(brb.w0(null, brb.C5, false));
                Paint paint = fa8Var.X;
                paint.setColor(brb.w0(null, brb.h5, false));
                RectF rectF = fa8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
                paint.setColor(brb.w0(null, brb.B5, false));
                rectF.set(hm.L(2.0f) + r11, hm.L(2.0f), r6 - hm.L(2.0f), getMeasuredHeight() - hm.L(2.0f));
                canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), hm.L(16.2f), textPaint);
                break;
            case 25:
                sb8 sb8Var = (sb8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, sb8Var.c.size())));
                TextPaint textPaint2 = sb8Var.i0;
                int max3 = Math.max(hm.L(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), hm.L(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(brb.w0(null, brb.C5, false));
                Paint paint2 = sb8Var.k0;
                paint2.setColor(brb.w0(null, sb8Var.v0, false));
                RectF rectF2 = sb8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), paint2);
                paint2.setColor(brb.w0(null, brb.B5, false));
                rectF2.set(hm.L(2.0f) + r3, hm.L(2.0f), r9 - hm.L(2.0f), getMeasuredHeight() - hm.L(2.0f));
                canvas.drawRoundRect(rectF2, hm.L(10.0f), hm.L(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), hm.L(16.2f), textPaint2);
                break;
            case 26:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 27:
                super.onDraw(canvas);
                ((xe8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ss0 ss0Var = (ss0) this.b;
                if (ss0Var.G) {
                    ss0Var.e.m(motionEvent, true);
                }
                return ss0Var.G;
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
                    i3 = (aVar.getMeasuredHeight() + i6) - hm.L(16.0f);
                } else {
                    int L = hm.L(140.0f) + ccVar.J;
                    if (hm.L(24.0f) + ccVar.E.getMeasuredHeight() > L) {
                        L = hm.L(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = L;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                v66 v66Var = ((ep0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, v66Var instanceof we4 ? ((we4) v66Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ss0 ss0Var = (ss0) this.b;
                int height = ss0Var.getHeight();
                d4d d4dVar = ss0Var.e;
                y3d y3dVar = d4dVar.p;
                if (y3dVar == null || (round = y3dVar.h) <= 0) {
                    round = Math.round(d4dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                nz0 nz0Var = (nz0) this.b;
                int i7 = nz0Var.q1;
                int L2 = (i7 == 0 ? hm.L(300.0f) : (int) (i7 * nz0Var.u1)) - (((nz0Var.A1 - nz0Var.B1) - nz0Var.C1) - nz0Var.D1);
                if (L2 < 1) {
                    L2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((x62) this.b).w.K, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((d82) ((s30) this.b).e).S0);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((z82) ((js) this.b).d).x, TLObject.FLAG_30));
                break;
            case 14:
                e35 e35Var = (e35) this.b;
                if (e35Var.I) {
                    i4 = (e35Var.p0().getMeasuredHeight() + e35Var.J) - hm.L(16.0f);
                    e35Var.K = i4;
                } else {
                    int L3 = hm.L(140.0f) + e35Var.J;
                    if (hm.L(24.0f) + e35Var.E.getMeasuredHeight() > L3) {
                        L3 = Math.max(L3, (hm.L(24.0f) + e35Var.E.getMeasuredHeight()) - e35Var.M);
                    }
                    i4 = L3;
                    e35Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                e35Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((qnb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((qnb) this.b).h()), hm.L(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f) + ((av5) this.b).c.i2, TLObject.FLAG_30));
                break;
            case 18:
                int L4 = hm.L(48.0f);
                gv5 gv5Var = ((cv5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L4 + gv5Var.i2 + gv5Var.o2, TLObject.FLAG_30));
                break;
            case 22:
                ((View) getParent()).getMeasuredHeight();
                ax7 ax7Var = (ax7) this.b;
                Integer num = ax7Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    ax7Var.h = i5;
                } else {
                    ax7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 28:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int L5 = hm.L(64.0f);
                    if (hm.L(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > L5) {
                        L5 = premiumPreviewFragment.V.getMeasuredHeight() + hm.L(8.0f);
                    }
                    premiumPreviewFragment.Z = L5;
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
                ss0 ss0Var = (ss0) this.b;
                return ss0Var.G && ss0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((h91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((bl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 29:
                super.setAlpha(f);
                View view3 = ((ProfileActivity) this.b).fragmentView;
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
                if (((qz4) this.b) != null) {
                    if (isAttachedToWindow()) {
                        qz4 qz4Var = (qz4) this.b;
                        if (qz4Var.i) {
                            qz4Var.i = false;
                            qz4Var.a();
                            gl3 gl3Var = qz4Var.h;
                            HashSet hashSet = ga6.n;
                            if (hashSet != null) {
                                hashSet.remove(gl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof qz4) {
                    this.b = (qz4) drawable;
                    if (isAttachedToWindow()) {
                        qz4 qz4Var2 = (qz4) this.b;
                        if (!qz4Var2.i) {
                            qz4Var2.i = true;
                            qz4Var2.a();
                            gl3 gl3Var2 = new gl3(qz4Var2, (byte) 12);
                            qz4Var2.h = gl3Var2;
                            ga6.a(gl3Var2);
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
                nz0 nz0Var = (nz0) this.b;
                int i = nz0.R1;
                nz0Var.b.invalidate();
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
    public tb(nz0 nz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = nz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
