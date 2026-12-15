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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gwa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gwa(jwa jwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jwaVar;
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
        dr5 dr5Var;
        wea weaVar;
        int i;
        int i2;
        Drawable drawable;
        hwa hwaVar;
        hwa hwaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = jwaVar.b;
                dr5 dr5Var2 = jwaVar.H;
                wea weaVar2 = jwaVar.S;
                if (drawable2 != null && !jwaVar.K) {
                    Drawable newDrawable = jwaVar.getNewDrawable();
                    boolean newDrawableMotion = jwaVar.getNewDrawableMotion();
                    if (newDrawable != jwaVar.b && newDrawable != null) {
                        if (vxb.f1()) {
                            jwaVar.d = jwaVar.b;
                            jwaVar.e = jwaVar.c;
                        }
                        Drawable drawable3 = jwaVar.b;
                        if (drawable3 instanceof un7) {
                            ((un7) drawable3).r(null);
                        }
                        if (newDrawable instanceof un7) {
                            un7 un7Var = (un7) newDrawable;
                            un7Var.t(jwaVar.M);
                            un7Var.s(weaVar2);
                            un7Var.r(jwaVar.O);
                        }
                        Drawable drawable4 = jwaVar.b;
                        if ((drawable4 instanceof un7) && jwaVar.d != drawable4) {
                            ((un7) drawable4).s(null);
                        }
                        jwaVar.b = newDrawable;
                        if (jwaVar.P && (newDrawable instanceof ba2)) {
                            ((ba2) newDrawable).f(this);
                        }
                        if (jwaVar.P) {
                            Drawable drawable5 = jwaVar.b;
                            if (drawable5 instanceof un7) {
                                ((un7) drawable5).m();
                            }
                        }
                        jwaVar.c = newDrawableMotion;
                        jwaVar.Q = 0.0f;
                        jwaVar.N(jwaVar.b);
                        jwaVar.F();
                    } else if (jwaVar.c != newDrawableMotion) {
                        jwaVar.c = newDrawableMotion;
                        jwaVar.F();
                    }
                    float f8 = 1.0f;
                    jwaVar.Q = Utilities.i((bm.t / 200.0f) + jwaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? jwaVar.d : jwaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            dr5Var = dr5Var2;
                            weaVar = weaVar2;
                        } else {
                            if (i5 != 1 || jwaVar.d == null || dr5Var2 == null) {
                                drawable6.setAlpha(ov7.d4);
                            } else {
                                drawable6.setAlpha((int) (jwaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? jwaVar.e : jwaVar.c) {
                                f = jwaVar.E;
                                f3 = jwaVar.x;
                                f4 = jwaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof un7;
                            f5 = f7;
                            if (z2) {
                                un7 un7Var2 = (un7) drawable6;
                                if (un7Var2.t != null) {
                                    int currentActionBarHeight = jwaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (jwaVar.I()) {
                                        f6 = 2.0f;
                                        if (jwaVar.s) {
                                            i3 = bm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !jwaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            dr5Var = dr5Var2;
                                            weaVar = weaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + jwaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - jwaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            jwaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                tn7 tn7Var = jwaVar.R;
                                                if (jwaVar.N != null) {
                                                    Matrix matrix = un7Var2.j0;
                                                    Bitmap bitmap = un7Var2.t;
                                                    if (bitmap == null || un7Var2.L == null || (list = un7Var2.J) == null || (i4 = un7Var2.K) < 0 || i4 >= list.size()) {
                                                        hwa hwaVar3 = jwaVar.N;
                                                        hwaVar3.d = false;
                                                        hwaVar3.b();
                                                    } else {
                                                        Rect bounds = un7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (un7Var2.s < 0 && un7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((w5d) un7Var2.J.get(un7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((w5d) un7Var2.J.get(un7Var2.K)).a;
                                                        float[] fArr = un7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        tn7Var.a = fArr[0];
                                                        tn7Var.b = fArr[1];
                                                        tn7Var.c = rectF.width() * hypot;
                                                        tn7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        tn7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        tn7Var.f = f11 < f5;
                                                        hwa hwaVar4 = jwaVar.N;
                                                        hwaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(tn7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(tn7Var.d));
                                                        double radians = Math.toRadians(tn7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        jwa.O(hwaVar4, ((int) Math.ceil((tn7Var.d * abs2) + (tn7Var.c * abs))) + 2, ((int) Math.ceil((tn7Var.d * abs) + (tn7Var.c * abs2))) + 2);
                                                        gwa gwaVar = hwaVar4.a;
                                                        jwa.O(gwaVar, max3, max4);
                                                        gwaVar.setScaleX(tn7Var.c / max3);
                                                        gwaVar.setScaleY(((tn7Var.f ? -1 : 1) * tn7Var.d) / max4);
                                                        gwaVar.setRotation(tn7Var.e);
                                                        gwaVar.setTranslationX((r10 - max3) / f6);
                                                        gwaVar.setTranslationY((r6 - max4) / f6);
                                                        hwaVar4.b = tn7Var.a;
                                                        hwaVar4.c = tn7Var.b;
                                                        hwaVar4.a();
                                                        hwaVar4.d = true;
                                                        hwaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!jwaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    dr5Var = dr5Var2;
                                    weaVar = weaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + jwaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - jwaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    jwaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    weaVar = weaVar2;
                                    dr5Var = dr5Var2;
                                    if (i5 == 1 && (hwaVar2 = jwaVar.N) != null) {
                                        hwaVar2.d = false;
                                        hwaVar2.b();
                                    }
                                    if (jwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - jwaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, jwaVar.F, getMeasuredWidth(), jwaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (jwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                dr5Var = dr5Var2;
                                weaVar = weaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (jwaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - jwaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    jwaVar.G(canvas);
                                    if (jwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (jwaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - jwaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, jwaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + jwaVar.F);
                                    drawable6.draw(canvas);
                                    jwaVar.G(canvas);
                                    if (jwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (jwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - jwaVar.h);
                                    }
                                    if (drawable6 instanceof ba2) {
                                        ba2 ba2Var = (ba2) drawable6;
                                        ba2Var.b = this;
                                        un7 un7Var3 = ba2Var.f;
                                        if (un7Var3 != null) {
                                            un7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float A = go4.A(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float A2 = go4.A(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) A, (int) (jwaVar.F + A2), (int) ((getMeasuredWidth() * f) + A), (int) zu2.f(getRootView().getMeasuredHeight(), f, jwaVar.F, A2));
                                    drawable6.draw(canvas);
                                    jwaVar.G(canvas);
                                    if (jwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / bm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    jwaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (jwaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((jwaVar.I() && jwaVar.s) ? bm.m : 0);
                                    int measuredHeight3 = jwaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + jwaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - jwaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    jwaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (hwaVar = jwaVar.N) != null) {
                                if (!z) {
                                    hwaVar.d = false;
                                    hwaVar.b();
                                }
                                jwaVar.N.setAlpha((jwaVar.d == null || dr5Var == null) ? f2 : jwaVar.Q);
                            }
                            if (i5 == 0 && (drawable = jwaVar.d) != null && jwaVar.Q >= f2) {
                                if (jwaVar.P && (drawable instanceof ba2)) {
                                    ((ba2) drawable).g(jwaVar.M);
                                }
                                if (jwaVar.P) {
                                    Drawable drawable7 = jwaVar.d;
                                    if (drawable7 instanceof un7) {
                                        ((un7) drawable7).n();
                                    }
                                }
                                jwaVar.d = null;
                                jwaVar.e = false;
                                jwaVar.F();
                                jwaVar.M.invalidate();
                                bm.f3(weaVar);
                            }
                        }
                        i5++;
                        dr5Var2 = dr5Var;
                        f8 = f2;
                        f7 = f5;
                        weaVar2 = weaVar;
                    }
                    if (jwaVar.Q != f8) {
                        jwaVar.M.invalidate();
                        break;
                    }
                } else {
                    hwa hwaVar5 = jwaVar.N;
                    if (hwaVar5 != null) {
                        hwaVar5.d = false;
                        hwaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = jwaVar.b;
                if ((drawable8 instanceof un7) && jwaVar.M != null) {
                    un7 un7Var4 = (un7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = un7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        un7Var4.L.h(canvas, null);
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
                hwa hwaVar = this.b.N;
                if (hwaVar != null) {
                    hwaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
