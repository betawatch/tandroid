// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jwa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jwa(mwa mwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mwaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.L();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01af  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        fr5 fr5Var;
        zea zeaVar;
        int i;
        int i2;
        Drawable drawable;
        kwa kwaVar;
        kwa kwaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        mwa mwaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = mwaVar.b;
                fr5 fr5Var2 = mwaVar.H;
                zea zeaVar2 = mwaVar.S;
                if (drawable2 != null && !mwaVar.K) {
                    Drawable newDrawable = mwaVar.getNewDrawable();
                    boolean newDrawableMotion = mwaVar.getNewDrawableMotion();
                    if (newDrawable != mwaVar.b && newDrawable != null) {
                        if (cyb.f1()) {
                            mwaVar.d = mwaVar.b;
                            mwaVar.e = mwaVar.c;
                        }
                        Drawable drawable3 = mwaVar.b;
                        if (drawable3 instanceof xn7) {
                            ((xn7) drawable3).r(null);
                        }
                        if (newDrawable instanceof xn7) {
                            xn7 xn7Var = (xn7) newDrawable;
                            xn7Var.t(mwaVar.M);
                            xn7Var.s(zeaVar2);
                            xn7Var.r(mwaVar.O);
                        }
                        Drawable drawable4 = mwaVar.b;
                        if ((drawable4 instanceof xn7) && mwaVar.d != drawable4) {
                            ((xn7) drawable4).s(null);
                        }
                        mwaVar.b = newDrawable;
                        if (mwaVar.P && (newDrawable instanceof ba2)) {
                            ((ba2) newDrawable).f(this);
                        }
                        if (mwaVar.P) {
                            Drawable drawable5 = mwaVar.b;
                            if (drawable5 instanceof xn7) {
                                ((xn7) drawable5).m();
                            }
                        }
                        mwaVar.c = newDrawableMotion;
                        mwaVar.Q = 0.0f;
                        mwaVar.N(mwaVar.b);
                        mwaVar.F();
                    } else if (mwaVar.c != newDrawableMotion) {
                        mwaVar.c = newDrawableMotion;
                        mwaVar.F();
                    }
                    float f8 = 1.0f;
                    mwaVar.Q = Utilities.i((bm.t / 200.0f) + mwaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? mwaVar.d : mwaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            fr5Var = fr5Var2;
                            zeaVar = zeaVar2;
                        } else {
                            if (i5 != 1 || mwaVar.d == null || fr5Var2 == null) {
                                drawable6.setAlpha(rv7.d4);
                            } else {
                                drawable6.setAlpha((int) (mwaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? mwaVar.e : mwaVar.c) {
                                f = mwaVar.E;
                                f3 = mwaVar.x;
                                f4 = mwaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof xn7;
                            f5 = f7;
                            if (z2) {
                                xn7 xn7Var2 = (xn7) drawable6;
                                if (xn7Var2.t != null) {
                                    int currentActionBarHeight = mwaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (mwaVar.I()) {
                                        f6 = 2.0f;
                                        if (mwaVar.s) {
                                            i3 = bm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !mwaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            fr5Var = fr5Var2;
                                            zeaVar = zeaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + mwaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - mwaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            mwaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                wn7 wn7Var = mwaVar.R;
                                                if (mwaVar.N != null) {
                                                    Matrix matrix = xn7Var2.j0;
                                                    Bitmap bitmap = xn7Var2.t;
                                                    if (bitmap == null || xn7Var2.L == null || (list = xn7Var2.J) == null || (i4 = xn7Var2.K) < 0 || i4 >= list.size()) {
                                                        kwa kwaVar3 = mwaVar.N;
                                                        kwaVar3.d = false;
                                                        kwaVar3.b();
                                                    } else {
                                                        Rect bounds = xn7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (xn7Var2.s < 0 && xn7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((g6d) xn7Var2.J.get(xn7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((g6d) xn7Var2.J.get(xn7Var2.K)).a;
                                                        float[] fArr = xn7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        wn7Var.a = fArr[0];
                                                        wn7Var.b = fArr[1];
                                                        wn7Var.c = rectF.width() * hypot;
                                                        wn7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        wn7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        wn7Var.f = f11 < f5;
                                                        kwa kwaVar4 = mwaVar.N;
                                                        kwaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(wn7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(wn7Var.d));
                                                        double radians = Math.toRadians(wn7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        mwa.O(kwaVar4, ((int) Math.ceil((wn7Var.d * abs2) + (wn7Var.c * abs))) + 2, ((int) Math.ceil((wn7Var.d * abs) + (wn7Var.c * abs2))) + 2);
                                                        jwa jwaVar = kwaVar4.a;
                                                        mwa.O(jwaVar, max3, max4);
                                                        jwaVar.setScaleX(wn7Var.c / max3);
                                                        jwaVar.setScaleY(((wn7Var.f ? -1 : 1) * wn7Var.d) / max4);
                                                        jwaVar.setRotation(wn7Var.e);
                                                        jwaVar.setTranslationX((r10 - max3) / f6);
                                                        jwaVar.setTranslationY((r6 - max4) / f6);
                                                        kwaVar4.b = wn7Var.a;
                                                        kwaVar4.c = wn7Var.b;
                                                        kwaVar4.a();
                                                        kwaVar4.d = true;
                                                        kwaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!mwaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    fr5Var = fr5Var2;
                                    zeaVar = zeaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + mwaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - mwaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    mwaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    zeaVar = zeaVar2;
                                    fr5Var = fr5Var2;
                                    if (i5 == 1 && (kwaVar2 = mwaVar.N) != null) {
                                        kwaVar2.d = false;
                                        kwaVar2.b();
                                    }
                                    if (mwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - mwaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, mwaVar.F, getMeasuredWidth(), mwaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (mwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                fr5Var = fr5Var2;
                                zeaVar = zeaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (mwaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - mwaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    mwaVar.G(canvas);
                                    if (mwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (mwaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - mwaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, mwaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + mwaVar.F);
                                    drawable6.draw(canvas);
                                    mwaVar.G(canvas);
                                    if (mwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (mwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - mwaVar.h);
                                    }
                                    if (drawable6 instanceof ba2) {
                                        ba2 ba2Var = (ba2) drawable6;
                                        ba2Var.b = this;
                                        xn7 xn7Var3 = ba2Var.f;
                                        if (xn7Var3 != null) {
                                            xn7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float A = io4.A(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float A2 = io4.A(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) A, (int) (mwaVar.F + A2), (int) ((getMeasuredWidth() * f) + A), (int) zu2.f(getRootView().getMeasuredHeight(), f, mwaVar.F, A2));
                                    drawable6.draw(canvas);
                                    mwaVar.G(canvas);
                                    if (mwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / bm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    mwaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (mwaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((mwaVar.I() && mwaVar.s) ? bm.m : 0);
                                    int measuredHeight3 = mwaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + mwaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - mwaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    mwaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (kwaVar = mwaVar.N) != null) {
                                if (!z) {
                                    kwaVar.d = false;
                                    kwaVar.b();
                                }
                                mwaVar.N.setAlpha((mwaVar.d == null || fr5Var == null) ? f2 : mwaVar.Q);
                            }
                            if (i5 == 0 && (drawable = mwaVar.d) != null && mwaVar.Q >= f2) {
                                if (mwaVar.P && (drawable instanceof ba2)) {
                                    ((ba2) drawable).g(mwaVar.M);
                                }
                                if (mwaVar.P) {
                                    Drawable drawable7 = mwaVar.d;
                                    if (drawable7 instanceof xn7) {
                                        ((xn7) drawable7).n();
                                    }
                                }
                                mwaVar.d = null;
                                mwaVar.e = false;
                                mwaVar.F();
                                mwaVar.M.invalidate();
                                bm.f3(zeaVar);
                            }
                        }
                        i5++;
                        fr5Var2 = fr5Var;
                        f8 = f2;
                        f7 = f5;
                        zeaVar2 = zeaVar;
                    }
                    if (mwaVar.Q != f8) {
                        mwaVar.M.invalidate();
                        break;
                    }
                } else {
                    kwa kwaVar5 = mwaVar.N;
                    if (kwaVar5 != null) {
                        kwaVar5.d = false;
                        kwaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = mwaVar.b;
                if ((drawable8 instanceof xn7) && mwaVar.M != null) {
                    xn7 xn7Var4 = (xn7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = xn7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        xn7Var4.L.h(canvas, null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                kwa kwaVar = this.b.N;
                if (kwaVar != null) {
                    kwaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
