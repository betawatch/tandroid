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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mwa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mwa(pwa pwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pwaVar;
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
        ir5 ir5Var;
        bfa bfaVar;
        int i;
        int i2;
        Drawable drawable;
        nwa nwaVar;
        nwa nwaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        pwa pwaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = pwaVar.b;
                ir5 ir5Var2 = pwaVar.H;
                bfa bfaVar2 = pwaVar.S;
                if (drawable2 != null && !pwaVar.K) {
                    Drawable newDrawable = pwaVar.getNewDrawable();
                    boolean newDrawableMotion = pwaVar.getNewDrawableMotion();
                    if (newDrawable != pwaVar.b && newDrawable != null) {
                        if (gyb.f1()) {
                            pwaVar.d = pwaVar.b;
                            pwaVar.e = pwaVar.c;
                        }
                        Drawable drawable3 = pwaVar.b;
                        if (drawable3 instanceof ao7) {
                            ((ao7) drawable3).r(null);
                        }
                        if (newDrawable instanceof ao7) {
                            ao7 ao7Var = (ao7) newDrawable;
                            ao7Var.t(pwaVar.M);
                            ao7Var.s(bfaVar2);
                            ao7Var.r(pwaVar.O);
                        }
                        Drawable drawable4 = pwaVar.b;
                        if ((drawable4 instanceof ao7) && pwaVar.d != drawable4) {
                            ((ao7) drawable4).s(null);
                        }
                        pwaVar.b = newDrawable;
                        if (pwaVar.P && (newDrawable instanceof ba2)) {
                            ((ba2) newDrawable).f(this);
                        }
                        if (pwaVar.P) {
                            Drawable drawable5 = pwaVar.b;
                            if (drawable5 instanceof ao7) {
                                ((ao7) drawable5).m();
                            }
                        }
                        pwaVar.c = newDrawableMotion;
                        pwaVar.Q = 0.0f;
                        pwaVar.N(pwaVar.b);
                        pwaVar.F();
                    } else if (pwaVar.c != newDrawableMotion) {
                        pwaVar.c = newDrawableMotion;
                        pwaVar.F();
                    }
                    float f8 = 1.0f;
                    pwaVar.Q = Utilities.i((bm.t / 200.0f) + pwaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? pwaVar.d : pwaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            ir5Var = ir5Var2;
                            bfaVar = bfaVar2;
                        } else {
                            if (i5 != 1 || pwaVar.d == null || ir5Var2 == null) {
                                drawable6.setAlpha(uv7.d4);
                            } else {
                                drawable6.setAlpha((int) (pwaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? pwaVar.e : pwaVar.c) {
                                f = pwaVar.E;
                                f3 = pwaVar.x;
                                f4 = pwaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof ao7;
                            f5 = f7;
                            if (z2) {
                                ao7 ao7Var2 = (ao7) drawable6;
                                if (ao7Var2.t != null) {
                                    int currentActionBarHeight = pwaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (pwaVar.I()) {
                                        f6 = 2.0f;
                                        if (pwaVar.s) {
                                            i3 = bm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !pwaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            ir5Var = ir5Var2;
                                            bfaVar = bfaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + pwaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - pwaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            pwaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                zn7 zn7Var = pwaVar.R;
                                                if (pwaVar.N != null) {
                                                    Matrix matrix = ao7Var2.j0;
                                                    Bitmap bitmap = ao7Var2.t;
                                                    if (bitmap == null || ao7Var2.L == null || (list = ao7Var2.J) == null || (i4 = ao7Var2.K) < 0 || i4 >= list.size()) {
                                                        nwa nwaVar3 = pwaVar.N;
                                                        nwaVar3.d = false;
                                                        nwaVar3.b();
                                                    } else {
                                                        Rect bounds = ao7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (ao7Var2.s < 0 && ao7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((k6d) ao7Var2.J.get(ao7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((k6d) ao7Var2.J.get(ao7Var2.K)).a;
                                                        float[] fArr = ao7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        zn7Var.a = fArr[0];
                                                        zn7Var.b = fArr[1];
                                                        zn7Var.c = rectF.width() * hypot;
                                                        zn7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        zn7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        zn7Var.f = f11 < f5;
                                                        nwa nwaVar4 = pwaVar.N;
                                                        nwaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(zn7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(zn7Var.d));
                                                        double radians = Math.toRadians(zn7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        pwa.O(nwaVar4, ((int) Math.ceil((zn7Var.d * abs2) + (zn7Var.c * abs))) + 2, ((int) Math.ceil((zn7Var.d * abs) + (zn7Var.c * abs2))) + 2);
                                                        mwa mwaVar = nwaVar4.a;
                                                        pwa.O(mwaVar, max3, max4);
                                                        mwaVar.setScaleX(zn7Var.c / max3);
                                                        mwaVar.setScaleY(((zn7Var.f ? -1 : 1) * zn7Var.d) / max4);
                                                        mwaVar.setRotation(zn7Var.e);
                                                        mwaVar.setTranslationX((r10 - max3) / f6);
                                                        mwaVar.setTranslationY((r6 - max4) / f6);
                                                        nwaVar4.b = zn7Var.a;
                                                        nwaVar4.c = zn7Var.b;
                                                        nwaVar4.a();
                                                        nwaVar4.d = true;
                                                        nwaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!pwaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    ir5Var = ir5Var2;
                                    bfaVar = bfaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + pwaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - pwaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    pwaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    bfaVar = bfaVar2;
                                    ir5Var = ir5Var2;
                                    if (i5 == 1 && (nwaVar2 = pwaVar.N) != null) {
                                        nwaVar2.d = false;
                                        nwaVar2.b();
                                    }
                                    if (pwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - pwaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, pwaVar.F, getMeasuredWidth(), pwaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (pwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                ir5Var = ir5Var2;
                                bfaVar = bfaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (pwaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - pwaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    pwaVar.G(canvas);
                                    if (pwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (pwaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - pwaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, pwaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + pwaVar.F);
                                    drawable6.draw(canvas);
                                    pwaVar.G(canvas);
                                    if (pwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (pwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - pwaVar.h);
                                    }
                                    if (drawable6 instanceof ba2) {
                                        ba2 ba2Var = (ba2) drawable6;
                                        ba2Var.b = this;
                                        ao7 ao7Var3 = ba2Var.f;
                                        if (ao7Var3 != null) {
                                            ao7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float A = jo4.A(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float A2 = jo4.A(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) A, (int) (pwaVar.F + A2), (int) ((getMeasuredWidth() * f) + A), (int) zu2.f(getRootView().getMeasuredHeight(), f, pwaVar.F, A2));
                                    drawable6.draw(canvas);
                                    pwaVar.G(canvas);
                                    if (pwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / bm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    pwaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (pwaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((pwaVar.I() && pwaVar.s) ? bm.m : 0);
                                    int measuredHeight3 = pwaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + pwaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - pwaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    pwaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (nwaVar = pwaVar.N) != null) {
                                if (!z) {
                                    nwaVar.d = false;
                                    nwaVar.b();
                                }
                                pwaVar.N.setAlpha((pwaVar.d == null || ir5Var == null) ? f2 : pwaVar.Q);
                            }
                            if (i5 == 0 && (drawable = pwaVar.d) != null && pwaVar.Q >= f2) {
                                if (pwaVar.P && (drawable instanceof ba2)) {
                                    ((ba2) drawable).g(pwaVar.M);
                                }
                                if (pwaVar.P) {
                                    Drawable drawable7 = pwaVar.d;
                                    if (drawable7 instanceof ao7) {
                                        ((ao7) drawable7).n();
                                    }
                                }
                                pwaVar.d = null;
                                pwaVar.e = false;
                                pwaVar.F();
                                pwaVar.M.invalidate();
                                bm.f3(bfaVar);
                            }
                        }
                        i5++;
                        ir5Var2 = ir5Var;
                        f8 = f2;
                        f7 = f5;
                        bfaVar2 = bfaVar;
                    }
                    if (pwaVar.Q != f8) {
                        pwaVar.M.invalidate();
                        break;
                    }
                } else {
                    nwa nwaVar5 = pwaVar.N;
                    if (nwaVar5 != null) {
                        nwaVar5.d = false;
                        nwaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = pwaVar.b;
                if ((drawable8 instanceof ao7) && pwaVar.M != null) {
                    ao7 ao7Var4 = (ao7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = ao7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        ao7Var4.L.h(canvas, null);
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
                nwa nwaVar = this.b.N;
                if (nwaVar != null) {
                    nwaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
