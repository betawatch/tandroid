// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fi9 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi9(Context context, wqb wqbVar) {
        super(context);
        this.a = (byte) 1;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, wqbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(brb.Yl, brb.z5, brb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(hm.L(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                seb sebVar = (seb) this.b;
                canvas.translate(sebVar.d1.getX() + sebVar.m0.getX(), sebVar.d1.getY() + sebVar.m0.getY());
                ieb iebVar = sebVar.d1;
                iebVar.k(canvas, iebVar.getBounds(), sebVar.d1.getOver2Alpha());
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
            case 4:
                super.draw(canvas);
                dha dhaVar = (dha) this.b;
                rm0 rm0Var = dhaVar.Q2;
                rm0Var.setBounds(0, (getMeasuredHeight() - dhaVar.B2.d) - hm.L(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rm0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 8:
                super.invalidate();
                ((rpa) this.b).S();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 1:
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
            case 1:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0164  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        Drawable drawable;
        Paint paint;
        byte b = this.a;
        int i2 = 2;
        int i3 = op7.d4;
        int i4 = 1;
        float f5 = 0.0f;
        float f6 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                canvas.save();
                canvas.translate(hm.N(22.6f), hm.N(21.66f));
                ((ji9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 1:
                int L = hm.L(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - L) / 2, (getHeight() - L) / 2, L, L);
                checkBoxBase.a(canvas);
                break;
            case 2:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 6:
                super.onDraw(canvas);
                int R0 = hm.R0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int R02 = hm.R0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                rga rgaVar = (rga) obj;
                RectF rectF = rgaVar.n;
                Paint paint2 = rgaVar.h;
                if (R0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{R0, R02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), paint2);
                break;
            case 8:
                rpa rpaVar = (rpa) obj;
                if (rpaVar.b != null && !rpaVar.K) {
                    Drawable newDrawable = rpaVar.getNewDrawable();
                    boolean newDrawableMotion = rpaVar.getNewDrawableMotion();
                    if (newDrawable != rpaVar.b && newDrawable != null) {
                        if (brb.f1()) {
                            rpaVar.d = rpaVar.b;
                            rpaVar.e = rpaVar.c;
                        }
                        if (newDrawable instanceof lj7) {
                            ((lj7) newDrawable).p(rpaVar.M);
                        }
                        rpaVar.b = newDrawable;
                        if (rpaVar.N && (newDrawable instanceof j92)) {
                            ((j92) newDrawable).f(this);
                        }
                        if (rpaVar.N) {
                            Drawable drawable2 = rpaVar.b;
                            if (drawable2 instanceof lj7) {
                                ((lj7) drawable2).k();
                            }
                        }
                        rpaVar.c = newDrawableMotion;
                        rpaVar.d0 = 0.0f;
                        rpaVar.T(rpaVar.b);
                        rpaVar.F();
                    } else if (rpaVar.c != newDrawableMotion) {
                        rpaVar.c = newDrawableMotion;
                        rpaVar.F();
                    }
                    rpaVar.d0 = Utilities.i((hm.t / 200.0f) + rpaVar.d0, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < i2) {
                        Drawable drawable3 = i5 == 0 ? rpaVar.d : rpaVar.b;
                        if (drawable3 == null) {
                            i = i2;
                            f4 = f6;
                        } else {
                            if (i5 != i4 || rpaVar.d == null || rpaVar.H == null) {
                                drawable3.setAlpha(i3);
                            } else {
                                drawable3.setAlpha((int) (rpaVar.d0 * 255.0f));
                            }
                            if (i5 == 0 ? rpaVar.e : rpaVar.c) {
                                f3 = rpaVar.E;
                                f = rpaVar.x;
                                f2 = rpaVar.y;
                            } else {
                                f = f5;
                                f2 = f;
                                f3 = f6;
                            }
                            if (drawable3 instanceof lj7) {
                                lj7 lj7Var = (lj7) drawable3;
                                if (lj7Var.u != null) {
                                    int currentActionBarHeight = (rpaVar.O() ? a.getCurrentActionBarHeight() : 0) + ((rpaVar.P() && rpaVar.s) ? hm.m : 0);
                                    int measuredHeight = rpaVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight : getHeight();
                                    i = i2;
                                    float max = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight / drawable3.getIntrinsicHeight());
                                    f4 = f6;
                                    int ceil = (int) Math.ceil(drawable3.getIntrinsicWidth() * max * f3);
                                    int ceil2 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max * f3);
                                    int measuredWidth = ((getMeasuredWidth() - ceil) / 2) + ((int) f);
                                    int i6 = ((measuredHeight - ceil2) / 2) + rpaVar.F + currentActionBarHeight + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight, ceil, getMeasuredHeight() - rpaVar.h);
                                    drawable3.setBounds(measuredWidth, i6, ceil + measuredWidth, ceil2 + i6);
                                    drawable3.draw(canvas);
                                    rpaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    i = i2;
                                    f4 = f6;
                                    if (rpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - rpaVar.h);
                                    }
                                    lj7Var.f = rpaVar.F;
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), (int) ((getRootView().getMeasuredHeight() - rpaVar.F) + f2));
                                    drawable3.draw(canvas);
                                    if (rpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                i = i2;
                                f4 = f6;
                                if (drawable3 instanceof ColorDrawable) {
                                    if (rpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - rpaVar.h);
                                    }
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable3.draw(canvas);
                                    rpaVar.G(canvas);
                                    if (rpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable3 instanceof GradientDrawable) {
                                    if (rpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - rpaVar.h);
                                    }
                                    drawable3.setBounds(0, rpaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + rpaVar.F);
                                    drawable3.draw(canvas);
                                    rpaVar.G(canvas);
                                    if (rpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable3 instanceof BitmapDrawable)) {
                                    if (rpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - rpaVar.h);
                                    }
                                    if (drawable3 instanceof j92) {
                                        j92 j92Var = (j92) drawable3;
                                        j92Var.b = this;
                                        lj7 lj7Var2 = j92Var.f;
                                        if (lj7Var2 != null) {
                                            lj7Var2.p(this);
                                        }
                                    }
                                    float f7 = f3 - f4;
                                    float d = ow6.d(-getMeasuredWidth(), f7, 2.0f, f);
                                    float d2 = ow6.d(-getRootView().getMeasuredHeight(), f7, 2.0f, f2);
                                    drawable3.setBounds((int) d, (int) (rpaVar.F + d2), (int) ((getMeasuredWidth() * f3) + d), (int) ht2.i(getRootView().getMeasuredHeight(), f3, rpaVar.F, d2));
                                    drawable3.draw(canvas);
                                    rpaVar.G(canvas);
                                    if (rpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable3).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f8 = 2.0f / hm.p;
                                    canvas.scale(f8, f8);
                                    drawable3.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f8), (int) Math.ceil(getRootView().getMeasuredHeight() / f8));
                                    drawable3.draw(canvas);
                                    rpaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (rpaVar.O() ? a.getCurrentActionBarHeight() : 0) + ((rpaVar.P() && rpaVar.s) ? hm.m : 0);
                                    int measuredHeight2 = rpaVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max2 = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight2 / drawable3.getIntrinsicHeight());
                                    int ceil3 = (int) Math.ceil(drawable3.getIntrinsicWidth() * max2 * f3);
                                    int ceil4 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max2 * f3);
                                    int measuredWidth2 = ((getMeasuredWidth() - ceil3) / 2) + ((int) f);
                                    int i7 = ((measuredHeight2 - ceil4) / 2) + rpaVar.F + currentActionBarHeight2 + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil3, getMeasuredHeight() - rpaVar.h);
                                    drawable3.setBounds(measuredWidth2, i7, ceil3 + measuredWidth2, ceil4 + i7);
                                    drawable3.draw(canvas);
                                    rpaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 0 && (drawable = rpaVar.d) != null && rpaVar.d0 >= f4) {
                                if (rpaVar.N && (drawable instanceof j92)) {
                                    ((j92) drawable).g(rpaVar.M);
                                }
                                if (rpaVar.N) {
                                    Drawable drawable4 = rpaVar.d;
                                    if (drawable4 instanceof lj7) {
                                        ((lj7) drawable4).l();
                                    }
                                }
                                rpaVar.d = null;
                                rpaVar.e = false;
                                rpaVar.F();
                                rpaVar.M.invalidate();
                            }
                        }
                        i5++;
                        i2 = i;
                        f6 = f4;
                        i3 = op7.d4;
                        i4 = 1;
                        f5 = 0.0f;
                    }
                    if (rpaVar.d0 != f6) {
                        rpaVar.M.invalidate();
                        break;
                    }
                }
                break;
            case 11:
                super.onDraw(canvas);
                int w0 = brb.w0(null, brb.Mj, false);
                b8b b8bVar = (b8b) obj;
                ff1 ff1Var = b8bVar.M;
                Paint paint3 = b8bVar.a;
                paint3.setColor(w0);
                Paint paint4 = b8bVar.b;
                paint4.setColor(w0);
                Paint paint5 = b8bVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(op7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = b8bVar.d;
                paint6.setColor(brb.w0(null, brb.d6, false));
                canvas.drawLine(hm.L(24.0f), hm.L(20.0f), getMeasuredWidth() - hm.L(24.0f), hm.L(20.0f), paint3);
                if (!b8bVar.e) {
                    float f9 = b8bVar.K;
                    if (f9 != 0.0f) {
                        float f10 = f9 - 0.10666667f;
                        b8bVar.K = f10;
                        if (f10 < 0.0f) {
                            b8bVar.K = 0.0f;
                        }
                    }
                    int L2 = hm.L(24.0f);
                    if (b8bVar.e) {
                        int L3 = hm.L(24.0f) + ((int) ((getMeasuredWidth() - (hm.L(24.0f) << 1)) * b8bVar.G));
                        canvas.drawLine(L2, hm.L(20.0f), hm.L(24.0f) + r2, hm.L(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(L3, hm.L(20.0f) - hm.L(3.0f), hm.L(3.0f) + L3, hm.L(3.0f) + hm.L(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (b8bVar.e) {
                        int measuredWidth3 = (int) ((getMeasuredWidth() - (hm.L(24.0f) << 1)) * b8bVar.F);
                        if (measuredWidth3 < hm.L(1.0f)) {
                            measuredWidth3 = hm.L(1.0f);
                        }
                        int L4 = hm.L(24.0f) + measuredWidth3;
                        canvas.drawLine(L2, hm.L(20.0f), hm.L(24.0f) + measuredWidth3, hm.L(20.0f), paint4);
                        canvas.drawRect(L4, hm.L(20.0f) - hm.L(3.0f), hm.L(3.0f) + L4, hm.L(3.0f) + hm.L(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = b8bVar.L;
                    float f11 = b8bVar.K;
                    if (z) {
                        float f12 = f11 + 0.024615385f;
                        b8bVar.K = f12;
                        if (f12 > 1.0f) {
                            b8bVar.K = 1.0f;
                            b8bVar.L = false;
                        }
                    } else {
                        float f13 = f11 - 0.024615385f;
                        b8bVar.K = f13;
                        if (f13 < 0.0f) {
                            b8bVar.K = 0.0f;
                            b8bVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = hm.P;
                rectF2.set(hm.L(24.0f), hm.L(17.0f), getMeasuredWidth() - hm.L(24.0f), hm.L(23.0f));
                ff1Var.f = getMeasuredWidth();
                ff1Var.a(hm.L(3.0f), canvas, rectF2, null);
                int L22 = hm.L(24.0f);
                if (b8bVar.e) {
                }
                if (b8bVar.e) {
                }
                break;
            case 15:
                canvas.drawColor(brb.v0(brb.e7, ((uec) obj).J0));
                break;
            case 16:
                kuc kucVar = (kuc) obj;
                float e = kucVar.L.e(false, kucVar.K);
                if (kucVar.R != null && getWidth() > 0) {
                    kucVar.b(canvas, e);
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
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                v2a v2aVar = (v2a) this.b;
                int[] iArr = v2aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = v2aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                hm.V1(v2aVar.c, rect, v2aVar.J, v2aVar.e);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int L;
        int L2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(24.0f));
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 8:
            case 12:
            default:
                super.onMeasure(i, i2);
                break;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((aha) obj).L.E1.R, TLObject.FLAG_30));
                break;
            case 7:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((rna) obj).getMeasuredHeight());
                break;
            case 9:
                h2b h2bVar = (h2b) obj;
                if (h2bVar.I) {
                    L = (h2bVar.p0().getMeasuredHeight() + h2bVar.J) - hm.L(16.0f);
                } else {
                    int L3 = hm.L(140.0f) + h2bVar.J;
                    L = hm.L(24.0f) + h2bVar.E.getMeasuredHeight() > L3 ? hm.L(24.0f) + h2bVar.E.getMeasuredHeight() : L3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (L - 0.0f), TLObject.FLAG_30));
                break;
            case 10:
                p5b p5bVar = ((h5b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - hm.L(4.0f);
                int i3 = p5bVar.o3;
                int max = Math.max(i3 > 0 ? hm.L(4.0f) + i3 : 0, (int) (size - Math.min(hm.L(4.0f) + ((r6.b() - 1) * size2), p5bVar.f3 * size2)));
                p5bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(40.0f), TLObject.FLAG_30));
                break;
            case 13:
                tkb tkbVar = (tkb) obj;
                if (tkbVar.I) {
                    L2 = (tkbVar.p0().getMeasuredHeight() + tkbVar.J) - hm.L(16.0f);
                } else {
                    int L4 = hm.L(140.0f) + tkbVar.J;
                    L2 = hm.L(24.0f) + tkbVar.E.getMeasuredHeight() > L4 ? hm.L(24.0f) + tkbVar.E.getMeasuredHeight() : L4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (L2 - 0.0f), TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 14:
                super.setAlpha(f);
                View view = ((u2c) this.b).fragmentView;
                if (view != null) {
                    view.invalidate();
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
            case 6:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fi9(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
