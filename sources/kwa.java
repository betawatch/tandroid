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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kwa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kwa(nwa nwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = nwaVar;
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
        gr5 gr5Var;
        afa afaVar;
        int i;
        int i2;
        Drawable drawable;
        lwa lwaVar;
        lwa lwaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        nwa nwaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = nwaVar.b;
                gr5 gr5Var2 = nwaVar.H;
                afa afaVar2 = nwaVar.S;
                if (drawable2 != null && !nwaVar.K) {
                    Drawable newDrawable = nwaVar.getNewDrawable();
                    boolean newDrawableMotion = nwaVar.getNewDrawableMotion();
                    if (newDrawable != nwaVar.b && newDrawable != null) {
                        if (eyb.f1()) {
                            nwaVar.d = nwaVar.b;
                            nwaVar.e = nwaVar.c;
                        }
                        Drawable drawable3 = nwaVar.b;
                        if (drawable3 instanceof yn7) {
                            ((yn7) drawable3).r(null);
                        }
                        if (newDrawable instanceof yn7) {
                            yn7 yn7Var = (yn7) newDrawable;
                            yn7Var.t(nwaVar.M);
                            yn7Var.s(afaVar2);
                            yn7Var.r(nwaVar.O);
                        }
                        Drawable drawable4 = nwaVar.b;
                        if ((drawable4 instanceof yn7) && nwaVar.d != drawable4) {
                            ((yn7) drawable4).s(null);
                        }
                        nwaVar.b = newDrawable;
                        if (nwaVar.P && (newDrawable instanceof ba2)) {
                            ((ba2) newDrawable).f(this);
                        }
                        if (nwaVar.P) {
                            Drawable drawable5 = nwaVar.b;
                            if (drawable5 instanceof yn7) {
                                ((yn7) drawable5).m();
                            }
                        }
                        nwaVar.c = newDrawableMotion;
                        nwaVar.Q = 0.0f;
                        nwaVar.N(nwaVar.b);
                        nwaVar.F();
                    } else if (nwaVar.c != newDrawableMotion) {
                        nwaVar.c = newDrawableMotion;
                        nwaVar.F();
                    }
                    float f8 = 1.0f;
                    nwaVar.Q = Utilities.i((bm.t / 200.0f) + nwaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? nwaVar.d : nwaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            gr5Var = gr5Var2;
                            afaVar = afaVar2;
                        } else {
                            if (i5 != 1 || nwaVar.d == null || gr5Var2 == null) {
                                drawable6.setAlpha(sv7.d4);
                            } else {
                                drawable6.setAlpha((int) (nwaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? nwaVar.e : nwaVar.c) {
                                f = nwaVar.E;
                                f3 = nwaVar.x;
                                f4 = nwaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof yn7;
                            f5 = f7;
                            if (z2) {
                                yn7 yn7Var2 = (yn7) drawable6;
                                if (yn7Var2.t != null) {
                                    int currentActionBarHeight = nwaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (nwaVar.I()) {
                                        f6 = 2.0f;
                                        if (nwaVar.s) {
                                            i3 = bm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !nwaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            gr5Var = gr5Var2;
                                            afaVar = afaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + nwaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - nwaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            nwaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                xn7 xn7Var = nwaVar.R;
                                                if (nwaVar.N != null) {
                                                    Matrix matrix = yn7Var2.j0;
                                                    Bitmap bitmap = yn7Var2.t;
                                                    if (bitmap == null || yn7Var2.L == null || (list = yn7Var2.J) == null || (i4 = yn7Var2.K) < 0 || i4 >= list.size()) {
                                                        lwa lwaVar3 = nwaVar.N;
                                                        lwaVar3.d = false;
                                                        lwaVar3.b();
                                                    } else {
                                                        Rect bounds = yn7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (yn7Var2.s < 0 && yn7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((i6d) yn7Var2.J.get(yn7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((i6d) yn7Var2.J.get(yn7Var2.K)).a;
                                                        float[] fArr = yn7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        xn7Var.a = fArr[0];
                                                        xn7Var.b = fArr[1];
                                                        xn7Var.c = rectF.width() * hypot;
                                                        xn7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        xn7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        xn7Var.f = f11 < f5;
                                                        lwa lwaVar4 = nwaVar.N;
                                                        lwaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(xn7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(xn7Var.d));
                                                        double radians = Math.toRadians(xn7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        nwa.O(lwaVar4, ((int) Math.ceil((xn7Var.d * abs2) + (xn7Var.c * abs))) + 2, ((int) Math.ceil((xn7Var.d * abs) + (xn7Var.c * abs2))) + 2);
                                                        kwa kwaVar = lwaVar4.a;
                                                        nwa.O(kwaVar, max3, max4);
                                                        kwaVar.setScaleX(xn7Var.c / max3);
                                                        kwaVar.setScaleY(((xn7Var.f ? -1 : 1) * xn7Var.d) / max4);
                                                        kwaVar.setRotation(xn7Var.e);
                                                        kwaVar.setTranslationX((r10 - max3) / f6);
                                                        kwaVar.setTranslationY((r6 - max4) / f6);
                                                        lwaVar4.b = xn7Var.a;
                                                        lwaVar4.c = xn7Var.b;
                                                        lwaVar4.a();
                                                        lwaVar4.d = true;
                                                        lwaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!nwaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    gr5Var = gr5Var2;
                                    afaVar = afaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + nwaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - nwaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    nwaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    afaVar = afaVar2;
                                    gr5Var = gr5Var2;
                                    if (i5 == 1 && (lwaVar2 = nwaVar.N) != null) {
                                        lwaVar2.d = false;
                                        lwaVar2.b();
                                    }
                                    if (nwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - nwaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, nwaVar.F, getMeasuredWidth(), nwaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (nwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                gr5Var = gr5Var2;
                                afaVar = afaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (nwaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - nwaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    nwaVar.G(canvas);
                                    if (nwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (nwaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - nwaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, nwaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + nwaVar.F);
                                    drawable6.draw(canvas);
                                    nwaVar.G(canvas);
                                    if (nwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (nwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - nwaVar.h);
                                    }
                                    if (drawable6 instanceof ba2) {
                                        ba2 ba2Var = (ba2) drawable6;
                                        ba2Var.b = this;
                                        yn7 yn7Var3 = ba2Var.f;
                                        if (yn7Var3 != null) {
                                            yn7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float A = jo4.A(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float A2 = jo4.A(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) A, (int) (nwaVar.F + A2), (int) ((getMeasuredWidth() * f) + A), (int) zu2.f(getRootView().getMeasuredHeight(), f, nwaVar.F, A2));
                                    drawable6.draw(canvas);
                                    nwaVar.G(canvas);
                                    if (nwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / bm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    nwaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (nwaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((nwaVar.I() && nwaVar.s) ? bm.m : 0);
                                    int measuredHeight3 = nwaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + nwaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - nwaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    nwaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (lwaVar = nwaVar.N) != null) {
                                if (!z) {
                                    lwaVar.d = false;
                                    lwaVar.b();
                                }
                                nwaVar.N.setAlpha((nwaVar.d == null || gr5Var == null) ? f2 : nwaVar.Q);
                            }
                            if (i5 == 0 && (drawable = nwaVar.d) != null && nwaVar.Q >= f2) {
                                if (nwaVar.P && (drawable instanceof ba2)) {
                                    ((ba2) drawable).g(nwaVar.M);
                                }
                                if (nwaVar.P) {
                                    Drawable drawable7 = nwaVar.d;
                                    if (drawable7 instanceof yn7) {
                                        ((yn7) drawable7).n();
                                    }
                                }
                                nwaVar.d = null;
                                nwaVar.e = false;
                                nwaVar.F();
                                nwaVar.M.invalidate();
                                bm.f3(afaVar);
                            }
                        }
                        i5++;
                        gr5Var2 = gr5Var;
                        f8 = f2;
                        f7 = f5;
                        afaVar2 = afaVar;
                    }
                    if (nwaVar.Q != f8) {
                        nwaVar.M.invalidate();
                        break;
                    }
                } else {
                    lwa lwaVar5 = nwaVar.N;
                    if (lwaVar5 != null) {
                        lwaVar5.d = false;
                        lwaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = nwaVar.b;
                if ((drawable8 instanceof yn7) && nwaVar.M != null) {
                    yn7 yn7Var4 = (yn7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = yn7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        yn7Var4.L.h(canvas, null);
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
                lwa lwaVar = this.b.N;
                if (lwaVar != null) {
                    lwaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
