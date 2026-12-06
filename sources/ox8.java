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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ox8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox8(Context context, nvb nvbVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, nvbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(svb.Wl, svb.z5, svb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(ul.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                kjb kjbVar = (kjb) this.b;
                canvas.translate(kjbVar.d1.getX() + kjbVar.m0.getX(), kjbVar.d1.getY() + kjbVar.m0.getY());
                ajb ajbVar = kjbVar.d1;
                ajbVar.k(canvas, ajbVar.getBounds(), kjbVar.d1.getOver2Alpha());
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
                qla qlaVar = (qla) this.b;
                um0 um0Var = qlaVar.M2;
                um0Var.setBounds(0, (getMeasuredHeight() - qlaVar.x2.d) - ul.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                um0Var.draw(canvas);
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
                h19 h19Var = (h19) obj;
                if (h19Var.getVisibility() == 0) {
                    float alpha = h19Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        h19Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(ul.O(22.6f), ul.O(21.66f));
                ((sm9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = ul.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).P.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int S0 = ul.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = ul.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                ela elaVar = (ela) obj;
                RectF rectF = elaVar.n;
                Paint paint2 = elaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int x0 = svb.x0(null, svb.Kj, false);
                xcb xcbVar = (xcb) obj;
                mf1 mf1Var = xcbVar.M;
                Paint paint3 = xcbVar.a;
                paint3.setColor(x0);
                Paint paint4 = xcbVar.b;
                paint4.setColor(x0);
                Paint paint5 = xcbVar.c;
                paint5.setColor(x0);
                paint4.setAlpha(yt7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = xcbVar.d;
                paint6.setColor(svb.x0(null, svb.d6, false));
                canvas2.drawLine(ul.M(24.0f), ul.M(20.0f), getMeasuredWidth() - ul.M(24.0f), ul.M(20.0f), paint3);
                if (!xcbVar.e) {
                    float f = xcbVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        xcbVar.K = f2;
                        if (f2 < 0.0f) {
                            xcbVar.K = 0.0f;
                        }
                    }
                    int M2 = ul.M(24.0f);
                    if (xcbVar.e) {
                        int M3 = ul.M(24.0f) + ((int) ((getMeasuredWidth() - (ul.M(24.0f) << 1)) * xcbVar.G));
                        canvas2.drawLine(M2, ul.M(20.0f), ul.M(24.0f) + r2, ul.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, ul.M(20.0f) - ul.M(3.0f), ul.M(3.0f) + M3, ul.M(3.0f) + ul.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (xcbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (ul.M(24.0f) << 1)) * xcbVar.F);
                        if (measuredWidth < ul.M(1.0f)) {
                            measuredWidth = ul.M(1.0f);
                        }
                        int M4 = ul.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, ul.M(20.0f), ul.M(24.0f) + measuredWidth, ul.M(20.0f), paint4);
                        canvas.drawRect(M4, ul.M(20.0f) - ul.M(3.0f), ul.M(3.0f) + M4, ul.M(3.0f) + ul.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = xcbVar.L;
                    float f3 = xcbVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        xcbVar.K = f4;
                        if (f4 > 1.0f) {
                            xcbVar.K = 1.0f;
                            xcbVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        xcbVar.K = f5;
                        if (f5 < 0.0f) {
                            xcbVar.K = 0.0f;
                            xcbVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = ul.P;
                rectF2.set(ul.M(24.0f), ul.M(17.0f), getMeasuredWidth() - ul.M(24.0f), ul.M(23.0f));
                mf1Var.f = getMeasuredWidth();
                mf1Var.a(ul.M(3.0f), canvas2, rectF2, null);
                int M22 = ul.M(24.0f);
                if (xcbVar.e) {
                }
                if (xcbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(svb.w0(svb.e7, ((pjc) obj).H0));
                break;
            case 17:
                jzc jzcVar = (jzc) obj;
                float e = jzcVar.L.e(false, jzcVar.K);
                if (jzcVar.R != null && getWidth() > 0) {
                    jzcVar.b(canvas2, e);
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
                g7a g7aVar = (g7a) this.b;
                int[] iArr = g7aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = g7aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                ul.Y1(g7aVar.c, rect, g7aVar.J, g7aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((nla) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((gsa) obj).getMeasuredHeight());
                break;
            case 10:
                c7b c7bVar = (c7b) obj;
                if (c7bVar.I) {
                    M = (c7bVar.p0().getMeasuredHeight() + c7bVar.J) - ul.M(16.0f);
                } else {
                    int M3 = ul.M(140.0f) + c7bVar.J;
                    M = ul.M(24.0f) + c7bVar.E.getMeasuredHeight() > M3 ? ul.M(24.0f) + c7bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                jab jabVar = ((bab) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - ul.M(4.0f);
                int i3 = jabVar.p3;
                int max = Math.max(i3 > 0 ? ul.M(4.0f) + i3 : 0, (int) (size - Math.min(ul.M(4.0f) + ((r6.b() - 1) * size2), jabVar.g3 * size2)));
                jabVar.o3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                kpb kpbVar = (kpb) obj;
                if (kpbVar.I) {
                    M2 = (kpbVar.p0().getMeasuredHeight() + kpbVar.J) - ul.M(16.0f);
                } else {
                    int M4 = ul.M(140.0f) + kpbVar.J;
                    M2 = ul.M(24.0f) + kpbVar.E.getMeasuredHeight() > M4 ? ul.M(24.0f) + kpbVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((l7c) obj).fragmentView;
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
    public /* synthetic */ ox8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
