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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eva extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hva b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eva(hva hvaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hvaVar;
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
        jq5 jq5Var;
        jea jeaVar;
        int i;
        int i2;
        Drawable drawable;
        fva fvaVar;
        fva fvaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        hva hvaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = hvaVar.b;
                jq5 jq5Var2 = hvaVar.H;
                jea jeaVar2 = hvaVar.S;
                if (drawable2 != null && !hvaVar.K) {
                    Drawable newDrawable = hvaVar.getNewDrawable();
                    boolean newDrawableMotion = hvaVar.getNewDrawableMotion();
                    if (newDrawable != hvaVar.b && newDrawable != null) {
                        if (nwb.h1()) {
                            hvaVar.d = hvaVar.b;
                            hvaVar.e = hvaVar.c;
                        }
                        Drawable drawable3 = hvaVar.b;
                        if (drawable3 instanceof kn7) {
                            ((kn7) drawable3).q(null);
                        }
                        if (newDrawable instanceof kn7) {
                            kn7 kn7Var = (kn7) newDrawable;
                            kn7Var.s(hvaVar.M);
                            kn7Var.r(jeaVar2);
                            kn7Var.q(hvaVar.O);
                        }
                        Drawable drawable4 = hvaVar.b;
                        if ((drawable4 instanceof kn7) && hvaVar.d != drawable4) {
                            ((kn7) drawable4).r(null);
                        }
                        hvaVar.b = newDrawable;
                        if (hvaVar.P && (newDrawable instanceof da2)) {
                            ((da2) newDrawable).f(this);
                        }
                        if (hvaVar.P) {
                            Drawable drawable5 = hvaVar.b;
                            if (drawable5 instanceof kn7) {
                                ((kn7) drawable5).l();
                            }
                        }
                        hvaVar.c = newDrawableMotion;
                        hvaVar.Q = 0.0f;
                        hvaVar.N(hvaVar.b);
                        hvaVar.F();
                    } else if (hvaVar.c != newDrawableMotion) {
                        hvaVar.c = newDrawableMotion;
                        hvaVar.F();
                    }
                    float f8 = 1.0f;
                    hvaVar.Q = Utilities.i((bm.t / 200.0f) + hvaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? hvaVar.d : hvaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            jq5Var = jq5Var2;
                            jeaVar = jeaVar2;
                        } else {
                            if (i5 != 1 || hvaVar.d == null || jq5Var2 == null) {
                                drawable6.setAlpha(dv7.d4);
                            } else {
                                drawable6.setAlpha((int) (hvaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? hvaVar.e : hvaVar.c) {
                                f = hvaVar.E;
                                f3 = hvaVar.x;
                                f4 = hvaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof kn7;
                            f5 = f7;
                            if (z2) {
                                kn7 kn7Var2 = (kn7) drawable6;
                                if (kn7Var2.t != null) {
                                    int currentActionBarHeight = hvaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (hvaVar.I()) {
                                        f6 = 2.0f;
                                        if (hvaVar.s) {
                                            i3 = bm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !hvaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            jq5Var = jq5Var2;
                                            jeaVar = jeaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + hvaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - hvaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            hvaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                jn7 jn7Var = hvaVar.R;
                                                if (hvaVar.N != null) {
                                                    Matrix matrix = kn7Var2.g0;
                                                    Bitmap bitmap = kn7Var2.t;
                                                    if (bitmap == null || kn7Var2.L == null || (list = kn7Var2.J) == null || (i4 = kn7Var2.K) < 0 || i4 >= list.size()) {
                                                        fva fvaVar3 = hvaVar.N;
                                                        fvaVar3.d = false;
                                                        fvaVar3.b();
                                                    } else {
                                                        Rect bounds = kn7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (kn7Var2.s < 0 && kn7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((n4d) kn7Var2.J.get(kn7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((n4d) kn7Var2.J.get(kn7Var2.K)).a;
                                                        float[] fArr = kn7Var2.h0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        jn7Var.a = fArr[0];
                                                        jn7Var.b = fArr[1];
                                                        jn7Var.c = rectF.width() * hypot;
                                                        jn7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        jn7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        jn7Var.f = f11 < f5;
                                                        fva fvaVar4 = hvaVar.N;
                                                        fvaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(jn7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(jn7Var.d));
                                                        double radians = Math.toRadians(jn7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        hva.O(fvaVar4, ((int) Math.ceil((jn7Var.d * abs2) + (jn7Var.c * abs))) + 2, ((int) Math.ceil((jn7Var.d * abs) + (jn7Var.c * abs2))) + 2);
                                                        eva evaVar = fvaVar4.a;
                                                        hva.O(evaVar, max3, max4);
                                                        evaVar.setScaleX(jn7Var.c / max3);
                                                        evaVar.setScaleY(((jn7Var.f ? -1 : 1) * jn7Var.d) / max4);
                                                        evaVar.setRotation(jn7Var.e);
                                                        evaVar.setTranslationX((r10 - max3) / f6);
                                                        evaVar.setTranslationY((r6 - max4) / f6);
                                                        fvaVar4.b = jn7Var.a;
                                                        fvaVar4.c = jn7Var.b;
                                                        fvaVar4.a();
                                                        fvaVar4.d = true;
                                                        fvaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!hvaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    jq5Var = jq5Var2;
                                    jeaVar = jeaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + hvaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - hvaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    hvaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    jeaVar = jeaVar2;
                                    jq5Var = jq5Var2;
                                    if (i5 == 1 && (fvaVar2 = hvaVar.N) != null) {
                                        fvaVar2.d = false;
                                        fvaVar2.b();
                                    }
                                    if (hvaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - hvaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, hvaVar.F, getMeasuredWidth(), hvaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (hvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                jq5Var = jq5Var2;
                                jeaVar = jeaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (hvaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - hvaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    hvaVar.G(canvas);
                                    if (hvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (hvaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - hvaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, hvaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + hvaVar.F);
                                    drawable6.draw(canvas);
                                    hvaVar.G(canvas);
                                    if (hvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (hvaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - hvaVar.h);
                                    }
                                    if (drawable6 instanceof da2) {
                                        da2 da2Var = (da2) drawable6;
                                        da2Var.b = this;
                                        kn7 kn7Var3 = da2Var.f;
                                        if (kn7Var3 != null) {
                                            kn7Var3.s(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = j07.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = j07.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (hvaVar.F + d2), (int) ((getMeasuredWidth() * f) + d), (int) lu2.g(getRootView().getMeasuredHeight(), f, hvaVar.F, d2));
                                    drawable6.draw(canvas);
                                    hvaVar.G(canvas);
                                    if (hvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / bm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    hvaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (hvaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((hvaVar.I() && hvaVar.s) ? bm.m : 0);
                                    int measuredHeight3 = hvaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + hvaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - hvaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    hvaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (fvaVar = hvaVar.N) != null) {
                                if (!z) {
                                    fvaVar.d = false;
                                    fvaVar.b();
                                }
                                hvaVar.N.setAlpha((hvaVar.d == null || jq5Var == null) ? f2 : hvaVar.Q);
                            }
                            if (i5 == 0 && (drawable = hvaVar.d) != null && hvaVar.Q >= f2) {
                                if (hvaVar.P && (drawable instanceof da2)) {
                                    ((da2) drawable).g(hvaVar.M);
                                }
                                if (hvaVar.P) {
                                    Drawable drawable7 = hvaVar.d;
                                    if (drawable7 instanceof kn7) {
                                        ((kn7) drawable7).m();
                                    }
                                }
                                hvaVar.d = null;
                                hvaVar.e = false;
                                hvaVar.F();
                                hvaVar.M.invalidate();
                                bm.f3(jeaVar);
                            }
                        }
                        i5++;
                        jq5Var2 = jq5Var;
                        f8 = f2;
                        f7 = f5;
                        jeaVar2 = jeaVar;
                    }
                    if (hvaVar.Q != f8) {
                        hvaVar.M.invalidate();
                        break;
                    }
                } else {
                    fva fvaVar5 = hvaVar.N;
                    if (fvaVar5 != null) {
                        fvaVar5.d = false;
                        fvaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = hvaVar.b;
                if ((drawable8 instanceof kn7) && hvaVar.M != null) {
                    kn7 kn7Var4 = (kn7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = kn7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        kn7Var4.L.h(canvas, null);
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
                fva fvaVar = this.b.N;
                if (fvaVar != null) {
                    fvaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
