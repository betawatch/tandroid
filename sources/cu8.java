// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.y;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cu8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu8(Context context, wie wieVar) {
        super(context);
        this.a = (byte) 4;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, wieVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(aje.Ql, aje.t5, aje.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(nm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 14:
                canvas.save();
                xjb xjbVar = (xjb) this.b;
                canvas.translate(xjbVar.g1.getX() + xjbVar.p0.getX(), xjbVar.g1.getY() + xjbVar.p0.getY());
                njb njbVar = xjbVar.g1;
                njbVar.k(canvas, njbVar.getBounds(), xjbVar.g1.getOver2Alpha());
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 7:
                super.draw(canvas);
                rma rmaVar = (rma) this.b;
                rn0 rn0Var = rmaVar.P2;
                rn0Var.setBounds(0, (getMeasuredHeight() - rmaVar.A2.d) - nm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rn0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
                super.onAttachedToWindow();
                ((CheckBoxBase) this.b).l = true;
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 4:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0163  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                w29 w29Var = (w29) obj;
                if (w29Var.getVisibility() == 0) {
                    float alpha = w29Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        w29Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 3:
                canvas2.save();
                canvas2.translate(nm.O(22.6f), nm.O(21.66f));
                ((rn9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 4:
                int M = nm.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 5:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 9:
                super.onDraw(canvas);
                int U0 = nm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = nm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                fma fmaVar = (fma) obj;
                RectF rectF = fmaVar.n;
                Paint paint2 = fmaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), paint2);
                break;
            case 13:
                super.onDraw(canvas);
                int v0 = aje.v0(null, aje.Ej, false);
                fdb fdbVar = (fdb) obj;
                uf1 uf1Var = fdbVar.P;
                Paint paint3 = fdbVar.a;
                paint3.setColor(v0);
                Paint paint4 = fdbVar.b;
                paint4.setColor(v0);
                Paint paint5 = fdbVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(yv7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = fdbVar.d;
                paint6.setColor(aje.v0(null, aje.X5, false));
                canvas2.drawLine(nm.M(24.0f), nm.M(20.0f), getMeasuredWidth() - nm.M(24.0f), nm.M(20.0f), paint3);
                if (!fdbVar.e) {
                    float f = fdbVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        fdbVar.N = f2;
                        if (f2 < 0.0f) {
                            fdbVar.N = 0.0f;
                        }
                    }
                    int M2 = nm.M(24.0f);
                    if (fdbVar.e) {
                        int M3 = nm.M(24.0f) + ((int) ((getMeasuredWidth() - (nm.M(24.0f) << 1)) * fdbVar.J));
                        canvas2.drawLine(M2, nm.M(20.0f), nm.M(24.0f) + r2, nm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, nm.M(20.0f) - nm.M(3.0f), nm.M(3.0f) + M3, nm.M(3.0f) + nm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (fdbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (nm.M(24.0f) << 1)) * fdbVar.I);
                        if (measuredWidth < nm.M(1.0f)) {
                            measuredWidth = nm.M(1.0f);
                        }
                        int M4 = nm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, nm.M(20.0f), nm.M(24.0f) + measuredWidth, nm.M(20.0f), paint4);
                        canvas.drawRect(M4, nm.M(20.0f) - nm.M(3.0f), nm.M(3.0f) + M4, nm.M(3.0f) + nm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = fdbVar.O;
                    float f3 = fdbVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        fdbVar.N = f4;
                        if (f4 > 1.0f) {
                            fdbVar.N = 1.0f;
                            fdbVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        fdbVar.N = f5;
                        if (f5 < 0.0f) {
                            fdbVar.N = 0.0f;
                            fdbVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = nm.P;
                rectF2.set(nm.M(24.0f), nm.M(17.0f), getMeasuredWidth() - nm.M(24.0f), nm.M(23.0f));
                uf1Var.f = getMeasuredWidth();
                uf1Var.a(nm.M(3.0f), canvas2, rectF2, null);
                int M22 = nm.M(24.0f);
                if (fdbVar.e) {
                }
                if (fdbVar.e) {
                }
                break;
            case 17:
                canvas2.drawColor(aje.u0(aje.Y6, ((u6f) obj).K0));
                break;
            case 18:
                oof oofVar = (oof) obj;
                float f6 = oofVar.O.f(false, oofVar.N);
                if (oofVar.V != null && getWidth() > 0) {
                    oofVar.b(canvas2, f6);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                l8a l8aVar = (l8a) this.b;
                int[] iArr = l8aVar.K;
                getLocationOnScreen(iArr);
                Rect rect = l8aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                nm.a2(l8aVar.c, rect, l8aVar.M, l8aVar.e);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M3 = nm.M(64.0f);
                    if (nm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M3) {
                        M3 = premiumPreviewFragment.Y.getMeasuredHeight() + nm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, TLObject.FLAG_30));
                break;
            case 4:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(24.0f));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((oma) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 10:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((msa) obj).getMeasuredHeight());
                break;
            case 11:
                s7b s7bVar = (s7b) obj;
                if (s7bVar.L) {
                    M = (s7bVar.x0().getMeasuredHeight() + s7bVar.M) - nm.M(16.0f);
                } else {
                    int M4 = nm.M(140.0f) + s7bVar.M;
                    M = nm.M(24.0f) + s7bVar.H.getMeasuredHeight() > M4 ? nm.M(24.0f) + s7bVar.H.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 12:
                tab tabVar = ((lab) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - nm.M(4.0f);
                int i3 = tabVar.r3;
                int max = Math.max(i3 > 0 ? nm.M(4.0f) + i3 : 0, (int) (size - Math.min(nm.M(4.0f) + ((r7.b() - 1) * size2), tabVar.i3 * size2)));
                tabVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), TLObject.FLAG_30));
                break;
            case 15:
                ade adeVar = (ade) obj;
                if (adeVar.L) {
                    M2 = (adeVar.x0().getMeasuredHeight() + adeVar.M) - nm.M(16.0f);
                } else {
                    int M5 = nm.M(140.0f) + adeVar.M;
                    M2 = nm.M(24.0f) + adeVar.H.getMeasuredHeight() > M5 ? nm.M(24.0f) + adeVar.H.getMeasuredHeight() : M5;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M2 - 0.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 16:
                super.setAlpha(f);
                View view2 = ((uue) obj).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 9:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cu8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
