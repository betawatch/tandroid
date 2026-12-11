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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ly8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly8(Context context, ewb ewbVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, ewbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(jwb.Wl, jwb.z5, jwb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(am.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                bkb bkbVar = (bkb) this.b;
                canvas.translate(bkbVar.d1.getX() + bkbVar.m0.getX(), bkbVar.d1.getY() + bkbVar.m0.getY());
                rjb rjbVar = bkbVar.d1;
                rjbVar.k(canvas, rjbVar.getBounds(), bkbVar.d1.getOver2Alpha());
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
                gma gmaVar = (gma) this.b;
                an0 an0Var = gmaVar.M2;
                an0Var.setBounds(0, (getMeasuredHeight() - gmaVar.x2.d) - am.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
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
                f29 f29Var = (f29) obj;
                if (f29Var.getVisibility() == 0) {
                    float alpha = f29Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        f29Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(am.O(22.6f), am.O(21.66f));
                ((dn9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = am.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).P.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int T0 = am.T0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int T02 = am.T0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                tla tlaVar = (tla) obj;
                RectF rectF = tlaVar.n;
                Paint paint2 = tlaVar.h;
                if (T0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{T0, T02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int x0 = jwb.x0(null, jwb.Kj, false);
                ndb ndbVar = (ndb) obj;
                pf1 pf1Var = ndbVar.M;
                Paint paint3 = ndbVar.a;
                paint3.setColor(x0);
                Paint paint4 = ndbVar.b;
                paint4.setColor(x0);
                Paint paint5 = ndbVar.c;
                paint5.setColor(x0);
                paint4.setAlpha(ru7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = ndbVar.d;
                paint6.setColor(jwb.x0(null, jwb.d6, false));
                canvas2.drawLine(am.M(24.0f), am.M(20.0f), getMeasuredWidth() - am.M(24.0f), am.M(20.0f), paint3);
                if (!ndbVar.e) {
                    float f = ndbVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        ndbVar.K = f2;
                        if (f2 < 0.0f) {
                            ndbVar.K = 0.0f;
                        }
                    }
                    int M2 = am.M(24.0f);
                    if (ndbVar.e) {
                        int M3 = am.M(24.0f) + ((int) ((getMeasuredWidth() - (am.M(24.0f) << 1)) * ndbVar.G));
                        canvas2.drawLine(M2, am.M(20.0f), am.M(24.0f) + r2, am.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, am.M(20.0f) - am.M(3.0f), am.M(3.0f) + M3, am.M(3.0f) + am.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (ndbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (am.M(24.0f) << 1)) * ndbVar.F);
                        if (measuredWidth < am.M(1.0f)) {
                            measuredWidth = am.M(1.0f);
                        }
                        int M4 = am.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, am.M(20.0f), am.M(24.0f) + measuredWidth, am.M(20.0f), paint4);
                        canvas.drawRect(M4, am.M(20.0f) - am.M(3.0f), am.M(3.0f) + M4, am.M(3.0f) + am.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = ndbVar.L;
                    float f3 = ndbVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        ndbVar.K = f4;
                        if (f4 > 1.0f) {
                            ndbVar.K = 1.0f;
                            ndbVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        ndbVar.K = f5;
                        if (f5 < 0.0f) {
                            ndbVar.K = 0.0f;
                            ndbVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = am.P;
                rectF2.set(am.M(24.0f), am.M(17.0f), getMeasuredWidth() - am.M(24.0f), am.M(23.0f));
                pf1Var.f = getMeasuredWidth();
                pf1Var.a(am.M(3.0f), canvas2, rectF2, null);
                int M22 = am.M(24.0f);
                if (ndbVar.e) {
                }
                if (ndbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(jwb.w0(jwb.e7, ((yjc) obj).H0));
                break;
            case 17:
                tzc tzcVar = (tzc) obj;
                float e = tzcVar.L.e(false, tzcVar.K);
                if (tzcVar.R != null && getWidth() > 0) {
                    tzcVar.b(canvas2, e);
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
                t7a t7aVar = (t7a) this.b;
                int[] iArr = t7aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = t7aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                am.Z1(t7aVar.c, rect, t7aVar.J, t7aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((dma) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((vsa) obj).getMeasuredHeight());
                break;
            case 10:
                t7b t7bVar = (t7b) obj;
                if (t7bVar.I) {
                    M = (t7bVar.q0().getMeasuredHeight() + t7bVar.J) - am.M(16.0f);
                } else {
                    int M3 = am.M(140.0f) + t7bVar.J;
                    M = am.M(24.0f) + t7bVar.E.getMeasuredHeight() > M3 ? am.M(24.0f) + t7bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                abb abbVar = ((sab) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - am.M(4.0f);
                int i3 = abbVar.p3;
                int max = Math.max(i3 > 0 ? am.M(4.0f) + i3 : 0, (int) (size - Math.min(am.M(4.0f) + ((r6.b() - 1) * size2), abbVar.g3 * size2)));
                abbVar.o3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                cqb cqbVar = (cqb) obj;
                if (cqbVar.I) {
                    M2 = (cqbVar.q0().getMeasuredHeight() + cqbVar.J) - am.M(16.0f);
                } else {
                    int M4 = am.M(140.0f) + cqbVar.J;
                    M2 = am.M(24.0f) + cqbVar.E.getMeasuredHeight() > M4 ? am.M(24.0f) + cqbVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((z7c) obj).fragmentView;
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
    public /* synthetic */ ly8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
