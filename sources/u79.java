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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u79 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u79(Context context, krd krdVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, krdVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(ord.Ql, ord.t5, ord.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(an.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                lvb lvbVar = (lvb) this.b;
                canvas.translate(lvbVar.g1.getX() + lvbVar.p0.getX(), lvbVar.g1.getY() + lvbVar.p0.getY());
                cvb cvbVar = lvbVar.g1;
                cvbVar.k(canvas, cvbVar.getBounds(), lvbVar.g1.getOver2Alpha());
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
                bxa bxaVar = (bxa) this.b;
                no0 no0Var = bxaVar.P2;
                no0Var.setBounds(0, (getMeasuredHeight() - bxaVar.A2.d) - an.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                no0Var.draw(canvas);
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
                rb9 rb9Var = (rb9) obj;
                if (rb9Var.getVisibility() == 0) {
                    float alpha = rb9Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        rb9Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(an.O(22.6f), an.O(21.66f));
                ((ww9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = an.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int U0 = an.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = an.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                pwa pwaVar = (pwa) obj;
                RectF rectF = pwaVar.n;
                Paint paint2 = pwaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = ord.v0(null, ord.Ej, false);
                oob oobVar = (oob) obj;
                dh1 dh1Var = oobVar.P;
                Paint paint3 = oobVar.a;
                paint3.setColor(v0);
                Paint paint4 = oobVar.b;
                paint4.setColor(v0);
                Paint paint5 = oobVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(e38.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = oobVar.d;
                paint6.setColor(ord.v0(null, ord.X5, false));
                canvas2.drawLine(an.M(24.0f), an.M(20.0f), getMeasuredWidth() - an.M(24.0f), an.M(20.0f), paint3);
                if (!oobVar.e) {
                    float f = oobVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        oobVar.N = f2;
                        if (f2 < 0.0f) {
                            oobVar.N = 0.0f;
                        }
                    }
                    int M2 = an.M(24.0f);
                    if (oobVar.e) {
                        int M3 = an.M(24.0f) + ((int) ((getMeasuredWidth() - (an.M(24.0f) << 1)) * oobVar.J));
                        canvas2.drawLine(M2, an.M(20.0f), an.M(24.0f) + r2, an.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, an.M(20.0f) - an.M(3.0f), an.M(3.0f) + M3, an.M(3.0f) + an.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (oobVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (an.M(24.0f) << 1)) * oobVar.I);
                        if (measuredWidth < an.M(1.0f)) {
                            measuredWidth = an.M(1.0f);
                        }
                        int M4 = an.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, an.M(20.0f), an.M(24.0f) + measuredWidth, an.M(20.0f), paint4);
                        canvas.drawRect(M4, an.M(20.0f) - an.M(3.0f), an.M(3.0f) + M4, an.M(3.0f) + an.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = oobVar.O;
                    float f3 = oobVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        oobVar.N = f4;
                        if (f4 > 1.0f) {
                            oobVar.N = 1.0f;
                            oobVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        oobVar.N = f5;
                        if (f5 < 0.0f) {
                            oobVar.N = 0.0f;
                            oobVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = an.P;
                rectF2.set(an.M(24.0f), an.M(17.0f), getMeasuredWidth() - an.M(24.0f), an.M(23.0f));
                dh1Var.f = getMeasuredWidth();
                dh1Var.a(an.M(3.0f), canvas2, rectF2, null);
                int M22 = an.M(24.0f);
                if (oobVar.e) {
                }
                if (oobVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(ord.u0(ord.Y6, ((gge) obj).K0));
                break;
            case 17:
                cye cyeVar = (cye) obj;
                float f6 = cyeVar.O.f(false, cyeVar.N);
                if (cyeVar.V != null && getWidth() > 0) {
                    cyeVar.b(canvas2, f6);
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
                fia fiaVar = (fia) this.b;
                int[] iArr = fiaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = fiaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                an.a2(fiaVar.c, rect, fiaVar.M, fiaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((ywa) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((k3b) obj).getMeasuredHeight());
                break;
            case 10:
                wib wibVar = (wib) obj;
                if (wibVar.L) {
                    M = (wibVar.x0().getMeasuredHeight() + wibVar.M) - an.M(16.0f);
                } else {
                    int M3 = an.M(140.0f) + wibVar.M;
                    M = an.M(24.0f) + wibVar.H.getMeasuredHeight() > M3 ? an.M(24.0f) + wibVar.H.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                bmb bmbVar = ((tlb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - an.M(4.0f);
                int i3 = bmbVar.r3;
                int max = Math.max(i3 > 0 ? an.M(4.0f) + i3 : 0, (int) (size - Math.min(an.M(4.0f) + ((r6.b() - 1) * size2), bmbVar.i3 * size2)));
                bmbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                ild ildVar = (ild) obj;
                if (ildVar.L) {
                    M2 = (ildVar.x0().getMeasuredHeight() + ildVar.M) - an.M(16.0f);
                } else {
                    int M4 = an.M(140.0f) + ildVar.M;
                    M2 = an.M(24.0f) + ildVar.H.getMeasuredHeight() > M4 ? an.M(24.0f) + ildVar.H.getMeasuredHeight() : M4;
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
                View view2 = ((u3e) obj).fragmentView;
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
    public /* synthetic */ u79(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
