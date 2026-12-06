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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hua extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hua(kua kuaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = kuaVar;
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
        fp5 fp5Var;
        kna knaVar;
        int i;
        int i2;
        Drawable drawable;
        iua iuaVar;
        iua iuaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = kuaVar.b;
                fp5 fp5Var2 = kuaVar.H;
                kna knaVar2 = kuaVar.S;
                if (drawable2 != null && !kuaVar.K) {
                    Drawable newDrawable = kuaVar.getNewDrawable();
                    boolean newDrawableMotion = kuaVar.getNewDrawableMotion();
                    if (newDrawable != kuaVar.b && newDrawable != null) {
                        if (svb.h1()) {
                            kuaVar.d = kuaVar.b;
                            kuaVar.e = kuaVar.c;
                        }
                        Drawable drawable3 = kuaVar.b;
                        if (drawable3 instanceof em7) {
                            ((em7) drawable3).q(null);
                        }
                        if (newDrawable instanceof em7) {
                            em7 em7Var = (em7) newDrawable;
                            em7Var.s(kuaVar.M);
                            em7Var.r(knaVar2);
                            em7Var.q(kuaVar.O);
                        }
                        Drawable drawable4 = kuaVar.b;
                        if ((drawable4 instanceof em7) && kuaVar.d != drawable4) {
                            ((em7) drawable4).r(null);
                        }
                        kuaVar.b = newDrawable;
                        if (kuaVar.P && (newDrawable instanceof z92)) {
                            ((z92) newDrawable).f(this);
                        }
                        if (kuaVar.P) {
                            Drawable drawable5 = kuaVar.b;
                            if (drawable5 instanceof em7) {
                                ((em7) drawable5).l();
                            }
                        }
                        kuaVar.c = newDrawableMotion;
                        kuaVar.Q = 0.0f;
                        kuaVar.N(kuaVar.b);
                        kuaVar.F();
                    } else if (kuaVar.c != newDrawableMotion) {
                        kuaVar.c = newDrawableMotion;
                        kuaVar.F();
                    }
                    float f8 = 1.0f;
                    kuaVar.Q = Utilities.i((ul.t / 200.0f) + kuaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? kuaVar.d : kuaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            fp5Var = fp5Var2;
                            knaVar = knaVar2;
                        } else {
                            if (i5 != 1 || kuaVar.d == null || fp5Var2 == null) {
                                drawable6.setAlpha(yt7.d4);
                            } else {
                                drawable6.setAlpha((int) (kuaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? kuaVar.e : kuaVar.c) {
                                f = kuaVar.E;
                                f3 = kuaVar.x;
                                f4 = kuaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof em7;
                            f5 = f7;
                            if (z2) {
                                em7 em7Var2 = (em7) drawable6;
                                if (em7Var2.t != null) {
                                    int currentActionBarHeight = kuaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (kuaVar.I()) {
                                        f6 = 2.0f;
                                        if (kuaVar.s) {
                                            i3 = ul.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !kuaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            fp5Var = fp5Var2;
                                            knaVar = knaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + kuaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - kuaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            kuaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                dm7 dm7Var = kuaVar.R;
                                                if (kuaVar.N != null) {
                                                    Matrix matrix = em7Var2.g0;
                                                    Bitmap bitmap = em7Var2.t;
                                                    if (bitmap == null || em7Var2.L == null || (list = em7Var2.J) == null || (i4 = em7Var2.K) < 0 || i4 >= list.size()) {
                                                        iua iuaVar3 = kuaVar.N;
                                                        iuaVar3.d = false;
                                                        iuaVar3.b();
                                                    } else {
                                                        Rect bounds = em7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (em7Var2.s < 0 && em7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((s3d) em7Var2.J.get(em7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((s3d) em7Var2.J.get(em7Var2.K)).a;
                                                        float[] fArr = em7Var2.h0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        dm7Var.a = fArr[0];
                                                        dm7Var.b = fArr[1];
                                                        dm7Var.c = rectF.width() * hypot;
                                                        dm7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        dm7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        dm7Var.f = f11 < f5;
                                                        iua iuaVar4 = kuaVar.N;
                                                        iuaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(dm7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(dm7Var.d));
                                                        double radians = Math.toRadians(dm7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        kua.O(iuaVar4, ((int) Math.ceil((dm7Var.d * abs2) + (dm7Var.c * abs))) + 2, ((int) Math.ceil((dm7Var.d * abs) + (dm7Var.c * abs2))) + 2);
                                                        hua huaVar = iuaVar4.a;
                                                        kua.O(huaVar, max3, max4);
                                                        huaVar.setScaleX(dm7Var.c / max3);
                                                        huaVar.setScaleY(((dm7Var.f ? -1 : 1) * dm7Var.d) / max4);
                                                        huaVar.setRotation(dm7Var.e);
                                                        huaVar.setTranslationX((r10 - max3) / f6);
                                                        huaVar.setTranslationY((r6 - max4) / f6);
                                                        iuaVar4.b = dm7Var.a;
                                                        iuaVar4.c = dm7Var.b;
                                                        iuaVar4.a();
                                                        iuaVar4.d = true;
                                                        iuaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!kuaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    fp5Var = fp5Var2;
                                    knaVar = knaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + kuaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - kuaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    kuaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    knaVar = knaVar2;
                                    fp5Var = fp5Var2;
                                    if (i5 == 1 && (iuaVar2 = kuaVar.N) != null) {
                                        iuaVar2.d = false;
                                        iuaVar2.b();
                                    }
                                    if (kuaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - kuaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, kuaVar.F, getMeasuredWidth(), kuaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (kuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                fp5Var = fp5Var2;
                                knaVar = knaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (kuaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - kuaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    kuaVar.G(canvas);
                                    if (kuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (kuaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - kuaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, kuaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + kuaVar.F);
                                    drawable6.draw(canvas);
                                    kuaVar.G(canvas);
                                    if (kuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (kuaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - kuaVar.h);
                                    }
                                    if (drawable6 instanceof z92) {
                                        z92 z92Var = (z92) drawable6;
                                        z92Var.b = this;
                                        em7 em7Var3 = z92Var.f;
                                        if (em7Var3 != null) {
                                            em7Var3.s(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = ez6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = ez6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (kuaVar.F + d2), (int) ((getMeasuredWidth() * f) + d), (int) gu2.g(getRootView().getMeasuredHeight(), f, kuaVar.F, d2));
                                    drawable6.draw(canvas);
                                    kuaVar.G(canvas);
                                    if (kuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / ul.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    kuaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (kuaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((kuaVar.I() && kuaVar.s) ? ul.m : 0);
                                    int measuredHeight3 = kuaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + kuaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - kuaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    kuaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (iuaVar = kuaVar.N) != null) {
                                if (!z) {
                                    iuaVar.d = false;
                                    iuaVar.b();
                                }
                                kuaVar.N.setAlpha((kuaVar.d == null || fp5Var == null) ? f2 : kuaVar.Q);
                            }
                            if (i5 == 0 && (drawable = kuaVar.d) != null && kuaVar.Q >= f2) {
                                if (kuaVar.P && (drawable instanceof z92)) {
                                    ((z92) drawable).g(kuaVar.M);
                                }
                                if (kuaVar.P) {
                                    Drawable drawable7 = kuaVar.d;
                                    if (drawable7 instanceof em7) {
                                        ((em7) drawable7).m();
                                    }
                                }
                                kuaVar.d = null;
                                kuaVar.e = false;
                                kuaVar.F();
                                kuaVar.M.invalidate();
                                ul.e3(knaVar);
                            }
                        }
                        i5++;
                        fp5Var2 = fp5Var;
                        f8 = f2;
                        f7 = f5;
                        knaVar2 = knaVar;
                    }
                    if (kuaVar.Q != f8) {
                        kuaVar.M.invalidate();
                        break;
                    }
                } else {
                    iua iuaVar5 = kuaVar.N;
                    if (iuaVar5 != null) {
                        iuaVar5.d = false;
                        iuaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = kuaVar.b;
                if ((drawable8 instanceof em7) && kuaVar.M != null) {
                    em7 em7Var4 = (em7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = em7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        em7Var4.L.h(canvas, null);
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
                iua iuaVar = this.b.N;
                if (iuaVar != null) {
                    iuaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
