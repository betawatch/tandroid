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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pz8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz8(Context context, yxb yxbVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, yxbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(cyb.Ql, cyb.t5, cyb.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(bm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                ulb ulbVar = (ulb) this.b;
                canvas.translate(ulbVar.d1.getX() + ulbVar.m0.getX(), ulbVar.d1.getY() + ulbVar.m0.getY());
                klb klbVar = ulbVar.d1;
                klbVar.k(canvas, klbVar.getBounds(), ulbVar.d1.getOver2Alpha());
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
                tna tnaVar = (tna) this.b;
                an0 an0Var = tnaVar.M2;
                an0Var.setBounds(0, (getMeasuredHeight() - tnaVar.x2.d) - bm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                an0Var.draw(canvas);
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
                l39 l39Var = (l39) obj;
                if (l39Var.getVisibility() == 0) {
                    float alpha = l39Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        l39Var.a(canvas2, true);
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
                ((lo9) obj).c.draw(canvas2);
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
                int T0 = bm.T0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int T02 = bm.T0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                gna gnaVar = (gna) obj;
                RectF rectF = gnaVar.n;
                Paint paint2 = gnaVar.h;
                if (T0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{T0, T02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = cyb.v0(null, cyb.Ej, false);
                dfb dfbVar = (dfb) obj;
                tf1 tf1Var = dfbVar.M;
                Paint paint3 = dfbVar.a;
                paint3.setColor(v0);
                Paint paint4 = dfbVar.b;
                paint4.setColor(v0);
                Paint paint5 = dfbVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(rv7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = dfbVar.d;
                paint6.setColor(cyb.v0(null, cyb.X5, false));
                canvas2.drawLine(bm.M(24.0f), bm.M(20.0f), getMeasuredWidth() - bm.M(24.0f), bm.M(20.0f), paint3);
                if (!dfbVar.e) {
                    float f = dfbVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        dfbVar.K = f2;
                        if (f2 < 0.0f) {
                            dfbVar.K = 0.0f;
                        }
                    }
                    int M2 = bm.M(24.0f);
                    if (dfbVar.e) {
                        int M3 = bm.M(24.0f) + ((int) ((getMeasuredWidth() - (bm.M(24.0f) << 1)) * dfbVar.G));
                        canvas2.drawLine(M2, bm.M(20.0f), bm.M(24.0f) + r2, bm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, bm.M(20.0f) - bm.M(3.0f), bm.M(3.0f) + M3, bm.M(3.0f) + bm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (dfbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (bm.M(24.0f) << 1)) * dfbVar.F);
                        if (measuredWidth < bm.M(1.0f)) {
                            measuredWidth = bm.M(1.0f);
                        }
                        int M4 = bm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, bm.M(20.0f), bm.M(24.0f) + measuredWidth, bm.M(20.0f), paint4);
                        canvas.drawRect(M4, bm.M(20.0f) - bm.M(3.0f), bm.M(3.0f) + M4, bm.M(3.0f) + bm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = dfbVar.L;
                    float f3 = dfbVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        dfbVar.K = f4;
                        if (f4 > 1.0f) {
                            dfbVar.K = 1.0f;
                            dfbVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        dfbVar.K = f5;
                        if (f5 < 0.0f) {
                            dfbVar.K = 0.0f;
                            dfbVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = bm.P;
                rectF2.set(bm.M(24.0f), bm.M(17.0f), getMeasuredWidth() - bm.M(24.0f), bm.M(23.0f));
                tf1Var.f = getMeasuredWidth();
                tf1Var.a(bm.M(3.0f), canvas2, rectF2, null);
                int M22 = bm.M(24.0f);
                if (dfbVar.e) {
                }
                if (dfbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(cyb.u0(cyb.Y6, ((ylc) obj).H0));
                break;
            case 17:
                u1d u1dVar = (u1d) obj;
                float e = u1dVar.L.e(false, u1dVar.K);
                if (u1dVar.R != null && getWidth() > 0) {
                    u1dVar.b(canvas2, e);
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
                a9a a9aVar = (a9a) this.b;
                int[] iArr = a9aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = a9aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                bm.Z1(a9aVar.c, rect, a9aVar.J, a9aVar.e);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((qna) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((hua) obj).getMeasuredHeight());
                break;
            case 10:
                j9b j9bVar = (j9b) obj;
                if (j9bVar.I) {
                    M = (j9bVar.q0().getMeasuredHeight() + j9bVar.J) - bm.M(16.0f);
                } else {
                    int M3 = bm.M(140.0f) + j9bVar.J;
                    M = bm.M(24.0f) + j9bVar.E.getMeasuredHeight() > M3 ? bm.M(24.0f) + j9bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                qcb qcbVar = ((icb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - bm.M(4.0f);
                int i3 = qcbVar.p3;
                int max = Math.max(i3 > 0 ? bm.M(4.0f) + i3 : 0, (int) (size - Math.min(bm.M(4.0f) + ((r6.b() - 1) * size2), qcbVar.g3 * size2)));
                qcbVar.o3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                urb urbVar = (urb) obj;
                if (urbVar.I) {
                    M2 = (urbVar.q0().getMeasuredHeight() + urbVar.J) - bm.M(16.0f);
                } else {
                    int M4 = bm.M(140.0f) + urbVar.J;
                    M2 = bm.M(24.0f) + urbVar.E.getMeasuredHeight() > M4 ? bm.M(24.0f) + urbVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((z9c) obj).fragmentView;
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
    public /* synthetic */ pz8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
