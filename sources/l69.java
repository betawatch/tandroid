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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l69 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l69(Context context, f6c f6cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, f6cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(j6c.Ql, j6c.t5, j6c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(cm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                qtb qtbVar = (qtb) this.b;
                canvas.translate(qtbVar.g1.getX() + qtbVar.p0.getX(), qtbVar.g1.getY() + qtbVar.p0.getY());
                htb htbVar = qtbVar.g1;
                htbVar.k(canvas, htbVar.getBounds(), qtbVar.g1.getOver2Alpha());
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
            case 6:
                super.draw(canvas);
                tva tvaVar = (tva) this.b;
                rn0 rn0Var = tvaVar.P2;
                rn0Var.setBounds(0, (getMeasuredHeight() - tvaVar.A2.d) - cm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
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
            case 3:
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
            case 3:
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
            case 1:
                ga9 ga9Var = (ga9) obj;
                if (ga9Var.getVisibility() == 0) {
                    float alpha = ga9Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        ga9Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(cm.O(22.6f), cm.O(21.66f));
                ((lv9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = cm.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int T0 = cm.T0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int T02 = cm.T0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                hva hvaVar = (hva) obj;
                RectF rectF = hvaVar.n;
                Paint paint2 = hvaVar.h;
                if (T0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{T0, T02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = j6c.v0(null, j6c.Ej, false);
                ymb ymbVar = (ymb) obj;
                lg1 lg1Var = ymbVar.P;
                Paint paint3 = ymbVar.a;
                paint3.setColor(v0);
                Paint paint4 = ymbVar.b;
                paint4.setColor(v0);
                Paint paint5 = ymbVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(v18.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = ymbVar.d;
                paint6.setColor(j6c.v0(null, j6c.X5, false));
                canvas2.drawLine(cm.M(24.0f), cm.M(20.0f), getMeasuredWidth() - cm.M(24.0f), cm.M(20.0f), paint3);
                if (!ymbVar.e) {
                    float f = ymbVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        ymbVar.N = f2;
                        if (f2 < 0.0f) {
                            ymbVar.N = 0.0f;
                        }
                    }
                    int M2 = cm.M(24.0f);
                    if (ymbVar.e) {
                        int M3 = cm.M(24.0f) + ((int) ((getMeasuredWidth() - (cm.M(24.0f) << 1)) * ymbVar.J));
                        canvas2.drawLine(M2, cm.M(20.0f), cm.M(24.0f) + r2, cm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, cm.M(20.0f) - cm.M(3.0f), cm.M(3.0f) + M3, cm.M(3.0f) + cm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (ymbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (cm.M(24.0f) << 1)) * ymbVar.I);
                        if (measuredWidth < cm.M(1.0f)) {
                            measuredWidth = cm.M(1.0f);
                        }
                        int M4 = cm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, cm.M(20.0f), cm.M(24.0f) + measuredWidth, cm.M(20.0f), paint4);
                        canvas.drawRect(M4, cm.M(20.0f) - cm.M(3.0f), cm.M(3.0f) + M4, cm.M(3.0f) + cm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = ymbVar.O;
                    float f3 = ymbVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        ymbVar.N = f4;
                        if (f4 > 1.0f) {
                            ymbVar.N = 1.0f;
                            ymbVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        ymbVar.N = f5;
                        if (f5 < 0.0f) {
                            ymbVar.N = 0.0f;
                            ymbVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = cm.P;
                rectF2.set(cm.M(24.0f), cm.M(17.0f), getMeasuredWidth() - cm.M(24.0f), cm.M(23.0f));
                lg1Var.f = getMeasuredWidth();
                lg1Var.a(cm.M(3.0f), canvas2, rectF2, null);
                int M22 = cm.M(24.0f);
                if (ymbVar.e) {
                }
                if (ymbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(j6c.u0(j6c.Y6, ((tuc) obj).K0));
                break;
            case 17:
                hcd hcdVar = (hcd) obj;
                float e = hcdVar.O.e(false, hcdVar.N);
                if (hcdVar.V != null && getWidth() > 0) {
                    hcdVar.b(canvas2, e);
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
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                xga xgaVar = (xga) this.b;
                int[] iArr = xgaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = xgaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                cm.Z1(xgaVar.c, rect, xgaVar.M, xgaVar.e);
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
            case 3:
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(24.0f));
                break;
            case 4:
            case 5:
            case 6:
            case 8:
            case 13:
            default:
                super.onMeasure(i, i2);
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((qva) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((e2b) obj).getMeasuredHeight());
                break;
            case 10:
                fhb fhbVar = (fhb) obj;
                if (fhbVar.L) {
                    M = (fhbVar.w0().getMeasuredHeight() + fhbVar.M) - cm.M(16.0f);
                } else {
                    int M3 = cm.M(140.0f) + fhbVar.M;
                    M = cm.M(24.0f) + fhbVar.H.getMeasuredHeight() > M3 ? cm.M(24.0f) + fhbVar.H.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                lkb lkbVar = ((dkb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - cm.M(4.0f);
                int i3 = lkbVar.s3;
                int max = Math.max(i3 > 0 ? cm.M(4.0f) + i3 : 0, (int) (size - Math.min(cm.M(4.0f) + ((r6.b() - 1) * size2), lkbVar.j3 * size2)));
                lkbVar.r3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                c0c c0cVar = (c0c) obj;
                if (c0cVar.L) {
                    M2 = (c0cVar.w0().getMeasuredHeight() + c0cVar.M) - cm.M(16.0f);
                } else {
                    int M4 = cm.M(140.0f) + c0cVar.M;
                    M2 = cm.M(24.0f) + c0cVar.H.getMeasuredHeight() > M4 ? cm.M(24.0f) + c0cVar.H.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M2 - 0.0f), TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 15:
                super.setAlpha(f);
                View view2 = ((lic) obj).fragmentView;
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
            case 8:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l69(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
