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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(LaunchActivity launchActivity, v95 v95Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = v95Var;
        ep7.i(this);
        setOnClickListener(new se3(this, launchActivity, (byte) 24));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rl0 rl0Var = ((ga2) this.b).M;
                if (rl0Var != null) {
                    rl0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                v95 v95Var = (v95) this.b;
                if (v95Var != null && v95Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                rz5 rz5Var = ((he8) this.b).G0;
                if (rz5Var != null) {
                    rz5Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                uy7 uy7Var = ((ndb) this.b).y0;
                if (uy7Var != null) {
                    uy7Var.d(canvas);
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
                ((enb) this.b).e(canvas, (getMeasuredWidth() - ((enb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                uy4 uy4Var = (uy4) this.b;
                if (uy4Var != null && !uy4Var.i) {
                    uy4Var.i = true;
                    uy4Var.a();
                    ik3 ik3Var = new ik3(uy4Var, (byte) 12);
                    uy4Var.h = ik3Var;
                    l96.a(ik3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                v95 v95Var = (v95) this.b;
                if (v95Var != null) {
                    v95Var.g = this;
                    int i = 0;
                    while (true) {
                        w95[] w95VarArr = v95Var.c;
                        if (i >= w95VarArr.length) {
                            break;
                        } else {
                            w95 w95Var = w95VarArr[i];
                            w95Var.i.add(this);
                            w95Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((qw7) this.b).f = true;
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
                uy4 uy4Var = (uy4) this.b;
                if (uy4Var != null && uy4Var.i) {
                    uy4Var.i = false;
                    uy4Var.a();
                    ik3 ik3Var = uy4Var.h;
                    HashSet hashSet = l96.n;
                    if (hashSet != null) {
                        hashSet.remove(ik3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                v95 v95Var = (v95) this.b;
                if (v95Var != null && v95Var.g != this) {
                    while (true) {
                        w95[] w95VarArr = v95Var.c;
                        if (i >= w95VarArr.length) {
                            v95Var.g = null;
                            break;
                        } else {
                            w95 w95Var = w95VarArr[i];
                            w95Var.i.remove(this);
                            w95Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((qw7) this.b).f = false;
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
                sr0 sr0Var = (sr0) this.b;
                canvas.drawColor(sr0Var.s);
                if (sr0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                gp2 gp2Var = (gp2) this.b;
                k25 k25Var = gp2Var.E1;
                float max = Math.max(gp2Var.l1.e, gp2Var.m1.e);
                k25 k25Var2 = gp2Var.D1;
                k25Var2.c(gl.M(42.0f) + gp2Var.O1.b, 0);
                k25Var2.setBounds(0, 0, getWidth(), gl.M(56.0f) + gp2Var.O1.b);
                int i = pqb.a7;
                k25Var2.b(pqb.p1(gl.S1(1.0f, 0.8f, max), pqb.v0(i, gp2Var.J0)));
                k25Var2.draw(canvas);
                if (gp2Var.H1) {
                    max = 1.0f;
                }
                int V1 = gl.V1(max, gl.M(48.0f) + gp2Var.O1.d, 0);
                int V12 = gl.V1(max, gl.M(72.0f), 0) + gp2Var.O1.d;
                float S1 = gl.S1(0.8f, gl.R0(gp2Var.O1.d), max);
                k25Var.c(0, V1);
                k25Var.setBounds(0, getHeight() - V12, getWidth(), getHeight());
                k25Var.b(pqb.p1(S1, pqb.v0(i, gp2Var.J0)));
                k25Var.draw(canvas);
                break;
            case 10:
                if (((q13) this.b).U1) {
                    canvas.drawRect(r2.u0, 0.0f, getMeasuredWidth() - r2.u0, 1.0f, pqb.j0);
                    break;
                }
                break;
            case 11:
                tl tlVar = ((xf3) this.b).o4;
                tlVar.setBounds(0, 0, getWidth(), getHeight());
                tlVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                o56 o56Var = (o56) this.b;
                if (o56Var.k2 - o56Var.j2 > 1) {
                    Paint U0 = pqb.U0("paintDivider", o56Var.J0);
                    if (U0 == null) {
                        U0 = pqb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(pqb.v0(pqb.e7, ((zj7) this.b).J0));
                break;
            case 25:
                u98 u98Var = (u98) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, u98Var.c.size())));
                TextPaint textPaint = u98Var.T;
                int max2 = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), gl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(pqb.w0(null, pqb.C5, false));
                Paint paint = u98Var.V;
                paint.setColor(pqb.w0(null, pqb.h5, false));
                RectF rectF = u98Var.U;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
                paint.setColor(pqb.w0(null, pqb.B5, false));
                rectF.set(gl.M(2.0f) + r11, gl.M(2.0f), r6 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), gl.M(16.2f), textPaint);
                break;
            case 26:
                jb8 jb8Var = (jb8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, jb8Var.c.size())));
                TextPaint textPaint2 = jb8Var.i0;
                int max3 = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), gl.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(pqb.w0(null, pqb.C5, false));
                Paint paint2 = jb8Var.k0;
                paint2.setColor(pqb.w0(null, jb8Var.v0, false));
                RectF rectF2 = jb8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint2);
                paint2.setColor(pqb.w0(null, pqb.B5, false));
                rectF2.set(gl.M(2.0f) + r3, gl.M(2.0f), r9 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF2, gl.M(10.0f), gl.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), gl.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((ne8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                sr0 sr0Var = (sr0) this.b;
                if (sr0Var.G) {
                    sr0Var.e.m(motionEvent, true);
                }
                return sr0Var.G;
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
                a66 a66Var = ((eo0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, a66Var instanceof pe4 ? ((pe4) a66Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                sr0 sr0Var = (sr0) this.b;
                int height = sr0Var.getHeight();
                s3d s3dVar = sr0Var.e;
                n3d n3dVar = s3dVar.p;
                if (n3dVar == null || (round = n3dVar.h) <= 0) {
                    round = Math.round(s3dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                oy0 oy0Var = (oy0) this.b;
                int i7 = oy0Var.q1;
                int M2 = (i7 == 0 ? gl.M(300.0f) : (int) (i7 * oy0Var.u1)) - (((oy0Var.A1 - oy0Var.B1) - oy0Var.C1) - oy0Var.D1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((a62) this.b).w.K, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((g72) ((s20) this.b).e).S0);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((c82) ((jr) this.b).d).x, TLObject.FLAG_30));
                break;
            case 14:
                j25 j25Var = (j25) this.b;
                if (j25Var.I) {
                    i4 = (j25Var.n0().getMeasuredHeight() + j25Var.J) - gl.M(16.0f);
                    j25Var.K = i4;
                } else {
                    int M3 = gl.M(140.0f) + j25Var.J;
                    if (gl.M(24.0f) + j25Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (gl.M(24.0f) + j25Var.E.getMeasuredHeight()) - j25Var.M);
                    }
                    i4 = M3;
                    j25Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                j25Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((enb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((enb) this.b).h()), gl.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f) + ((fu5) this.b).c.i2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = gl.M(48.0f);
                lu5 lu5Var = ((hu5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + lu5Var.i2 + lu5Var.o2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                qw7 qw7Var = (qw7) this.b;
                Integer num = qw7Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    qw7Var.h = i5;
                } else {
                    qw7Var.h = 0;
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
                sr0 sr0Var = (sr0) this.b;
                return sr0Var.G && sr0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((g81) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((dk3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((zn7) this.b).fragmentView;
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
                if (((uy4) this.b) != null) {
                    if (isAttachedToWindow()) {
                        uy4 uy4Var = (uy4) this.b;
                        if (uy4Var.i) {
                            uy4Var.i = false;
                            uy4Var.a();
                            ik3 ik3Var = uy4Var.h;
                            HashSet hashSet = l96.n;
                            if (hashSet != null) {
                                hashSet.remove(ik3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof uy4) {
                    this.b = (uy4) drawable;
                    if (isAttachedToWindow()) {
                        uy4 uy4Var2 = (uy4) this.b;
                        if (!uy4Var2.i) {
                            uy4Var2.i = true;
                            uy4Var2.a();
                            ik3 ik3Var2 = new ik3(uy4Var2, (byte) 12);
                            uy4Var2.h = ik3Var2;
                            l96.a(ik3Var2);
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
                oy0 oy0Var = (oy0) this.b;
                int i = oy0.R1;
                oy0Var.b.invalidate();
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
    public sb(oy0 oy0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = oy0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
