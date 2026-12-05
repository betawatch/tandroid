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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fx8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx8(Context context, hvb hvbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, hvbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(lvb.Yl, lvb.z5, lvb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(pl.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                bjb bjbVar = (bjb) this.b;
                canvas.translate(bjbVar.d1.getX() + bjbVar.m0.getX(), bjbVar.d1.getY() + bjbVar.m0.getY());
                rib ribVar = bjbVar.d1;
                ribVar.k(canvas, ribVar.getBounds(), bjbVar.d1.getOver2Alpha());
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
            case 5:
                super.draw(canvas);
                fla flaVar = (fla) this.b;
                pm0 pm0Var = flaVar.M2;
                pm0Var.setBounds(0, (getMeasuredHeight() - flaVar.x2.d) - pl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                pm0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 2:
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
            case 2:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0161  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        Paint paint;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                canvas.save();
                canvas.translate(pl.O(22.6f), pl.O(21.66f));
                ((hm9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 2:
                int M = pl.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas);
                break;
            case 3:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 7:
                super.onDraw(canvas);
                int S0 = pl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = pl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                tka tkaVar = (tka) obj;
                RectF rectF = tkaVar.n;
                Paint paint2 = tkaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), paint2);
                break;
            case 11:
                super.onDraw(canvas);
                int w0 = lvb.w0(null, lvb.Mj, false);
                ocb ocbVar = (ocb) obj;
                gf1 gf1Var = ocbVar.M;
                Paint paint3 = ocbVar.a;
                paint3.setColor(w0);
                Paint paint4 = ocbVar.b;
                paint4.setColor(w0);
                Paint paint5 = ocbVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(rt7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = ocbVar.d;
                paint6.setColor(lvb.w0(null, lvb.d6, false));
                canvas.drawLine(pl.M(24.0f), pl.M(20.0f), getMeasuredWidth() - pl.M(24.0f), pl.M(20.0f), paint3);
                if (!ocbVar.e) {
                    float f = ocbVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        ocbVar.K = f2;
                        if (f2 < 0.0f) {
                            ocbVar.K = 0.0f;
                        }
                    }
                    int M2 = pl.M(24.0f);
                    if (ocbVar.e) {
                        int M3 = pl.M(24.0f) + ((int) ((getMeasuredWidth() - (pl.M(24.0f) << 1)) * ocbVar.G));
                        i = 1;
                        canvas.drawLine(M2, pl.M(20.0f), pl.M(24.0f) + r2, pl.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, pl.M(20.0f) - pl.M(3.0f), pl.M(3.0f) + M3, pl.M(3.0f) + pl.M(20.0f), paint);
                    } else {
                        i = 1;
                        paint = paint6;
                    }
                    if (ocbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (pl.M(24.0f) << i)) * ocbVar.F);
                        if (measuredWidth < pl.M(1.0f)) {
                            measuredWidth = pl.M(1.0f);
                        }
                        int M4 = pl.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, pl.M(20.0f), pl.M(24.0f) + measuredWidth, pl.M(20.0f), paint4);
                        canvas.drawRect(M4, pl.M(20.0f) - pl.M(3.0f), pl.M(3.0f) + M4, pl.M(3.0f) + pl.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = ocbVar.L;
                    float f3 = ocbVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        ocbVar.K = f4;
                        if (f4 > 1.0f) {
                            ocbVar.K = 1.0f;
                            ocbVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        ocbVar.K = f5;
                        if (f5 < 0.0f) {
                            ocbVar.K = 0.0f;
                            ocbVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = pl.P;
                rectF2.set(pl.M(24.0f), pl.M(17.0f), getMeasuredWidth() - pl.M(24.0f), pl.M(23.0f));
                gf1Var.f = getMeasuredWidth();
                gf1Var.a(pl.M(3.0f), canvas, rectF2, null);
                int M22 = pl.M(24.0f);
                if (ocbVar.e) {
                }
                if (ocbVar.e) {
                }
                break;
            case 15:
                canvas.drawColor(lvb.v0(lvb.e7, ((ijc) obj).H0));
                break;
            case 16:
                czc czcVar = (czc) obj;
                float e = czcVar.L.e(false, czcVar.K);
                if (czcVar.R != null && getWidth() > 0) {
                    czcVar.b(canvas, e);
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
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                v6a v6aVar = (v6a) this.b;
                int[] iArr = v6aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = v6aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                pl.Y1(v6aVar.c, rect, v6aVar.J, v6aVar.e);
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
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(24.0f));
                break;
            case 3:
            case 4:
            case 5:
            case 7:
            case 12:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((cla) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((tra) obj).getMeasuredHeight());
                break;
            case 9:
                t6b t6bVar = (t6b) obj;
                if (t6bVar.I) {
                    M = (t6bVar.p0().getMeasuredHeight() + t6bVar.J) - pl.M(16.0f);
                } else {
                    int M3 = pl.M(140.0f) + t6bVar.J;
                    M = pl.M(24.0f) + t6bVar.E.getMeasuredHeight() > M3 ? pl.M(24.0f) + t6bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 10:
                aab aabVar = ((s9b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - pl.M(4.0f);
                int i3 = aabVar.o3;
                int max = Math.max(i3 > 0 ? pl.M(4.0f) + i3 : 0, (int) (size - Math.min(pl.M(4.0f) + ((r6.b() - 1) * size2), aabVar.f3 * size2)));
                aabVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), TLObject.FLAG_30));
                break;
            case 13:
                cpb cpbVar = (cpb) obj;
                if (cpbVar.I) {
                    M2 = (cpbVar.p0().getMeasuredHeight() + cpbVar.J) - pl.M(16.0f);
                } else {
                    int M4 = pl.M(140.0f) + cpbVar.J;
                    M2 = pl.M(24.0f) + cpbVar.E.getMeasuredHeight() > M4 ? pl.M(24.0f) + cpbVar.E.getMeasuredHeight() : M4;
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
            case 14:
                super.setAlpha(f);
                View view2 = ((f7c) obj).fragmentView;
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
            case 7:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
