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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hv8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv8(Context context, ysb ysbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, ysbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(ctb.Yl, ctb.z5, ctb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(gl.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                ugb ugbVar = (ugb) this.b;
                canvas.translate(ugbVar.d1.getX() + ugbVar.m0.getX(), ugbVar.d1.getY() + ugbVar.m0.getY());
                kgb kgbVar = ugbVar.d1;
                kgbVar.k(canvas, kgbVar.getBounds(), ugbVar.d1.getOver2Alpha());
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
                ija ijaVar = (ija) this.b;
                cm0 cm0Var = ijaVar.M2;
                cm0Var.setBounds(0, (getMeasuredHeight() - ijaVar.x2.d) - gl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                cm0Var.draw(canvas);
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
                ((vra) this.b).S();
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
        int i3 = nr7.d4;
        int i4 = 1;
        float f5 = 0.0f;
        float f6 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 1:
                canvas.save();
                canvas.translate(gl.O(22.6f), gl.O(21.66f));
                ((kk9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 2:
                int M = gl.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas);
                break;
            case 3:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 7:
                super.onDraw(canvas);
                int S0 = gl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = gl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                wia wiaVar = (wia) obj;
                RectF rectF = wiaVar.n;
                Paint paint2 = wiaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), paint2);
                break;
            case 9:
                vra vraVar = (vra) obj;
                if (vraVar.b != null && !vraVar.K) {
                    Drawable newDrawable = vraVar.getNewDrawable();
                    boolean newDrawableMotion = vraVar.getNewDrawableMotion();
                    if (newDrawable != vraVar.b && newDrawable != null) {
                        if (ctb.f1()) {
                            vraVar.d = vraVar.b;
                            vraVar.e = vraVar.c;
                        }
                        if (newDrawable instanceof tk7) {
                            ((tk7) newDrawable).p(vraVar.M);
                        }
                        vraVar.b = newDrawable;
                        if (vraVar.N && (newDrawable instanceof h92)) {
                            ((h92) newDrawable).f(this);
                        }
                        if (vraVar.N) {
                            Drawable drawable2 = vraVar.b;
                            if (drawable2 instanceof tk7) {
                                ((tk7) drawable2).k();
                            }
                        }
                        vraVar.c = newDrawableMotion;
                        vraVar.d0 = 0.0f;
                        vraVar.T(vraVar.b);
                        vraVar.F();
                    } else if (vraVar.c != newDrawableMotion) {
                        vraVar.c = newDrawableMotion;
                        vraVar.F();
                    }
                    vraVar.d0 = Utilities.i((gl.t / 200.0f) + vraVar.d0, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < i2) {
                        Drawable drawable3 = i5 == 0 ? vraVar.d : vraVar.b;
                        if (drawable3 == null) {
                            i = i2;
                            f4 = f6;
                        } else {
                            if (i5 != i4 || vraVar.d == null || vraVar.H == null) {
                                drawable3.setAlpha(i3);
                            } else {
                                drawable3.setAlpha((int) (vraVar.d0 * 255.0f));
                            }
                            if (i5 == 0 ? vraVar.e : vraVar.c) {
                                f3 = vraVar.E;
                                f = vraVar.x;
                                f2 = vraVar.y;
                            } else {
                                f = f5;
                                f2 = f;
                                f3 = f6;
                            }
                            if (drawable3 instanceof tk7) {
                                tk7 tk7Var = (tk7) drawable3;
                                if (tk7Var.u != null) {
                                    int currentActionBarHeight = (vraVar.O() ? a.getCurrentActionBarHeight() : 0) + ((vraVar.P() && vraVar.s) ? gl.m : 0);
                                    int measuredHeight = vraVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight : getHeight();
                                    i = i2;
                                    float max = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight / drawable3.getIntrinsicHeight());
                                    f4 = f6;
                                    int ceil = (int) Math.ceil(drawable3.getIntrinsicWidth() * max * f3);
                                    int ceil2 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max * f3);
                                    int measuredWidth = ((getMeasuredWidth() - ceil) / 2) + ((int) f);
                                    int i6 = ((measuredHeight - ceil2) / 2) + vraVar.F + currentActionBarHeight + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight, ceil, getMeasuredHeight() - vraVar.h);
                                    drawable3.setBounds(measuredWidth, i6, ceil + measuredWidth, ceil2 + i6);
                                    drawable3.draw(canvas);
                                    vraVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    i = i2;
                                    f4 = f6;
                                    if (vraVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - vraVar.h);
                                    }
                                    tk7Var.f = vraVar.F;
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), (int) ((getRootView().getMeasuredHeight() - vraVar.F) + f2));
                                    drawable3.draw(canvas);
                                    if (vraVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                i = i2;
                                f4 = f6;
                                if (drawable3 instanceof ColorDrawable) {
                                    if (vraVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - vraVar.h);
                                    }
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable3.draw(canvas);
                                    vraVar.G(canvas);
                                    if (vraVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable3 instanceof GradientDrawable) {
                                    if (vraVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - vraVar.h);
                                    }
                                    drawable3.setBounds(0, vraVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + vraVar.F);
                                    drawable3.draw(canvas);
                                    vraVar.G(canvas);
                                    if (vraVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable3 instanceof BitmapDrawable)) {
                                    if (vraVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - vraVar.h);
                                    }
                                    if (drawable3 instanceof h92) {
                                        h92 h92Var = (h92) drawable3;
                                        h92Var.b = this;
                                        tk7 tk7Var2 = h92Var.f;
                                        if (tk7Var2 != null) {
                                            tk7Var2.p(this);
                                        }
                                    }
                                    float f7 = f3 - f4;
                                    float d = sw6.d(-getMeasuredWidth(), f7, 2.0f, f);
                                    float d2 = sw6.d(-getRootView().getMeasuredHeight(), f7, 2.0f, f2);
                                    drawable3.setBounds((int) d, (int) (vraVar.F + d2), (int) ((getMeasuredWidth() * f3) + d), (int) et2.i(getRootView().getMeasuredHeight(), f3, vraVar.F, d2));
                                    drawable3.draw(canvas);
                                    vraVar.G(canvas);
                                    if (vraVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable3).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f8 = 2.0f / gl.p;
                                    canvas.scale(f8, f8);
                                    drawable3.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f8), (int) Math.ceil(getRootView().getMeasuredHeight() / f8));
                                    drawable3.draw(canvas);
                                    vraVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (vraVar.O() ? a.getCurrentActionBarHeight() : 0) + ((vraVar.P() && vraVar.s) ? gl.m : 0);
                                    int measuredHeight2 = vraVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max2 = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight2 / drawable3.getIntrinsicHeight());
                                    int ceil3 = (int) Math.ceil(drawable3.getIntrinsicWidth() * max2 * f3);
                                    int ceil4 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max2 * f3);
                                    int measuredWidth2 = ((getMeasuredWidth() - ceil3) / 2) + ((int) f);
                                    int i7 = ((measuredHeight2 - ceil4) / 2) + vraVar.F + currentActionBarHeight2 + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil3, getMeasuredHeight() - vraVar.h);
                                    drawable3.setBounds(measuredWidth2, i7, ceil3 + measuredWidth2, ceil4 + i7);
                                    drawable3.draw(canvas);
                                    vraVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 0 && (drawable = vraVar.d) != null && vraVar.d0 >= f4) {
                                if (vraVar.N && (drawable instanceof h92)) {
                                    ((h92) drawable).g(vraVar.M);
                                }
                                if (vraVar.N) {
                                    Drawable drawable4 = vraVar.d;
                                    if (drawable4 instanceof tk7) {
                                        ((tk7) drawable4).l();
                                    }
                                }
                                vraVar.d = null;
                                vraVar.e = false;
                                vraVar.F();
                                vraVar.M.invalidate();
                            }
                        }
                        i5++;
                        i2 = i;
                        f6 = f4;
                        i3 = nr7.d4;
                        i4 = 1;
                        f5 = 0.0f;
                    }
                    if (vraVar.d0 != f6) {
                        vraVar.M.invalidate();
                        break;
                    }
                }
                break;
            case 12:
                super.onDraw(canvas);
                int w0 = ctb.w0(null, ctb.Mj, false);
                fab fabVar = (fab) obj;
                te1 te1Var = fabVar.M;
                Paint paint3 = fabVar.a;
                paint3.setColor(w0);
                Paint paint4 = fabVar.b;
                paint4.setColor(w0);
                Paint paint5 = fabVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(nr7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = fabVar.d;
                paint6.setColor(ctb.w0(null, ctb.d6, false));
                canvas.drawLine(gl.M(24.0f), gl.M(20.0f), getMeasuredWidth() - gl.M(24.0f), gl.M(20.0f), paint3);
                if (!fabVar.e) {
                    float f9 = fabVar.K;
                    if (f9 != 0.0f) {
                        float f10 = f9 - 0.10666667f;
                        fabVar.K = f10;
                        if (f10 < 0.0f) {
                            fabVar.K = 0.0f;
                        }
                    }
                    int M2 = gl.M(24.0f);
                    if (fabVar.e) {
                        int M3 = gl.M(24.0f) + ((int) ((getMeasuredWidth() - (gl.M(24.0f) << 1)) * fabVar.G));
                        canvas.drawLine(M2, gl.M(20.0f), gl.M(24.0f) + r2, gl.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, gl.M(20.0f) - gl.M(3.0f), gl.M(3.0f) + M3, gl.M(3.0f) + gl.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (fabVar.e) {
                        int measuredWidth3 = (int) ((getMeasuredWidth() - (gl.M(24.0f) << 1)) * fabVar.F);
                        if (measuredWidth3 < gl.M(1.0f)) {
                            measuredWidth3 = gl.M(1.0f);
                        }
                        int M4 = gl.M(24.0f) + measuredWidth3;
                        canvas.drawLine(M2, gl.M(20.0f), gl.M(24.0f) + measuredWidth3, gl.M(20.0f), paint4);
                        canvas.drawRect(M4, gl.M(20.0f) - gl.M(3.0f), gl.M(3.0f) + M4, gl.M(3.0f) + gl.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = fabVar.L;
                    float f11 = fabVar.K;
                    if (z) {
                        float f12 = f11 + 0.024615385f;
                        fabVar.K = f12;
                        if (f12 > 1.0f) {
                            fabVar.K = 1.0f;
                            fabVar.L = false;
                        }
                    } else {
                        float f13 = f11 - 0.024615385f;
                        fabVar.K = f13;
                        if (f13 < 0.0f) {
                            fabVar.K = 0.0f;
                            fabVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = gl.P;
                rectF2.set(gl.M(24.0f), gl.M(17.0f), getMeasuredWidth() - gl.M(24.0f), gl.M(23.0f));
                te1Var.f = getMeasuredWidth();
                te1Var.a(gl.M(3.0f), canvas, rectF2, null);
                int M22 = gl.M(24.0f);
                if (fabVar.e) {
                }
                if (fabVar.e) {
                }
                break;
            case 16:
                canvas.drawColor(ctb.v0(ctb.e7, ((vgc) obj).H0));
                break;
            case 17:
                owc owcVar = (owc) obj;
                float e = owcVar.L.e(false, owcVar.K);
                if (owcVar.R != null && getWidth() > 0) {
                    owcVar.b(canvas, e);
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
                w4a w4aVar = (w4a) this.b;
                int[] iArr = w4aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = w4aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                gl.X1(w4aVar.c, rect, w4aVar.J, w4aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((fja) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((wpa) obj).getMeasuredHeight());
                break;
            case 10:
                l4b l4bVar = (l4b) obj;
                if (l4bVar.I) {
                    M = (l4bVar.o0().getMeasuredHeight() + l4bVar.J) - gl.M(16.0f);
                } else {
                    int M3 = gl.M(140.0f) + l4bVar.J;
                    M = gl.M(24.0f) + l4bVar.E.getMeasuredHeight() > M3 ? gl.M(24.0f) + l4bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                t7b t7bVar = ((l7b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - gl.M(4.0f);
                int i3 = t7bVar.o3;
                int max = Math.max(i3 > 0 ? gl.M(4.0f) + i3 : 0, (int) (size - Math.min(gl.M(4.0f) + ((r6.b() - 1) * size2), t7bVar.f3 * size2)));
                t7bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                vmb vmbVar = (vmb) obj;
                if (vmbVar.I) {
                    M2 = (vmbVar.o0().getMeasuredHeight() + vmbVar.J) - gl.M(16.0f);
                } else {
                    int M4 = gl.M(140.0f) + vmbVar.J;
                    M2 = gl.M(24.0f) + vmbVar.E.getMeasuredHeight() > M4 ? gl.M(24.0f) + vmbVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((w4c) obj).fragmentView;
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
    public /* synthetic */ hv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
