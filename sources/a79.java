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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a79 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a79(Context context, z6c z6cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, z6cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(d7c.Ql, d7c.t5, d7c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(cn.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                uub uubVar = (uub) this.b;
                canvas.translate(uubVar.g1.getX() + uubVar.p0.getX(), uubVar.g1.getY() + uubVar.p0.getY());
                kub kubVar = uubVar.g1;
                kubVar.k(canvas, kubVar.getBounds(), uubVar.g1.getOver2Alpha());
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
                jwa jwaVar = (jwa) this.b;
                qo0 qo0Var = jwaVar.P2;
                qo0Var.setBounds(0, (getMeasuredHeight() - jwaVar.A2.d) - cn.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                qo0Var.draw(canvas);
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
                wa9 wa9Var = (wa9) obj;
                if (wa9Var.getVisibility() == 0) {
                    float alpha = wa9Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        wa9Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(cn.O(22.6f), cn.O(21.66f));
                ((dw9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = cn.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int U0 = cn.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = cn.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                xva xvaVar = (xva) obj;
                RectF rectF = xvaVar.n;
                Paint paint2 = xvaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = d7c.v0(null, d7c.Ej, false);
                wnb wnbVar = (wnb) obj;
                hh1 hh1Var = wnbVar.P;
                Paint paint3 = wnbVar.a;
                paint3.setColor(v0);
                Paint paint4 = wnbVar.b;
                paint4.setColor(v0);
                Paint paint5 = wnbVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(v28.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = wnbVar.d;
                paint6.setColor(d7c.v0(null, d7c.X5, false));
                canvas2.drawLine(cn.M(24.0f), cn.M(20.0f), getMeasuredWidth() - cn.M(24.0f), cn.M(20.0f), paint3);
                if (!wnbVar.e) {
                    float f = wnbVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        wnbVar.N = f2;
                        if (f2 < 0.0f) {
                            wnbVar.N = 0.0f;
                        }
                    }
                    int M2 = cn.M(24.0f);
                    if (wnbVar.e) {
                        int M3 = cn.M(24.0f) + ((int) ((getMeasuredWidth() - (cn.M(24.0f) << 1)) * wnbVar.J));
                        canvas2.drawLine(M2, cn.M(20.0f), cn.M(24.0f) + r2, cn.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, cn.M(20.0f) - cn.M(3.0f), cn.M(3.0f) + M3, cn.M(3.0f) + cn.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (wnbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (cn.M(24.0f) << 1)) * wnbVar.I);
                        if (measuredWidth < cn.M(1.0f)) {
                            measuredWidth = cn.M(1.0f);
                        }
                        int M4 = cn.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, cn.M(20.0f), cn.M(24.0f) + measuredWidth, cn.M(20.0f), paint4);
                        canvas.drawRect(M4, cn.M(20.0f) - cn.M(3.0f), cn.M(3.0f) + M4, cn.M(3.0f) + cn.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = wnbVar.O;
                    float f3 = wnbVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        wnbVar.N = f4;
                        if (f4 > 1.0f) {
                            wnbVar.N = 1.0f;
                            wnbVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        wnbVar.N = f5;
                        if (f5 < 0.0f) {
                            wnbVar.N = 0.0f;
                            wnbVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = cn.P;
                rectF2.set(cn.M(24.0f), cn.M(17.0f), getMeasuredWidth() - cn.M(24.0f), cn.M(23.0f));
                hh1Var.f = getMeasuredWidth();
                hh1Var.a(cn.M(3.0f), canvas2, rectF2, null);
                int M22 = cn.M(24.0f);
                if (wnbVar.e) {
                }
                if (wnbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(d7c.u0(d7c.Y6, ((svc) obj).K0));
                break;
            case 17:
                kdd kddVar = (kdd) obj;
                float f6 = kddVar.O.f(false, kddVar.N);
                if (kddVar.V != null && getWidth() > 0) {
                    kddVar.b(canvas2, f6);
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
                mha mhaVar = (mha) this.b;
                int[] iArr = mhaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = mhaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                cn.a2(mhaVar.c, rect, mhaVar.M, mhaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((gwa) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((s2b) obj).getMeasuredHeight());
                break;
            case 10:
                eib eibVar = (eib) obj;
                if (eibVar.L) {
                    M = (eibVar.x0().getMeasuredHeight() + eibVar.M) - cn.M(16.0f);
                } else {
                    int M3 = cn.M(140.0f) + eibVar.M;
                    M = cn.M(24.0f) + eibVar.H.getMeasuredHeight() > M3 ? cn.M(24.0f) + eibVar.H.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                jlb jlbVar = ((blb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - cn.M(4.0f);
                int i3 = jlbVar.r3;
                int max = Math.max(i3 > 0 ? cn.M(4.0f) + i3 : 0, (int) (size - Math.min(cn.M(4.0f) + ((r6.b() - 1) * size2), jlbVar.i3 * size2)));
                jlbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                x0c x0cVar = (x0c) obj;
                if (x0cVar.L) {
                    M2 = (x0cVar.x0().getMeasuredHeight() + x0cVar.M) - cn.M(16.0f);
                } else {
                    int M4 = cn.M(140.0f) + x0cVar.M;
                    M2 = cn.M(24.0f) + x0cVar.H.getMeasuredHeight() > M4 ? cn.M(24.0f) + x0cVar.H.getMeasuredHeight() : M4;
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
                View view2 = ((gjc) obj).fragmentView;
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
    public /* synthetic */ a79(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
