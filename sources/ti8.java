// default package

import android.content.Context;
import android.graphics.Bitmap;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ti8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti8(Context context, wue wueVar) {
        super(context);
        this.a = (byte) 6;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, wueVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(ave.Ql, ave.t5, ave.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(pm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 16:
                canvas.save();
                neb nebVar = (neb) this.b;
                canvas.translate(nebVar.g1.getX() + nebVar.p0.getX(), nebVar.g1.getY() + nebVar.p0.getY());
                eeb eebVar = nebVar.g1;
                eebVar.k(canvas, eebVar.getBounds(), nebVar.g1.getOver2Alpha());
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
            case 9:
                super.draw(canvas);
                bia biaVar = (bia) this.b;
                ln0 ln0Var = biaVar.P2;
                ln0Var.setBounds(0, (getMeasuredHeight() - biaVar.A2.d) - pm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                ln0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 4:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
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
            case 6:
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
            case 0:
                super.onDraw(canvas);
                ((uh8) obj).i(canvas2, getMeasuredWidth(), getMeasuredHeight());
                break;
            case 3:
                iz8 iz8Var = (iz8) obj;
                if (iz8Var.getVisibility() == 0) {
                    float alpha = iz8Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        iz8Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 4:
                u09 u09Var = (u09) obj;
                RectF rectF = u09Var.H;
                Bitmap bitmap = u09Var.K;
                if (bitmap != null && !bitmap.isRecycled()) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas2.drawBitmap(u09Var.K, (Rect) null, rectF, u09Var.y);
                    break;
                }
                break;
            case 5:
                canvas2.save();
                canvas2.translate(pm.O(22.6f), pm.O(21.66f));
                ((vj9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 6:
                int M = pm.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 7:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 11:
                super.onDraw(canvas);
                int U0 = pm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = pm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                qha qhaVar = (qha) obj;
                RectF rectF2 = qhaVar.n;
                Paint paint2 = qhaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF2, pm.M(18.0f), pm.M(18.0f), paint2);
                break;
            case 15:
                super.onDraw(canvas);
                int v0 = ave.v0(null, ave.Ej, false);
                v7b v7bVar = (v7b) obj;
                gf1 gf1Var = v7bVar.P;
                Paint paint3 = v7bVar.a;
                paint3.setColor(v0);
                Paint paint4 = v7bVar.b;
                paint4.setColor(v0);
                Paint paint5 = v7bVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(ws7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = v7bVar.d;
                paint6.setColor(ave.v0(null, ave.X5, false));
                canvas2.drawLine(pm.M(24.0f), pm.M(20.0f), getMeasuredWidth() - pm.M(24.0f), pm.M(20.0f), paint3);
                if (!v7bVar.e) {
                    float f = v7bVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        v7bVar.N = f2;
                        if (f2 < 0.0f) {
                            v7bVar.N = 0.0f;
                        }
                    }
                    int M2 = pm.M(24.0f);
                    if (v7bVar.e) {
                        int M3 = pm.M(24.0f) + ((int) ((getMeasuredWidth() - (pm.M(24.0f) << 1)) * v7bVar.J));
                        canvas2.drawLine(M2, pm.M(20.0f), pm.M(24.0f) + r2, pm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, pm.M(20.0f) - pm.M(3.0f), pm.M(3.0f) + M3, pm.M(3.0f) + pm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (v7bVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (pm.M(24.0f) << 1)) * v7bVar.I);
                        if (measuredWidth < pm.M(1.0f)) {
                            measuredWidth = pm.M(1.0f);
                        }
                        int M4 = pm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, pm.M(20.0f), pm.M(24.0f) + measuredWidth, pm.M(20.0f), paint4);
                        canvas.drawRect(M4, pm.M(20.0f) - pm.M(3.0f), pm.M(3.0f) + M4, pm.M(3.0f) + pm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = v7bVar.O;
                    float f3 = v7bVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        v7bVar.N = f4;
                        if (f4 > 1.0f) {
                            v7bVar.N = 1.0f;
                            v7bVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        v7bVar.N = f5;
                        if (f5 < 0.0f) {
                            v7bVar.N = 0.0f;
                            v7bVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF3 = pm.P;
                rectF3.set(pm.M(24.0f), pm.M(17.0f), getMeasuredWidth() - pm.M(24.0f), pm.M(23.0f));
                gf1Var.f = getMeasuredWidth();
                gf1Var.a(pm.M(3.0f), canvas2, rectF3, null);
                int M22 = pm.M(24.0f);
                if (v7bVar.e) {
                }
                if (v7bVar.e) {
                }
                break;
            case 19:
                canvas2.drawColor(ave.u0(ave.Y6, ((qif) obj).K0));
                break;
            case 20:
                i0g i0gVar = (i0g) obj;
                float f6 = i0gVar.O.f(false, i0gVar.N);
                if (i0gVar.V != null && getWidth() > 0) {
                    i0gVar.b(canvas2, f6);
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
            case 8:
                super.onLayout(z, i, i2, i3, i4);
                f4a f4aVar = (f4a) this.b;
                int[] iArr = f4aVar.K;
                getLocationOnScreen(iArr);
                Rect rect = f4aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                pm.a2(f4aVar.c, rect, f4aVar.M, f4aVar.e);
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
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M3 = pm.M(64.0f);
                    if (pm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M3) {
                        M3 = premiumPreviewFragment.Y.getMeasuredHeight() + pm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(24.0f));
                break;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((yha) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 12:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ona) obj).getMeasuredHeight());
                break;
            case 13:
                n2b n2bVar = (n2b) obj;
                if (n2bVar.L) {
                    M = (n2bVar.w0().getMeasuredHeight() + n2bVar.M) - pm.M(16.0f);
                } else {
                    int M4 = pm.M(140.0f) + n2bVar.M;
                    M = pm.M(24.0f) + n2bVar.H.getMeasuredHeight() > M4 ? pm.M(24.0f) + n2bVar.H.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 14:
                l5b l5bVar = ((e5b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - pm.M(4.0f);
                int i3 = l5bVar.r3;
                int max = Math.max(i3 > 0 ? pm.M(4.0f) + i3 : 0, (int) (size - Math.min(pm.M(4.0f) + ((r7.b() - 1) * size2), l5bVar.i3 * size2)));
                l5bVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 15:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), TLObject.FLAG_30));
                break;
            case 17:
                zoe zoeVar = (zoe) obj;
                if (zoeVar.L) {
                    M2 = (zoeVar.w0().getMeasuredHeight() + zoeVar.M) - pm.M(16.0f);
                } else {
                    int M5 = pm.M(140.0f) + zoeVar.M;
                    M2 = pm.M(24.0f) + zoeVar.H.getMeasuredHeight() > M5 ? pm.M(24.0f) + zoeVar.H.getMeasuredHeight() : M5;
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
            case 2:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 18:
                super.setAlpha(f);
                View view2 = ((l6f) obj).fragmentView;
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
            case 11:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ti8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
