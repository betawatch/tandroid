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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eu8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu8(Context context, trb trbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, trbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(xrb.Yl, xrb.z5, xrb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(hl.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                qfb qfbVar = (qfb) this.b;
                canvas.translate(qfbVar.d1.getX() + qfbVar.m0.getX(), qfbVar.d1.getY() + qfbVar.m0.getY());
                gfb gfbVar = qfbVar.d1;
                gfbVar.k(canvas, gfbVar.getBounds(), qfbVar.d1.getOver2Alpha());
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
                dia diaVar = (dia) this.b;
                rl0 rl0Var = diaVar.Q2;
                rl0Var.setBounds(0, (getMeasuredHeight() - diaVar.B2.d) - hl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rl0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 9:
                super.invalidate();
                ((rqa) this.b).S();
                break;
            default:
                super.invalidate();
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
        int i3 = lq7.d4;
        int i4 = 1;
        float f5 = 0.0f;
        float f6 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 1:
                canvas.save();
                canvas.translate(hl.O(22.6f), hl.O(21.66f));
                ((hj9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 2:
                int M = hl.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas);
                break;
            case 3:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 7:
                super.onDraw(canvas);
                int S0 = hl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = hl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                rha rhaVar = (rha) obj;
                RectF rectF = rhaVar.n;
                Paint paint2 = rhaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), paint2);
                break;
            case 9:
                rqa rqaVar = (rqa) obj;
                if (rqaVar.b != null && !rqaVar.K) {
                    Drawable newDrawable = rqaVar.getNewDrawable();
                    boolean newDrawableMotion = rqaVar.getNewDrawableMotion();
                    if (newDrawable != rqaVar.b && newDrawable != null) {
                        if (xrb.f1()) {
                            rqaVar.d = rqaVar.b;
                            rqaVar.e = rqaVar.c;
                        }
                        if (newDrawable instanceof sj7) {
                            ((sj7) newDrawable).p(rqaVar.M);
                        }
                        rqaVar.b = newDrawable;
                        if (rqaVar.N && (newDrawable instanceof n82)) {
                            ((n82) newDrawable).f(this);
                        }
                        if (rqaVar.N) {
                            Drawable drawable2 = rqaVar.b;
                            if (drawable2 instanceof sj7) {
                                ((sj7) drawable2).k();
                            }
                        }
                        rqaVar.c = newDrawableMotion;
                        rqaVar.d0 = 0.0f;
                        rqaVar.T(rqaVar.b);
                        rqaVar.F();
                    } else if (rqaVar.c != newDrawableMotion) {
                        rqaVar.c = newDrawableMotion;
                        rqaVar.F();
                    }
                    rqaVar.d0 = Utilities.i((hl.t / 200.0f) + rqaVar.d0, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < i2) {
                        Drawable drawable3 = i5 == 0 ? rqaVar.d : rqaVar.b;
                        if (drawable3 == null) {
                            i = i2;
                            f4 = f6;
                        } else {
                            if (i5 != i4 || rqaVar.d == null || rqaVar.H == null) {
                                drawable3.setAlpha(i3);
                            } else {
                                drawable3.setAlpha((int) (rqaVar.d0 * 255.0f));
                            }
                            if (i5 == 0 ? rqaVar.e : rqaVar.c) {
                                f3 = rqaVar.E;
                                f = rqaVar.x;
                                f2 = rqaVar.y;
                            } else {
                                f = f5;
                                f2 = f;
                                f3 = f6;
                            }
                            if (drawable3 instanceof sj7) {
                                sj7 sj7Var = (sj7) drawable3;
                                if (sj7Var.u != null) {
                                    int currentActionBarHeight = (rqaVar.O() ? a.getCurrentActionBarHeight() : 0) + ((rqaVar.P() && rqaVar.s) ? hl.m : 0);
                                    int measuredHeight = rqaVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight : getHeight();
                                    i = i2;
                                    float max = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight / drawable3.getIntrinsicHeight());
                                    f4 = f6;
                                    int ceil = (int) Math.ceil(drawable3.getIntrinsicWidth() * max * f3);
                                    int ceil2 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max * f3);
                                    int measuredWidth = ((getMeasuredWidth() - ceil) / 2) + ((int) f);
                                    int i6 = ((measuredHeight - ceil2) / 2) + rqaVar.F + currentActionBarHeight + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight, ceil, getMeasuredHeight() - rqaVar.h);
                                    drawable3.setBounds(measuredWidth, i6, ceil + measuredWidth, ceil2 + i6);
                                    drawable3.draw(canvas);
                                    rqaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    i = i2;
                                    f4 = f6;
                                    if (rqaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - rqaVar.h);
                                    }
                                    sj7Var.f = rqaVar.F;
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), (int) ((getRootView().getMeasuredHeight() - rqaVar.F) + f2));
                                    drawable3.draw(canvas);
                                    if (rqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                i = i2;
                                f4 = f6;
                                if (drawable3 instanceof ColorDrawable) {
                                    if (rqaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - rqaVar.h);
                                    }
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable3.draw(canvas);
                                    rqaVar.G(canvas);
                                    if (rqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable3 instanceof GradientDrawable) {
                                    if (rqaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - rqaVar.h);
                                    }
                                    drawable3.setBounds(0, rqaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + rqaVar.F);
                                    drawable3.draw(canvas);
                                    rqaVar.G(canvas);
                                    if (rqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable3 instanceof BitmapDrawable)) {
                                    if (rqaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - rqaVar.h);
                                    }
                                    if (drawable3 instanceof n82) {
                                        n82 n82Var = (n82) drawable3;
                                        n82Var.b = this;
                                        sj7 sj7Var2 = n82Var.f;
                                        if (sj7Var2 != null) {
                                            sj7Var2.p(this);
                                        }
                                    }
                                    float f7 = f3 - f4;
                                    float d = uv6.d(-getMeasuredWidth(), f7, 2.0f, f);
                                    float d2 = uv6.d(-getRootView().getMeasuredHeight(), f7, 2.0f, f2);
                                    drawable3.setBounds((int) d, (int) (rqaVar.F + d2), (int) ((getMeasuredWidth() * f3) + d), (int) ls2.i(getRootView().getMeasuredHeight(), f3, rqaVar.F, d2));
                                    drawable3.draw(canvas);
                                    rqaVar.G(canvas);
                                    if (rqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable3).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f8 = 2.0f / hl.p;
                                    canvas.scale(f8, f8);
                                    drawable3.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f8), (int) Math.ceil(getRootView().getMeasuredHeight() / f8));
                                    drawable3.draw(canvas);
                                    rqaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (rqaVar.O() ? a.getCurrentActionBarHeight() : 0) + ((rqaVar.P() && rqaVar.s) ? hl.m : 0);
                                    int measuredHeight2 = rqaVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max2 = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight2 / drawable3.getIntrinsicHeight());
                                    int ceil3 = (int) Math.ceil(drawable3.getIntrinsicWidth() * max2 * f3);
                                    int ceil4 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max2 * f3);
                                    int measuredWidth2 = ((getMeasuredWidth() - ceil3) / 2) + ((int) f);
                                    int i7 = ((measuredHeight2 - ceil4) / 2) + rqaVar.F + currentActionBarHeight2 + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil3, getMeasuredHeight() - rqaVar.h);
                                    drawable3.setBounds(measuredWidth2, i7, ceil3 + measuredWidth2, ceil4 + i7);
                                    drawable3.draw(canvas);
                                    rqaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 0 && (drawable = rqaVar.d) != null && rqaVar.d0 >= f4) {
                                if (rqaVar.N && (drawable instanceof n82)) {
                                    ((n82) drawable).g(rqaVar.M);
                                }
                                if (rqaVar.N) {
                                    Drawable drawable4 = rqaVar.d;
                                    if (drawable4 instanceof sj7) {
                                        ((sj7) drawable4).l();
                                    }
                                }
                                rqaVar.d = null;
                                rqaVar.e = false;
                                rqaVar.F();
                                rqaVar.M.invalidate();
                            }
                        }
                        i5++;
                        i2 = i;
                        f6 = f4;
                        i3 = lq7.d4;
                        i4 = 1;
                        f5 = 0.0f;
                    }
                    if (rqaVar.d0 != f6) {
                        rqaVar.M.invalidate();
                        break;
                    }
                }
                break;
            case 12:
                super.onDraw(canvas);
                int w0 = xrb.w0(null, xrb.Mj, false);
                b9b b9bVar = (b9b) obj;
                he1 he1Var = b9bVar.M;
                Paint paint3 = b9bVar.a;
                paint3.setColor(w0);
                Paint paint4 = b9bVar.b;
                paint4.setColor(w0);
                Paint paint5 = b9bVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(lq7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = b9bVar.d;
                paint6.setColor(xrb.w0(null, xrb.d6, false));
                canvas.drawLine(hl.M(24.0f), hl.M(20.0f), getMeasuredWidth() - hl.M(24.0f), hl.M(20.0f), paint3);
                if (!b9bVar.e) {
                    float f9 = b9bVar.K;
                    if (f9 != 0.0f) {
                        float f10 = f9 - 0.10666667f;
                        b9bVar.K = f10;
                        if (f10 < 0.0f) {
                            b9bVar.K = 0.0f;
                        }
                    }
                    int M2 = hl.M(24.0f);
                    if (b9bVar.e) {
                        int M3 = hl.M(24.0f) + ((int) ((getMeasuredWidth() - (hl.M(24.0f) << 1)) * b9bVar.G));
                        canvas.drawLine(M2, hl.M(20.0f), hl.M(24.0f) + r2, hl.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, hl.M(20.0f) - hl.M(3.0f), hl.M(3.0f) + M3, hl.M(3.0f) + hl.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (b9bVar.e) {
                        int measuredWidth3 = (int) ((getMeasuredWidth() - (hl.M(24.0f) << 1)) * b9bVar.F);
                        if (measuredWidth3 < hl.M(1.0f)) {
                            measuredWidth3 = hl.M(1.0f);
                        }
                        int M4 = hl.M(24.0f) + measuredWidth3;
                        canvas.drawLine(M2, hl.M(20.0f), hl.M(24.0f) + measuredWidth3, hl.M(20.0f), paint4);
                        canvas.drawRect(M4, hl.M(20.0f) - hl.M(3.0f), hl.M(3.0f) + M4, hl.M(3.0f) + hl.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = b9bVar.L;
                    float f11 = b9bVar.K;
                    if (z) {
                        float f12 = f11 + 0.024615385f;
                        b9bVar.K = f12;
                        if (f12 > 1.0f) {
                            b9bVar.K = 1.0f;
                            b9bVar.L = false;
                        }
                    } else {
                        float f13 = f11 - 0.024615385f;
                        b9bVar.K = f13;
                        if (f13 < 0.0f) {
                            b9bVar.K = 0.0f;
                            b9bVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = hl.P;
                rectF2.set(hl.M(24.0f), hl.M(17.0f), getMeasuredWidth() - hl.M(24.0f), hl.M(23.0f));
                he1Var.f = getMeasuredWidth();
                he1Var.a(hl.M(3.0f), canvas, rectF2, null);
                int M22 = hl.M(24.0f);
                if (b9bVar.e) {
                }
                if (b9bVar.e) {
                }
                break;
            case 16:
                canvas.drawColor(xrb.v0(xrb.e7, ((qfc) obj).J0));
                break;
            case 17:
                lvc lvcVar = (lvc) obj;
                float e = lvcVar.L.e(false, lvcVar.K);
                if (lvcVar.R != null && getWidth() > 0) {
                    lvcVar.b(canvas, e);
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
                u3a u3aVar = (u3a) this.b;
                int[] iArr = u3aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = u3aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                hl.X1(u3aVar.c, rect, u3aVar.J, u3aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(24.0f));
                break;
            case 3:
            case 4:
            case 5:
            case 7:
            case 9:
            case 13:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((aia) obj).L.E1.R, TLObject.FLAG_30));
                break;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((poa) obj).getMeasuredHeight());
                break;
            case 10:
                h3b h3bVar = (h3b) obj;
                if (h3bVar.I) {
                    M = (h3bVar.o0().getMeasuredHeight() + h3bVar.J) - hl.M(16.0f);
                } else {
                    int M3 = hl.M(140.0f) + h3bVar.J;
                    M = hl.M(24.0f) + h3bVar.E.getMeasuredHeight() > M3 ? hl.M(24.0f) + h3bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                o6b o6bVar = ((g6b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - hl.M(4.0f);
                int i3 = o6bVar.o3;
                int max = Math.max(i3 > 0 ? hl.M(4.0f) + i3 : 0, (int) (size - Math.min(hl.M(4.0f) + ((r6.b() - 1) * size2), o6bVar.f3 * size2)));
                o6bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                qlb qlbVar = (qlb) obj;
                if (qlbVar.I) {
                    M2 = (qlbVar.o0().getMeasuredHeight() + qlbVar.J) - hl.M(16.0f);
                } else {
                    int M4 = hl.M(140.0f) + qlbVar.J;
                    M2 = hl.M(24.0f) + qlbVar.E.getMeasuredHeight() > M4 ? hl.M(24.0f) + qlbVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((r3c) obj).fragmentView;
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
    public /* synthetic */ eu8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
