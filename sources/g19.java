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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g19 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g19(Context context, k0c k0cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, k0cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(p0c.Ql, p0c.t5, p0c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(bm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                xnb xnbVar = (xnb) this.b;
                canvas.translate(xnbVar.d1.getX() + xnbVar.m0.getX(), xnbVar.d1.getY() + xnbVar.m0.getY());
                onb onbVar = xnbVar.d1;
                onbVar.k(canvas, onbVar.getBounds(), xnbVar.d1.getOver2Alpha());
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
                tpa tpaVar = (tpa) this.b;
                ym0 ym0Var = tpaVar.M2;
                ym0Var.setBounds(0, (getMeasuredHeight() - tpaVar.x2.d) - bm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                ym0Var.draw(canvas);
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
                e59 e59Var = (e59) obj;
                if (e59Var.getVisibility() == 0) {
                    float alpha = e59Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        e59Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(bm.O(22.6f), bm.O(21.66f));
                ((jq9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = bm.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).P.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int U0 = bm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = bm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                hpa hpaVar = (hpa) obj;
                RectF rectF = hpaVar.n;
                Paint paint2 = hpaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = p0c.v0(null, p0c.Ej, false);
                ahb ahbVar = (ahb) obj;
                qf1 qf1Var = ahbVar.M;
                Paint paint3 = ahbVar.a;
                paint3.setColor(v0);
                Paint paint4 = ahbVar.b;
                paint4.setColor(v0);
                Paint paint5 = ahbVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(xw7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = ahbVar.d;
                paint6.setColor(p0c.v0(null, p0c.X5, false));
                canvas2.drawLine(bm.M(24.0f), bm.M(20.0f), getMeasuredWidth() - bm.M(24.0f), bm.M(20.0f), paint3);
                if (!ahbVar.e) {
                    float f = ahbVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        ahbVar.K = f2;
                        if (f2 < 0.0f) {
                            ahbVar.K = 0.0f;
                        }
                    }
                    int M2 = bm.M(24.0f);
                    if (ahbVar.e) {
                        int M3 = bm.M(24.0f) + ((int) ((getMeasuredWidth() - (bm.M(24.0f) << 1)) * ahbVar.G));
                        canvas2.drawLine(M2, bm.M(20.0f), bm.M(24.0f) + r2, bm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, bm.M(20.0f) - bm.M(3.0f), bm.M(3.0f) + M3, bm.M(3.0f) + bm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (ahbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (bm.M(24.0f) << 1)) * ahbVar.F);
                        if (measuredWidth < bm.M(1.0f)) {
                            measuredWidth = bm.M(1.0f);
                        }
                        int M4 = bm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, bm.M(20.0f), bm.M(24.0f) + measuredWidth, bm.M(20.0f), paint4);
                        canvas.drawRect(M4, bm.M(20.0f) - bm.M(3.0f), bm.M(3.0f) + M4, bm.M(3.0f) + bm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = ahbVar.L;
                    float f3 = ahbVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        ahbVar.K = f4;
                        if (f4 > 1.0f) {
                            ahbVar.K = 1.0f;
                            ahbVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        ahbVar.K = f5;
                        if (f5 < 0.0f) {
                            ahbVar.K = 0.0f;
                            ahbVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = bm.P;
                rectF2.set(bm.M(24.0f), bm.M(17.0f), getMeasuredWidth() - bm.M(24.0f), bm.M(23.0f));
                qf1Var.f = getMeasuredWidth();
                qf1Var.a(bm.M(3.0f), canvas2, rectF2, null);
                int M22 = bm.M(24.0f);
                if (ahbVar.e) {
                }
                if (ahbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(p0c.u0(p0c.Y6, ((toc) obj).H0));
                break;
            case 17:
                f5d f5dVar = (f5d) obj;
                float f6 = f5dVar.L.f(false, f5dVar.K);
                if (f5dVar.S != null && getWidth() > 0) {
                    f5dVar.b(canvas2, f6);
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
                yaa yaaVar = (yaa) this.b;
                int[] iArr = yaaVar.H;
                getLocationOnScreen(iArr);
                Rect rect = yaaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                bm.a2(yaaVar.c, rect, yaaVar.J, yaaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((qpa) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((bwa) obj).getMeasuredHeight());
                break;
            case 10:
                fbb fbbVar = (fbb) obj;
                if (fbbVar.I) {
                    M = (fbbVar.q0().getMeasuredHeight() + fbbVar.J) - bm.M(16.0f);
                } else {
                    int M3 = bm.M(140.0f) + fbbVar.J;
                    M = bm.M(24.0f) + fbbVar.E.getMeasuredHeight() > M3 ? bm.M(24.0f) + fbbVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                neb nebVar = ((feb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - bm.M(4.0f);
                int i3 = nebVar.o3;
                int max = Math.max(i3 > 0 ? bm.M(4.0f) + i3 : 0, (int) (size - Math.min(bm.M(4.0f) + ((r6.b() - 1) * size2), nebVar.f3 * size2)));
                nebVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                hub hubVar = (hub) obj;
                if (hubVar.I) {
                    M2 = (hubVar.q0().getMeasuredHeight() + hubVar.J) - bm.M(16.0f);
                } else {
                    int M4 = bm.M(140.0f) + hubVar.J;
                    M2 = bm.M(24.0f) + hubVar.E.getMeasuredHeight() > M4 ? bm.M(24.0f) + hubVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((scc) obj).fragmentView;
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
    public /* synthetic */ g19(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
